package uq1;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public final class j implements sj.e {

    /* renamed from: a, reason: collision with root package name */
    public sj.d f374801a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f374802b = oh5.h.a(g.f374794d);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(int r5, java.lang.String r6, com.tencent.mm.protobuf.f r7, com.tencent.mm.protobuf.f r8, di5.p r9, kotlin.coroutines.Continuation r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof uq1.f
            if (r0 == 0) goto L13
            r0 = r10
            uq1.f r0 = (uq1.f) r0
            int r1 = r0.f374793f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f374793f = r1
            goto L18
        L13:
            uq1.f r0 = new uq1.f
            r0.<init>(r4, r10)
        L18:
            java.lang.Object r10 = r0.f374791d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f374793f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r10)
            goto L59
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r10)
            com.tencent.mm.modelbase.l r10 = new com.tencent.mm.modelbase.l
            r10.<init>()
            r10.f66577d = r5
            r10.f66576c = r6
            r10.f66574a = r7
            r10.f66575b = r8
            com.tencent.mm.modelbase.o r5 = r10.a()
            com.tencent.mm.modelbase.i r6 = new com.tencent.mm.modelbase.i
            r6.<init>()
            r6.k(r5)
            if (r9 == 0) goto L50
            r9.invoke(r5, r6)
        L50:
            r0.f374793f = r3
            java.lang.Object r10 = ch0.h.b(r6, r0)
            if (r10 != r1) goto L59
            return r1
        L59:
            com.tencent.mm.modelbase.f r10 = (com.tencent.mm.modelbase.f) r10
            uq1.d r5 = new uq1.d
            com.tencent.mm.protobuf.f r6 = r10.f66523d
            int r7 = r10.f66520a
            int r8 = r10.f66521b
            java.lang.String r9 = r10.f66522c
            if (r9 != 0) goto L69
            java.lang.String r9 = ""
        L69:
            r5.<init>(r6, r7, r8, r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uq1.j.a(int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.protobuf.f, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void b(String str) {
        if (ym5.l.e(str)) {
            return;
        }
        boolean zQ = a3.q();
        oh5.g gVar = this.f374802b;
        if (zQ) {
            us4.i.d((LifecycleScope) ((oh5.n) gVar).getValue(), null, new i(this, str, null), 1, null);
        } else {
            us4.i.d((LifecycleScope) ((oh5.n) gVar).getValue(), null, new h(str, this, null), 1, null);
        }
    }
}
