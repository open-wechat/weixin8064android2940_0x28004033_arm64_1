package s65;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public final class p5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q5 f352584d;

    public p5(q5 q5Var) {
        this.f352584d = q5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q5 q5Var = this.f352584d;
        boolean z16 = q5Var.getTextEditView().getVisibility() == 0 && (q5Var.getTextEditView().getAnimation() == null || (q5Var.getTextEditView().getAnimation().hasStarted() && q5Var.getTextEditView().getAnimation().hasEnded()));
        if (z16) {
            Context context = q5Var.getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                mMActivity.showVKB();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(q5Var.f352602x, "requestEditTextShowVKB: enable=" + z16, null);
    }
}
