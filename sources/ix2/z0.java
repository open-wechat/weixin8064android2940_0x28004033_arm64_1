package ix2;

import android.animation.ValueAnimator;
import com.tencent.mm.pluginsdk.ui.chat.g2;
import com.tencent.mm.ui.chatting.component.e9;
import com.tencent.mm.ui.chatting.component.ia;

/* loaded from: classes7.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f274977d;

    public z0(a1 a1Var) {
        this.f274977d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f274977d;
        f1 f1Var = a1Var.f274888d;
        f1Var.f274908f.getLocationInWindow(f1Var.f274919q);
        f1 f1Var2 = a1Var.f274888d;
        f1Var2.f274916n = (f1Var2.f274908f.getWidth() - f1Var2.f274907e.getWidth()) - is4.a.b(f1Var2.f274904b, 8);
        f1Var2.f274917o = (f1Var2.f274919q[1] - f1Var2.f274907e.getHeight()) - is4.a.b(f1Var2.f274904b, 8);
        d1 d1Var = f1Var2.f274923u;
        if (d1Var != null) {
            if (!(((g2) d1Var).f180016a.O1 == 0)) {
                ia iaVar = ((g2) d1Var).f180016a.f179725n2;
                f1Var2.f274917o += iaVar != null ? ((e9) iaVar).a() : 0;
            }
        }
        f1Var2.f274903a = ValueAnimator.ofInt(f1Var2.f274918p, f1Var2.f274917o);
        f1Var2.f274903a.setDuration(175L);
        f1Var2.f274903a.setInterpolator(new r4.b());
        f1Var2.f274903a.addUpdateListener(new y0(this));
        f1Var2.f274903a.start();
        f1Var2.f274918p = f1Var2.f274917o;
    }
}
