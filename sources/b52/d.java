package b52;

import android.animation.Animator;
import kotlin.jvm.internal.o;
import t42.z7;
import y42.l0;
import z22.z;

/* loaded from: classes2.dex */
public final class d extends z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f12635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f12636e;

    public d(h hVar, di5.a aVar) {
        this.f12635d = hVar;
        this.f12636e = aVar;
    }

    @Override // z22.z, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
        this.f12635d.f12665q = false;
        di5.a aVar = this.f12636e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        h hVar = this.f12635d;
        hVar.f12665q = false;
        l0 l0Var = hVar.f12658g;
        z7 z7Var = l0Var != null ? l0Var.f429606J : null;
        if (z7Var != null) {
            z7Var.f361405b = true;
        }
        di5.a aVar = this.f12636e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
