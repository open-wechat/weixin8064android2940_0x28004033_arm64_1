package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ee extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430533d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge f430534e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(ge geVar, Continuation continuation) {
        super(2, continuation);
        this.f430534e = geVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ee(this.f430534e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ee) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002a -> B:13:0x002e). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f430533d
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r15)
            r1 = r0
            r0 = r14
            goto L2e
        Lf:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L17:
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r14
        L1b:
            y62.ge r1 = r15.f430534e
            zk5.w r1 = r1.f430728o
            r15.f430533d = r2
            zk5.k r1 = (zk5.k) r1
            java.lang.Object r1 = r1.n(r15)
            if (r1 != r0) goto L2a
            return r0
        L2a:
            r13 = r0
            r0 = r15
            r15 = r1
            r1 = r13
        L2e:
            oh5.l r15 = (oh5.l) r15
            y62.ge r3 = r0.f430534e
            java.lang.String r4 = r3.f430726m
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "loc = "
            r5.<init>(r6)
            r5.append(r15)
            java.lang.String r6 = ", isEmpty = "
            r5.append(r6)
            zk5.w r6 = r3.f430728o
            boolean r6 = r6.isEmpty()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r6)
            y62.ge r7 = r0.f430534e
            r8 = 0
            r9 = 0
            y62.de r10 = new y62.de
            r10.<init>(r7, r15, r6)
            r11 = 3
            r12 = 0
            ld2.u.p(r7, r8, r9, r10, r11, r12)
            java.lang.String r15 = r3.f430726m
            java.lang.String r3 = "receive end"
            com.tencent.mm.sdk.platformtools.m2.j(r15, r3, r6)
            r15 = r0
            r0 = r1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ee.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
