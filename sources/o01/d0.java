package o01;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.y65;

/* loaded from: classes8.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f315811d;

    /* renamed from: e, reason: collision with root package name */
    public int f315812e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y65 f315813f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.q f315814g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(y65 y65Var, di5.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f315813f = y65Var;
        this.f315814g = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f315813f, this.f315814g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cc A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f315812e
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L26
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lcd
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            java.lang.Object r1 = r7.f315811d
            com.tencent.mm.modelbase.f r1 = (com.tencent.mm.modelbase.f) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb7
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L61
        L2a:
            kotlin.ResultKt.throwOnFailure(r8)
            wq4.f75 r8 = new wq4.f75
            r8.<init>()
            wq4.y65 r1 = r7.f315813f
            r8.f398855d = r1
            com.tencent.mm.modelbase.l r1 = new com.tencent.mm.modelbase.l
            r1.<init>()
            r6 = 418(0x1a2, float:5.86E-43)
            r1.f66577d = r6
            java.lang.String r6 = "/cgi-bin/micromsg-bin/rcptinfoupdate"
            r1.f66576c = r6
            r1.f66574a = r8
            wq4.g75 r8 = new wq4.g75
            r8.<init>()
            r1.f66575b = r8
            com.tencent.mm.modelbase.o r8 = r1.a()
            com.tencent.mm.modelbase.i r1 = new com.tencent.mm.modelbase.i
            r1.<init>()
            r1.k(r8)
            r7.f315812e = r4
            java.lang.Object r8 = ch0.h.b(r1, r7)
            if (r8 != r0) goto L61
            return r0
        L61:
            r1 = r8
            com.tencent.mm.modelbase.f r1 = (com.tencent.mm.modelbase.f) r1
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r6 = "doCgi, errType = "
            r8.<init>(r6)
            int r6 = r1.f66520a
            r8.append(r6)
            java.lang.String r6 = ", errCode = "
            r8.append(r6)
            int r6 = r1.f66521b
            r8.append(r6)
            java.lang.String r6 = ", errMsg = "
            r8.append(r6)
            java.lang.String r6 = r1.f66522c
            r8.append(r6)
            java.lang.String r8 = r8.toString()
            java.lang.String r6 = "MicroMsg.RcptInfoUpdateCgi"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r8, r5)
            int r8 = r1.f66520a
            if (r8 != 0) goto Lb7
            int r8 = r1.f66521b
            if (r8 != 0) goto Lb7
            com.tencent.mm.protobuf.f r8 = r1.f66523d
            wq4.g75 r8 = (wq4.g75) r8
            wq4.x65 r8 = r8.f399670d
            java.util.LinkedList r8 = r8.f414058e
            if (r8 == 0) goto La0
            goto La1
        La0:
            r4 = 0
        La1:
            if (r4 == 0) goto Lb7
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            o01.b0 r6 = new o01.b0
            r6.<init>(r8, r5)
            r7.f315811d = r1
            r7.f315812e = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r4, r6, r7)
            if (r8 != r0) goto Lb7
            return r0
        Lb7:
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r8 = kotlinx.coroutines.internal.b0.f293133a
            o01.c0 r3 = new o01.c0
            di5.q r4 = r7.f315814g
            r3.<init>(r4, r1, r5)
            r7.f315811d = r5
            r7.f315812e = r2
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r3, r7)
            if (r8 != r0) goto Lcd
            return r0
        Lcd:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: o01.d0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
