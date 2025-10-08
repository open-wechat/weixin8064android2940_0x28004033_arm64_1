package b93;

import android.animation.Animator;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class h extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f13403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f13404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f13405f;

    public h(boolean z16, v vVar, Bitmap bitmap) {
        this.f13403d = z16;
        this.f13404e = vVar;
        this.f13405f = bitmap;
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        Bitmap bitmap;
        Bitmap bitmapP;
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.PageMultiTaskHelper", "hideFloatBallContainer onAnimationCancel", null);
        boolean z16 = this.f13403d;
        v vVar = this.f13404e;
        if (!z16) {
            if (vVar.E()) {
                s83.c cVar = vVar.f13431d;
                if (cVar == null || (bitmapP = ((s83.i) cVar).f353841m) == null) {
                    bitmapP = vVar.P(this.f13405f, vVar.f13444q);
                }
                bitmap = bitmapP;
            } else {
                bitmap = null;
            }
            v vVar2 = this.f13404e;
            vVar2.X(bitmap, true, true, true, vVar2.f13448u);
        }
        c93.d dVar = vVar.f13437j;
        if (dVar != null) {
            c93.d.a(dVar, 0, 1, null);
        }
        v.M(vVar);
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Bitmap bitmap;
        Bitmap bitmapP;
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.PageMultiTaskHelper", "hideFloatBallContainer onAnimationEnd", null);
        boolean z16 = this.f13403d;
        Bitmap bitmap2 = this.f13405f;
        v vVar = this.f13404e;
        if (!z16) {
            if (vVar.E()) {
                s83.c cVar = vVar.f13431d;
                if (cVar == null || (bitmapP = ((s83.i) cVar).f353841m) == null) {
                    bitmapP = vVar.P(bitmap2, vVar.f13444q);
                }
                bitmap = bitmapP;
            } else {
                bitmap = null;
            }
            v vVar2 = this.f13404e;
            vVar2.X(bitmap, true, true, true, vVar2.f13448u);
        }
        c93.d dVar = vVar.f13437j;
        if (dVar != null) {
            c93.d.b(dVar, bitmap2, 0, 2, null);
        }
        v.M(vVar);
    }
}
