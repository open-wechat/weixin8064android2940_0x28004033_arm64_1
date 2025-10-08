package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f347918e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f347919f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(c5 c5Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f347918e = c5Var;
        this.f347919f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2(this.f347918e, this.f347919f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f347917d
            r2 = 0
            r3 = 3
            r4 = 2
            rq0.c5 r5 = r7.f347918e
            r6 = 1
            if (r1 == 0) goto L26
            if (r1 == r6) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            kotlin.ResultKt.throwOnFailure(r8)
            goto L69
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L32
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            r7.f347917d = r6
            java.lang.Object r8 = r5.L4(r2, r7)
            if (r8 != r0) goto L32
            return r0
        L32:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "doExitMovieComposing: releaseMaasCore = "
            r8.<init>(r1)
            com.tencent.mm.mj_publisher.finder.movie_composing.uic.MovieComposingConfig r1 = r5.m4()
            boolean r1 = r1.a()
            r1 = r1 ^ r6
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            java.lang.String r1 = "MovieComp.MainComposingUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r2)
            com.tencent.mm.mj_publisher.finder.movie_composing.uic.MovieComposingConfig r8 = r5.m4()
            boolean r8 = r8.a()
            r8 = r8 ^ r6
            r7.f347917d = r4
            java.lang.Object r8 = rq0.c5.e4(r5, r8, r6, r7)
            if (r8 != r0) goto L60
            return r0
        L60:
            r7.f347917d = r3
            java.lang.Object r8 = r5.h4(r7)
            if (r8 != r0) goto L69
            return r0
        L69:
            android.content.Intent r8 = new android.content.Intent
            r8.<init>()
            java.lang.String r0 = "cancel"
            r8.putExtra(r0, r6)
            java.lang.String r0 = "edited"
            boolean r1 = r7.f347919f
            r8.putExtra(r0, r1)
            androidx.appcompat.app.AppCompatActivity r0 = r5.getActivity()
            r1 = 0
            r0.setResult(r1, r8)
            androidx.appcompat.app.AppCompatActivity r8 = r5.getActivity()
            r8.finish()
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.f2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
