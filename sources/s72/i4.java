package s72;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f353014d;

    public i4(o4 o4Var) {
        this.f353014d = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View childAt;
        o4 o4Var = this.f353014d;
        ViewGroup viewGroupN3 = o4Var.N3();
        boolean z16 = false;
        int childCount = viewGroupN3 != null ? viewGroupN3.getChildCount() : 0;
        int i16 = 0;
        while (true) {
            if (i16 >= childCount) {
                z16 = true;
                break;
            }
            ViewGroup viewGroupN32 = o4Var.N3();
            if ((viewGroupN32 == null || (childAt = viewGroupN32.getChildAt(i16)) == null || childAt.getVisibility() != 0) ? false : true) {
                break;
            } else {
                i16++;
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(o4Var.f353190e, "all toast view done, hide root view", null);
            ViewGroup viewGroupN33 = o4Var.N3();
            if (viewGroupN33 != null) {
                viewGroupN33.removeAllViews();
            }
            o4Var.f353192g = null;
            q4 q4Var = (q4) o4Var.A3(q4.class);
            if (q4Var != null) {
                q4Var.N3();
                q4Var.M3();
            }
        }
    }
}
