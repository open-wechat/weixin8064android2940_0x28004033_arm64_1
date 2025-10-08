package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f300074d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f300075e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f300076f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJMoviePlayer f300077g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(kotlinx.coroutines.q2 q2Var, MJMoviePlayer mJMoviePlayer, Continuation continuation) {
        super(2, continuation);
        this.f300076f = q2Var;
        this.f300077g = mJMoviePlayer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v4 v4Var = new v4(this.f300076f, this.f300077g, continuation);
        v4Var.f300075e = obj;
        return v4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f300074d
            java.lang.String r2 = "releaseMJMoviePlayer["
            java.lang.String r3 = "MicroMsg.MaasManager"
            r4 = 2
            r5 = 0
            com.tencent.maas.instamovie.MJMoviePlayer r6 = r13.f300077g
            r7 = 1
            if (r1 == 0) goto L2d
            if (r1 == r7) goto L25
            if (r1 != r4) goto L1d
            java.lang.Object r0 = r13.f300075e
            di5.a r0 = (di5.a) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L8e
        L1d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L25:
            java.lang.Object r1 = r13.f300075e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L68
        L2d:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.f300075e
            r1 = r14
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            r14 = 0
            kotlinx.coroutines.q2 r8 = r13.f300076f
            if (r8 == 0) goto L41
            boolean r9 = r8.a()
            if (r9 != r7) goto L41
            r14 = r7
        L41:
            if (r14 == 0) goto L68
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r2)
            int r9 = r6.hashCode()
            r14.append(r9)
            java.lang.String r9 = "]: await preAction"
            r14.append(r9)
            java.lang.String r14 = r14.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r14, r5)
            r13.f300075e = r1
            r13.f300074d = r7
            kotlinx.coroutines.b3 r8 = (kotlinx.coroutines.b3) r8
            java.lang.Object r14 = r8.S(r13)
            if (r14 != r0) goto L68
            return r0
        L68:
            r7 = r1
            ls0.t4 r14 = new ls0.t4
            r14.<init>(r6, r5)
            ls0.r4 r1 = new ls0.r4
            r1.<init>(r6)
            r8 = 0
            r9 = 0
            ls0.u4 r10 = new ls0.u4
            r10.<init>(r14, r5)
            r11 = 3
            r12 = 0
            kotlinx.coroutines.e1 r14 = kotlinx.coroutines.l.b(r7, r8, r9, r10, r11, r12)
            r13.f300075e = r1
            r13.f300074d = r4
            kotlinx.coroutines.f1 r14 = (kotlinx.coroutines.f1) r14
            java.lang.Object r14 = r14.f(r13)
            if (r14 != r0) goto L8d
            return r0
        L8d:
            r0 = r1
        L8e:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L99
            r0.invoke()
        L99:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r2)
            int r0 = r6.hashCode()
            r14.append(r0)
            java.lang.String r0 = "]: done"
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r14, r5)
            ls0.g5 r14 = ls0.g5.f299614a
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.v4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
