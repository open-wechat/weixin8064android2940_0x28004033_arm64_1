package dd0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f210159d;

    /* renamed from: e */
    public final /* synthetic */ t f210160e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar, Continuation continuation) {
        super(2, continuation);
        this.f210160e = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f210160e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f210159d
            r2 = 2
            r3 = 1
            dd0.t r4 = r5.f210160e
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3d
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L30
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.q2 r6 = r4.f210194w
            if (r6 == 0) goto L30
            r5.f210159d = r3
            kotlinx.coroutines.b3 r6 = (kotlinx.coroutines.b3) r6
            java.lang.Object r6 = r6.S(r5)
            if (r6 != r0) goto L30
            return r0
        L30:
            kotlinx.coroutines.q2 r6 = r4.f210195x
            if (r6 == 0) goto L3d
            r5.f210159d = r2
            java.lang.Object r6 = kotlinx.coroutines.u2.d(r6, r5)
            if (r6 != r0) goto L3d
            return r0
        L3d:
            android.animation.ValueAnimator r6 = r4.f210187p
            android.animation.ValueAnimator$AnimatorUpdateListener r0 = r4.B
            r6.removeUpdateListener(r0)
            android.animation.ValueAnimator r6 = r4.f210187p
            android.animation.Animator$AnimatorListener r0 = r4.C
            r6.removeListener(r0)
            r6 = 0
            r4.f210178g = r6
            org.libpag.PAGSurface r0 = r4.f210179h
            if (r0 == 0) goto L55
            r0.freeCache()
        L55:
            org.libpag.PAGSurface r0 = r4.f210179h
            if (r0 == 0) goto L5c
            r0.release()
        L5c:
            r4.f210179h = r6
            org.libpag.PAGPlayer r0 = r4.f210177f
            if (r0 != 0) goto L63
            goto L66
        L63:
            r0.setSurface(r6)
        L66:
            org.libpag.PAGPlayer r6 = r4.f210177f
            if (r6 == 0) goto L6d
            r6.release()
        L6d:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: dd0.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
