package fp4;

import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes7.dex */
public final class k extends ug0.g {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f232645f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f232646g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f232647h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f232645f = oh5.h.a(f.f232633d);
        this.f232646g = oh5.h.a(e.f232632d);
        this.f232647h = oh5.h.a(new j(service));
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b5, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0084, code lost:
    
        r11 = r6;
     */
    /* JADX WARN: Path cross not found for [B:32:0x009f, B:38:0x00b7], limit reached: 61 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object I3(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fp4.k.I3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ConcurrentLinkedQueue J3() {
        return (ConcurrentLinkedQueue) ((oh5.n) this.f232645f).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object K3(fp4.v r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof fp4.g
            if (r0 == 0) goto L13
            r0 = r7
            fp4.g r0 = (fp4.g) r0
            int r1 = r0.f232637g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f232637g = r1
            goto L18
        L13:
            fp4.g r0 = new fp4.g
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f232635e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f232637g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6f
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.f232634d
            fp4.k r6 = (fp4.k) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L63
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.concurrent.ConcurrentLinkedQueue r7 = r5.J3()
            fp4.h r2 = new fp4.h
            r2.<init>(r6)
            ah0.v.b0(r7, r2)
            oh5.g r7 = r5.f232646g
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            us4.h r7 = (us4.h) r7
            java.lang.String r6 = r6.a()
            r0.f232634d = r5
            r0.f232637g = r4
            java.lang.Object r6 = r7.d(r6, r0)
            if (r6 != r1) goto L62
            return r1
        L62:
            r6 = r5
        L63:
            r7 = 0
            r0.f232634d = r7
            r0.f232637g = r3
            java.lang.Object r6 = r6.I3(r0)
            if (r6 != r1) goto L6f
            return r1
        L6f:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: fp4.k.K3(fp4.v, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0168 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object[], java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object L3(fp4.v r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fp4.k.L3(fp4.v, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
