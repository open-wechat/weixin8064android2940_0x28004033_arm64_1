package s72;

import android.view.View;
import android.view.animation.Animation;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class h4 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final f4 f352993a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o4 f352994b;

    public h4(o4 o4Var, f4 config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f352994b = o4Var;
        this.f352993a = config;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        o4 o4Var = this.f352994b;
        o4Var.R3();
        kotlinx.coroutines.x0 x0Var = o4Var.f369882d.f369888g;
        kotlinx.coroutines.q2 q2VarD = null;
        if (x0Var != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            q2VarD = kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new g4(this, o4Var, null), 2, null);
        }
        o4Var.f353193h = q2VarD;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        c75.s0 s0Var;
        f4 f4Var = this.f352993a;
        o4 o4Var = this.f352994b;
        o4Var.f353192g = f4Var;
        v42.e eVar = (v42.e) o4Var.B3(v42.e.class);
        View viewN = (eVar == null || (s0Var = ((v32.l) eVar).f369882d.f369890i) == null) ? null : s0Var.n(R.id.f41051ee1);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertToastController$InAnimListener", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertToastController$InAnimListener", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c75.s0 s0Var2 = o4Var.f369882d.f369890i;
        View viewN2 = s0Var2 != null ? s0Var2.n(R.id.f40850dk3) : null;
        if (viewN2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        View view = viewN2;
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertToastController$InAnimListener", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertToastController$InAnimListener", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
