package ao3;

import xn3.a0;

/* loaded from: classes13.dex */
public final class d implements jn3.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f8272a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f8273b;

    public d(a0 a0Var, f fVar) {
        this.f8272a = a0Var;
        this.f8273b = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    @Override // jn3.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(xn3.d0 r11) {
        /*
            r10 = this;
            r0 = 0
            xn3.a0 r1 = r10.f8272a
            if (r11 == 0) goto L15
            java.util.ArrayList r2 = r11.f425525d
            if (r2 == 0) goto L12
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L10
            goto L12
        L10:
            r2 = r0
            goto L13
        L12:
            r2 = 1
        L13:
            if (r2 == 0) goto L1c
        L15:
            com.tencent.mm.plugin.scanner.model.h r2 = r1.f425492e
            r3 = 24
            com.tencent.mm.plugin.scanner.model.i.a(r3, r2)
        L1c:
            com.tencent.mm.plugin.scanner.model.h1.f149564f = r0
            ao3.f r2 = r10.f8273b
            if (r11 == 0) goto L45
            java.util.ArrayList r3 = r11.f425525d
            if (r3 == 0) goto L45
            java.util.Iterator r3 = r3.iterator()
        L2a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L45
            java.lang.Object r4 = r3.next()
            xn3.c0 r4 = (xn3.c0) r4
            xn3.p r5 = r2.f8275d
            byte[] r6 = r5.f425573h
            r4.f425511c = r6
            int r5 = r5.f425574i
            r4.f425512d = r5
            com.tencent.mm.plugin.scanner.model.h r5 = r1.f425492e
            r4.f425519k = r5
            goto L2a
        L45:
            java.util.ArrayList r3 = r1.f425491d
            java.util.Iterator r3 = r3.iterator()
        L4b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto La2
            java.lang.Object r4 = r3.next()
            int r5 = r0 + 1
            if (r0 < 0) goto L9d
            xn3.z r4 = (xn3.z) r4
            if (r11 == 0) goto L9b
            java.util.ArrayList r6 = r11.f425525d
            if (r6 == 0) goto L9b
            java.lang.Object r0 = ph5.n0.Y(r6, r0)
            xn3.c0 r0 = (xn3.c0) r0
            if (r0 == 0) goto L9b
            int r6 = r4.f425606h
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            com.tencent.mm.plugin.scanner.model.ScanProductInfo r7 = r0.f425509a
            int r8 = r7.getId()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            int r9 = r0.hashCode()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r8, r9}
            java.lang.String r8 = "MicroMsg.AiScanImageGetProductTask"
            java.lang.String r9 = "getProductTask uploadFullImage success set origin trackId: %s, trackId: %s, hashCode: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r9, r6)
            int r6 = r7.getId()
            r4.f425606h = r6
            java.lang.String r4 = r4.f425609k
            java.lang.String r6 = "<set-?>"
            kotlin.jvm.internal.o.g(r4, r6)
            r0.f425520l = r4
        L9b:
            r0 = r5
            goto L4b
        L9d:
            ph5.c0.p()
            r11 = 0
            throw r11
        La2:
            ao3.a r0 = r2.f8276e
            ao3.c r3 = new ao3.c
            r3.<init>(r2, r1)
            r0.i(r11, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ao3.d.a(xn3.d0):void");
    }
}
