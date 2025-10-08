package px2;

/* loaded from: classes6.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f331715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(String str) {
        super(0);
        this.f331715d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d4  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.lang.Throwable {
        /*
            r9 = this;
            px2.k r0 = px2.l0.f331762q
            r0.getClass()
            java.lang.String r1 = r9.f331715d
            java.lang.String r2 = "message"
            kotlin.jvm.internal.o.g(r1, r2)
            java.lang.String r2 = "receive handoff request:"
            java.lang.String r2 = r2.concat(r1)
            java.lang.String r3 = "HandOff.RequestProcessor"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            ox2.c r2 = new ox2.c
            r2.<init>()
            r3 = 0
            java.nio.charset.Charset r5 = wk5.c.f393260a     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            byte[] r1 = r1.getBytes(r5)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.o.f(r1, r5)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            org.xmlpull.v1.XmlPullParser r1 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            java.lang.String r5 = "newPullParser(...)"
            kotlin.jvm.internal.o.f(r1, r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            java.lang.String r5 = "http://xmlpull.org/v1/doc/features.html#process-namespaces"
            r1.setFeature(r5, r3)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r1.setInput(r6, r4)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r1.nextTag()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r2.a(r1)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r6.close()
            goto L63
        L4a:
            r0 = move-exception
            goto Ldd
        L4d:
            r1 = move-exception
            r4 = r6
            goto L54
        L50:
            r0 = move-exception
            goto Ldc
        L53:
            r1 = move-exception
        L54:
            java.lang.String r5 = "MicroMsg.BaseXmlContent"
            java.lang.String r6 = "safeParse error"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L50
            com.tencent.mm.sdk.platformtools.m2.n(r5, r1, r6, r3)     // Catch: java.lang.Throwable -> L50
            if (r4 == 0) goto L63
            r4.close()
        L63:
            nx2.k r1 = r2.f323048a
            java.util.Collection r2 = r1.f315099b
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L6d:
            boolean r3 = r2.hasNext()
            r4 = 1
            if (r3 == 0) goto Lcc
            java.lang.Object r3 = r2.next()
            com.tencent.mm.plugin.handoff.model.HandOff r3 = (com.tencent.mm.plugin.handoff.model.HandOff) r3
            int r5 = r1.f315098a
            java.util.Map r6 = r0.f331747a
            java.util.Map r7 = r0.f331748b
            java.util.Map r8 = r0.f331749c
            if (r5 == r4) goto Laa
            r4 = 2
            if (r5 == r4) goto L88
            goto L6d
        L88:
            java.lang.String r4 = r3.getId()
            boolean r4 = r8.containsKey(r4)
            if (r4 != 0) goto L9b
            java.lang.String r4 = r3.getId()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r8.put(r4, r5)
        L9b:
            java.lang.String r4 = r3.getId()
            r6.remove(r4)
            java.lang.String r4 = r3.getId()
            r7.put(r4, r3)
            goto L6d
        Laa:
            java.lang.String r4 = r3.getId()
            boolean r4 = r8.containsKey(r4)
            if (r4 != 0) goto Lbd
            java.lang.String r4 = r3.getId()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r8.put(r4, r5)
        Lbd:
            java.lang.String r4 = r3.getId()
            r7.remove(r4)
            java.lang.String r4 = r3.getId()
            r6.put(r4, r3)
            goto L6d
        Lcc:
            px2.j r0 = r0.f331750d
            boolean r1 = r0.hasMessages(r4)
            if (r1 != 0) goto Ld9
            r1 = 1000(0x3e8, double:4.94E-321)
            r0.sendEmptyMessageDelayed(r4, r1)
        Ld9:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        Ldc:
            r6 = r4
        Ldd:
            if (r6 == 0) goto Le2
            r6.close()
        Le2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: px2.e0.invoke():java.lang.Object");
    }
}
