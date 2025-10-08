package he2;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f260897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f260898f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f260899g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(b0 b0Var, View view, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f260897e = b0Var;
        this.f260898f = view;
        this.f260899g = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f260897e, this.f260898f, this.f260899g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009e A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f260896d
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r13)
            goto L9f
        Le:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L16:
            kotlin.ResultKt.throwOnFailure(r13)
            he2.k r13 = r12.f260899g
            he2.h r13 = r13.f260844f
            long r3 = r13.f260806d
            r12.f260896d = r2
            he2.b0 r13 = r12.f260897e
            r13.getClass()
            th5.n r13 = new th5.n
            kotlin.coroutines.Continuation r1 = uh5.f.b(r12)
            r13.<init>(r1)
            kotlin.jvm.internal.c0 r1 = new kotlin.jvm.internal.c0
            r1.<init>()
            android.view.View r5 = r12.f260898f
            float r6 = r5.getScaleX()
            r7 = 1066695393(0x3f947ae1, float:1.16)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            r8 = 0
            if (r6 != 0) goto L44
            r6 = r2
            goto L45
        L44:
            r6 = r8
        L45:
            if (r6 == 0) goto L95
            float r6 = r5.getScaleY()
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L51
            r6 = r2
            goto L52
        L51:
            r6 = r8
        L52:
            if (r6 != 0) goto L55
            goto L95
        L55:
            android.animation.AnimatorSet r6 = new android.animation.AnimatorSet
            r6.<init>()
            r7 = 0
            r5.setPivotX(r7)
            r5.setPivotY(r7)
            r9 = 250(0xfa, double:1.235E-321)
            r6.setDuration(r9)
            r7 = 2
            android.animation.Animator[] r9 = new android.animation.Animator[r7]
            float[] r10 = new float[r7]
            r10 = {x00a0: FILL_ARRAY_DATA , data: [1066695393, 1065353216} // fill-array
            java.lang.String r11 = "scaleX"
            android.animation.ObjectAnimator r10 = android.animation.ObjectAnimator.ofFloat(r5, r11, r10)
            r9[r8] = r10
            float[] r7 = new float[r7]
            r7 = {x00a8: FILL_ARRAY_DATA , data: [1066695393, 1065353216} // fill-array
            java.lang.String r8 = "scaleY"
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r5, r8, r7)
            r9[r2] = r5
            r6.playTogether(r9)
            r6.setDuration(r3)
            he2.s r2 = new he2.s
            r2.<init>(r1, r13)
            r6.addListener(r2)
            r6.start()
            goto L98
        L95:
            he2.b0.m(r1, r13, r8)
        L98:
            java.lang.Object r13 = r13.a()
            if (r13 != r0) goto L9f
            return r0
        L9f:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: he2.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
