package hi2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public abstract class c implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f261782d;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object g(hi2.c r14, kotlin.coroutines.Continuation r15) {
        /*
            java.lang.String r0 = "load end "
            java.lang.String r1 = "load begin "
            boolean r2 = r15 instanceof hi2.b
            if (r2 == 0) goto L17
            r2 = r15
            hi2.b r2 = (hi2.b) r2
            int r3 = r2.f261773h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f261773h = r3
            goto L1c
        L17:
            hi2.b r2 = new hi2.b
            r2.<init>(r14, r15)
        L1c:
            r7 = r2
            java.lang.Object r15 = r7.f261771f
            uh5.a r2 = uh5.a.f373049d
            int r3 = r7.f261773h
            r4 = 1
            r10 = 0
            java.lang.String r11 = "Finder.CgiLoaderSource"
            if (r3 == 0) goto L3f
            if (r3 != r4) goto L37
            long r1 = r7.f261770e
            java.lang.Object r14 = r7.f261769d
            hi2.c r14 = (hi2.c) r14
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: ch0.j -> L35
            goto L6e
        L35:
            r15 = move-exception
            goto L91
        L37:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L3f:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: ch0.j -> L35
            r15.<init>(r1)     // Catch: ch0.j -> L35
            r15.append(r14)     // Catch: ch0.j -> L35
            java.lang.String r15 = r15.toString()     // Catch: ch0.j -> L35
            com.tencent.mm.sdk.platformtools.m2.j(r11, r15, r10)     // Catch: ch0.j -> L35
            long r12 = nt0.kc.a()     // Catch: ch0.j -> L35
            qp2.j r3 = r14.h()     // Catch: ch0.j -> L35
            r5 = 0
            r15 = 0
            r8 = 3
            r9 = 0
            r7.f261769d = r14     // Catch: ch0.j -> L35
            r7.f261770e = r12     // Catch: ch0.j -> L35
            r7.f261773h = r4     // Catch: ch0.j -> L35
            r4 = r5
            r6 = r15
            java.lang.Object r15 = ch0.h.a(r3, r4, r6, r7, r8, r9)     // Catch: ch0.j -> L35
            if (r15 != r2) goto L6d
            return r2
        L6d:
            r1 = r12
        L6e:
            com.tencent.mm.protobuf.f r15 = (com.tencent.mm.protobuf.f) r15     // Catch: ch0.j -> L35
            long r3 = nt0.kc.a()     // Catch: ch0.j -> L35
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: ch0.j -> L35
            r5.<init>(r0)     // Catch: ch0.j -> L35
            r5.append(r14)     // Catch: ch0.j -> L35
            java.lang.String r0 = ": "
            r5.append(r0)     // Catch: ch0.j -> L35
            long r3 = r3 - r1
            r5.append(r3)     // Catch: ch0.j -> L35
            java.lang.String r0 = r5.toString()     // Catch: ch0.j -> L35
            com.tencent.mm.sdk.platformtools.m2.j(r11, r0, r10)     // Catch: ch0.j -> L35
            hi2.a r14 = r14.f(r15)     // Catch: ch0.j -> L35
            goto Lc4
        L91:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "errType="
            r0.<init>(r1)
            int r1 = r15.f23797e
            r0.append(r1)
            java.lang.String r2 = " errCode="
            r0.append(r2)
            int r2 = r15.f23798f
            r0.append(r2)
            java.lang.String r3 = " fail:"
            r0.append(r3)
            java.lang.String r3 = r15.getLocalizedMessage()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r11, r0, r10)
            java.lang.String r15 = r15.f23799g
            if (r15 != 0) goto Lc0
            java.lang.String r15 = ""
        Lc0:
            hi2.a r14 = r14.e(r1, r2, r15)
        Lc4:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: hi2.c.g(hi2.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // hi2.a0
    public Object d(Continuation continuation) {
        return g(this, continuation);
    }

    public a e(int i16, int i17, String errorMsg) {
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        a aVar = new a(null, false, null, false, 15, null);
        aVar.f261749g = i17;
        aVar.f261748f = i16;
        aVar.f261750h = errorMsg;
        return aVar;
    }

    public abstract a f(com.tencent.mm.protobuf.f fVar);

    public abstract qp2.j h();
}
