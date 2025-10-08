package j32;

import jq1.f;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String key) {
        super(key);
        o.g(key, "key");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // jq1.f, jq1.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof j32.a
            if (r0 == 0) goto L13
            r0 = r14
            j32.a r0 = (j32.a) r0
            int r1 = r0.f276515h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f276515h = r1
            goto L18
        L13:
            j32.a r0 = new j32.a
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.f276513f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f276515h
            r3 = 2
            r4 = 1
            r5 = 0
            java.lang.String r6 = "Finder.FinderStreamLoaderTask"
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r0 = r0.f276512e
            g32.s2 r0 = (g32.s2) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto La4
        L31:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L39:
            long r7 = r0.f276511d
            kotlin.ResultKt.throwOnFailure(r14)
            goto L56
        L3f:
            kotlin.ResultKt.throwOnFailure(r14)
            long r7 = android.os.SystemClock.uptimeMillis()
            java.lang.String r14 = "requestCache: start"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r14, r5)
            r0.f276511d = r7
            r0.f276515h = r4
            java.lang.Object r14 = jq1.f.f(r13, r0)
            if (r14 != r1) goto L56
            return r1
        L56:
            g32.s2 r14 = (g32.s2) r14
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "requestCache: value = "
            r2.<init>(r4)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r5)
            if (r14 == 0) goto La5
            com.tencent.mm.plugin.finder.storage.a20 r2 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r2 = r2.a1()
            java.lang.Object r2 = r2.p()
            java.lang.Number r2 = (java.lang.Number) r2
            long r9 = r2.longValue()
            long r11 = android.os.SystemClock.uptimeMillis()
            long r11 = r11 - r7
            long r9 = r9 - r11
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "requestCache: loading delay = "
            r2.<init>(r4)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r5)
            r4 = 0
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 <= 0) goto La5
            r0.f276512e = r14
            r0.f276515h = r3
            java.lang.Object r0 = kotlinx.coroutines.j1.b(r9, r0)
            if (r0 != r1) goto La3
            return r1
        La3:
            r0 = r14
        La4:
            r14 = r0
        La5:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: j32.b.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
