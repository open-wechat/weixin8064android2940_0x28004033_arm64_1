package s72;

import android.view.View;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class j4 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final f4 f353037a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f353038b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f353039c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f353040d;

    public j4(o4 o4Var, f4 config, boolean z16, di5.a onOutAnimStart) {
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(onOutAnimStart, "onOutAnimStart");
        this.f353040d = o4Var;
        this.f353037a = config;
        this.f353038b = z16;
        this.f353039c = onOutAnimStart;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        f4 f4Var = this.f353037a;
        View view = f4Var.f352942a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertToastController$OutAnimListener", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertToastController$OutAnimListener", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        f4Var.f352942a.post(new i4(this.f353040d));
        di5.l lVar = f4Var.f352946e;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(this.f353038b));
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.f353039c.invoke();
    }
}
