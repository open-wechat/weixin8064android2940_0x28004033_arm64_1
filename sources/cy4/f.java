package cy4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.mm.ui.chatting.component.tb;
import hx4.r0;

/* loaded from: classes7.dex */
public final class f extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f206861d;

    public f(m mVar) {
        this.f206861d = mVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m mVar = this.f206861d;
        mVar.a();
        oh5.g gVar = y.E;
        Window window = mVar.f206876f.getActivity().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.0f;
        window.setAttributes(attributes);
        window.clearFlags(2);
        n nVar = mVar.f206883p;
        if (nVar != null) {
            y yVar = ((q) nVar).f206894a;
            yVar.getIntent().putExtra("KIsHalfScreen", false);
            yVar.L3().setArguments(yVar.getIntent().getExtras());
            ((tb) ((r0) yVar.L3().f186525f.f315255c.a(r0.class))).A0();
            tb tbVar = (tb) ((r0) yVar.L3().f186525f.f315255c.a(r0.class));
            tbVar.u0(tbVar.D);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f206861d.f206888u = true;
    }
}
