package pb0;

/* loaded from: classes8.dex */
public final class r1 extends com.tencent.mm.sdk.event.n {
    public r1() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r6) throws org.json.JSONException {
        /*
            r5 = this;
            com.tencent.mm.autogen.events.UpdatePackageEvent r6 = (com.tencent.mm.autogen.events.UpdatePackageEvent) r6
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r6, r0)
            dl.yz r6 = r6.f52261g
            int r0 = r6.f214687a
            r1 = 11
            r2 = 0
            if (r0 != r1) goto L67
            java.util.List r6 = r6.f214688b
            r0 = 0
            java.lang.String r1 = "MicroMsg.UpdateMassSendPlaceTopListener"
            if (r6 == 0) goto L62
            java.util.LinkedList r6 = (java.util.LinkedList) r6
            int r3 = r6.size()
            if (r3 > 0) goto L20
            goto L62
        L20:
            java.lang.Object r6 = r6.get(r2)
            wq4.vr4 r6 = (wq4.vr4) r6
            wq4.nh5 r6 = r6.f412772h
            byte[] r6 = yy0.j1.d(r6)
            if (r6 == 0) goto L67
            int r3 = r6.length
            if (r3 != 0) goto L32
            goto L67
        L32:
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = wk5.c.f393260a
            r3.<init>(r6, r4)
            java.lang.Class<pb0.a3> r6 = pb0.a3.class
            bv4.m r6 = bv4.n0.c(r6)
            pb0.a3 r6 = (pb0.a3) r6
            java.lang.String r4 = r6.f326237u
            boolean r4 = kotlin.jvm.internal.o.b(r3, r4)
            if (r4 == 0) goto L53
            java.lang.String r6 = "the same result : %s"
            java.lang.String r6 = r6.concat(r3)
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r0)
            goto L67
        L53:
            java.lang.String r0 = "UpdatePackageEvent: %s"
            java.lang.Object[] r4 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
            uf4.b.e(r3)
            r6.f326237u = r3
            goto L67
        L62:
            java.lang.String r6 = "empty UpdatePackageEvent"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r6, r0)
        L67:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: pb0.r1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}
