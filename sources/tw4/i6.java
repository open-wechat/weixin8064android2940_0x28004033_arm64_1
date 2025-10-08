package tw4;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;
import com.tencent.mm.ui.base.MMTagPanel;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class i6 implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMTagPanel f367682d;

    public i6(MMTagPanel mMTagPanel) {
        this.f367682d = mMTagPanel;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        LinkedList linkedList;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMTagPanel$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        int action = keyEvent.getAction();
        MMTagPanel mMTagPanel = this.f367682d;
        if (action == 0 && 67 == i16) {
            mMTagPanel.F.getSelectionStart();
            mMTagPanel.F.getSelectionEnd();
            if (!(mMTagPanel.F.getSelectionStart() == 0 && mMTagPanel.F.getSelectionStart() == mMTagPanel.F.getSelectionEnd())) {
                ie0.a.i(false, this, "com/tencent/mm/ui/base/MMTagPanel$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return false;
            }
            mMTagPanel.m();
            LinkedList linkedList2 = mMTagPanel.A;
            if (linkedList2 == null || linkedList2.isEmpty()) {
                ie0.a.i(false, this, "com/tencent/mm/ui/base/MMTagPanel$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return false;
            }
            if (!mMTagPanel.f185986p && mMTagPanel.f185996z == null) {
                mMTagPanel.f185996z = (b7) mMTagPanel.A.getLast();
                mMTagPanel.u(mMTagPanel.f185996z.f367584b, false, true);
                mMTagPanel.F.setCursorVisible(false);
            } else if (mMTagPanel.f185996z == null || (linkedList = mMTagPanel.A) == null || linkedList.getLast() == null || com.tencent.mm.sdk.platformtools.x8.K0(mMTagPanel.f185996z.f367583a) || com.tencent.mm.sdk.platformtools.x8.K0(((b7) mMTagPanel.A.getLast()).f367583a) || mMTagPanel.f185996z.f367583a.equals(((b7) mMTagPanel.A.getLast()).f367583a)) {
                String str = ((b7) mMTagPanel.A.getLast()).f367583a;
                mMTagPanel.p(str);
                t6 t6Var = mMTagPanel.C;
                if (t6Var != null) {
                    t6Var.a(str);
                }
                mMTagPanel.h();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMTagPanel", "change hight", null);
                mMTagPanel.h();
                mMTagPanel.f185996z = (b7) mMTagPanel.A.getLast();
                mMTagPanel.u(mMTagPanel.f185996z.f367584b, false, true);
                mMTagPanel.F.setCursorVisible(false);
            }
        }
        a7 a7Var = mMTagPanel.L;
        if (a7Var != null) {
            a12.n0 n0Var = (a12.n0) a7Var;
            if (67 == i16) {
                FavTopTagPanel favTopTagPanel = n0Var.f485a;
                if (favTopTagPanel.M.size() > 0 && ((com.tencent.mm.sdk.platformtools.x8.K0(favTopTagPanel.f95878x0) && com.tencent.mm.sdk.platformtools.x8.K0(favTopTagPanel.f95879y0)) || (com.tencent.mm.sdk.platformtools.x8.K0(favTopTagPanel.f95878x0) && !com.tencent.mm.sdk.platformtools.x8.K0(favTopTagPanel.f95879y0) && favTopTagPanel.f95875l1 > 1))) {
                    ArrayList arrayList2 = favTopTagPanel.M;
                    Object obj = arrayList2.get(arrayList2.size() - 1);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    favTopTagPanel.y((a12.e0) obj, true, 19);
                    favTopTagPanel.f95875l1 = 1;
                }
                favTopTagPanel.f95875l1++;
            } else {
                n0Var.getClass();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/base/MMTagPanel$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
