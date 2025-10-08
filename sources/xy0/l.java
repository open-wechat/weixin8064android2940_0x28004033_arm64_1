package xy0;

import java.text.ParseException;

/* loaded from: classes14.dex */
public class l implements ry0.b {

    /* renamed from: a, reason: collision with root package name */
    public int f428329a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f428330b;

    public l(n nVar) {
        this.f428330b = nVar;
    }

    @Override // ry0.b
    public void onItemSelected(int i16) throws ParseException {
        n nVar = this.f428330b;
        int iIntValue = ((Integer) nVar.f428336e.getAdapter().getItem(i16)).intValue();
        this.f428329a = ((Integer) nVar.f428337f.getAdapter().getItem(nVar.f428337f.getCurrentItem())).intValue();
        if (iIntValue == nVar.f428350s) {
            nVar.f428337f.setAdapter(new py0.d(0, nVar.f428351t));
            int i17 = this.f428329a;
            int i18 = nVar.f428351t;
            if (i17 >= i18) {
                nVar.f428337f.setCurrentItem(i18);
            } else {
                nVar.f428337f.setCurrentItem(i17);
            }
        } else if (iIntValue == nVar.f428348q) {
            nVar.f428337f.setAdapter(new py0.d(nVar.f428349r, 59));
            int i19 = this.f428329a;
            int i26 = nVar.f428349r;
            if (i19 < i26) {
                nVar.f428337f.setCurrentItem(0);
            } else {
                nVar.f428337f.setCurrentItem(i19 - i26);
            }
        } else {
            nVar.f428337f.setAdapter(new py0.d(0, 59));
            nVar.f428337f.setCurrentItem(this.f428329a);
        }
        wy0.a aVar = nVar.f428355x;
        if (aVar != null) {
            ((f) aVar).a();
        }
    }
}
