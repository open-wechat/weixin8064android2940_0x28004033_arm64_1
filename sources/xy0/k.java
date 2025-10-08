package xy0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import java.text.ParseException;

/* loaded from: classes14.dex */
public class k implements ry0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f428328a;

    public k(n nVar) {
        this.f428328a = nVar;
    }

    @Override // ry0.b
    public void onItemSelected(int i16) throws ParseException {
        int i17;
        n nVar = this.f428328a;
        int i18 = nVar.f428342k + i16;
        if (nVar.f428354w) {
            i18--;
        }
        int i19 = i18;
        int iIntValue = ((Integer) nVar.f428334c.getAdapter().getItem(nVar.f428334c.getCurrentItem())).intValue();
        nVar.f428352u = i19;
        if (nVar.f428354w && i16 == -1) {
            nVar.f428334c.e(0);
            nVar.f428335d.e(0);
            nVar.f428334c.invalidate();
            nVar.f428335d.invalidate();
        } else {
            if (nVar.B) {
                WheelView wheelView = nVar.f428334c;
                Context context = nVar.A;
                Object obj = u3.j.f369215a;
                wheelView.e(u3.f.a(context, R.color.BW_0_Alpha_0_9));
                nVar.f428335d.e(u3.f.a(nVar.A, R.color.BW_0_Alpha_0_9));
                nVar.f428334c.invalidate();
                nVar.f428335d.invalidate();
            }
            int currentItem = nVar.f428334c.getCurrentItem();
            int i26 = nVar.f428342k;
            int i27 = nVar.f428343l;
            if (i26 == i27) {
                nVar.f428334c.setAdapter(new py0.d(nVar.f428344m, nVar.f428345n, new py0.b(nVar.A)));
                if (currentItem > nVar.f428334c.getAdapter().getItemsCount() - 1) {
                    currentItem = nVar.f428334c.getAdapter().getItemsCount() - 1;
                    nVar.f428334c.setCurrentItem(currentItem);
                }
                n nVar2 = this.f428328a;
                int i28 = nVar2.f428344m;
                int i29 = currentItem + i28;
                int i36 = nVar2.f428345n;
                if (i28 == i36) {
                    n.a(nVar2, i19, i29, nVar2.f428346o, nVar2.f428347p, nVar2.f428356y, nVar2.f428357z);
                } else if (i29 == i28) {
                    n.a(nVar2, i19, i29, nVar2.f428346o, 31, nVar2.f428356y, nVar2.f428357z);
                } else if (i29 == i36) {
                    n.a(nVar2, i19, i29, 1, nVar2.f428347p, nVar2.f428356y, nVar2.f428357z);
                } else {
                    n.a(nVar2, i19, i29, 1, 31, nVar2.f428356y, nVar2.f428357z);
                }
            } else if (i19 == i26) {
                nVar.f428334c.setAdapter(new py0.d(nVar.f428344m, 12, new py0.b(nVar.A)));
                int i37 = nVar.f428344m;
                if (iIntValue <= i37) {
                    nVar.f428334c.setCurrentItem(0);
                    i17 = nVar.f428344m;
                } else {
                    nVar.f428334c.setCurrentItem(iIntValue - i37);
                    i17 = iIntValue;
                }
                n nVar3 = this.f428328a;
                if (i17 == nVar3.f428344m) {
                    n.a(nVar3, i19, i17, nVar3.f428346o, 31, nVar3.f428356y, nVar3.f428357z);
                } else {
                    n.a(nVar3, i19, i17, 1, 31, nVar3.f428356y, nVar3.f428357z);
                }
            } else if (i19 == i27) {
                nVar.f428334c.setAdapter(new py0.d(1, nVar.f428345n, new py0.b(nVar.A)));
                if (currentItem > nVar.f428334c.getAdapter().getItemsCount() - 1) {
                    currentItem = nVar.f428334c.getAdapter().getItemsCount() - 1;
                    nVar.f428334c.setCurrentItem(currentItem);
                }
                int i38 = nVar.f428345n;
                if (iIntValue >= i38) {
                    nVar.f428334c.setCurrentItem(i38 - 1);
                } else {
                    nVar.f428334c.setCurrentItem(iIntValue - 1);
                }
                int i39 = currentItem + 1;
                n nVar4 = this.f428328a;
                if (i39 == nVar4.f428345n) {
                    n.a(nVar4, i19, i39, 1, nVar4.f428347p, nVar4.f428356y, nVar4.f428357z);
                } else {
                    n.a(nVar4, i19, i39, 1, 31, nVar4.f428356y, nVar4.f428357z);
                }
            } else {
                nVar.f428334c.setAdapter(new py0.d(1, 12, new py0.b(nVar.A)));
                nVar.f428334c.setCurrentItem(iIntValue - 1);
                n nVar5 = this.f428328a;
                n.a(nVar5, i19, nVar5.f428334c.getCurrentItem() + 1, 1, 31, nVar.f428356y, nVar.f428357z);
            }
        }
        wy0.a aVar = nVar.f428355x;
        if (aVar != null) {
            ((f) aVar).a();
        }
    }
}
