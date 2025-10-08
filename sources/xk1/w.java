package xk1;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f424401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMWebView f424402e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(d0 d0Var, MMWebView mMWebView) {
        super(0);
        this.f424401d = d0Var;
        this.f424402e = mMWebView;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r6 = this;
            xk1.d0 r0 = r6.f424401d
            r1 = 0
            android.content.Intent r2 = r0.d0()     // Catch: java.lang.Exception -> L46
            java.lang.String r3 = com.tencent.mm.ui.x2.f199143l     // Catch: java.lang.Exception -> L46
            java.lang.String r4 = "KTmplSession"
            kotlin.jvm.internal.o.f(r3, r4)     // Catch: java.lang.Exception -> L46
            byte[] r2 = r2.getByteArrayExtra(r3)     // Catch: java.lang.Exception -> L46
            if (r2 == 0) goto L38
            int r3 = r2.length     // Catch: java.lang.Exception -> L46
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L1b
            r3 = r4
            goto L1c
        L1b:
            r3 = r5
        L1c:
            r3 = r3 ^ r4
            if (r3 == 0) goto L38
            java.lang.Class<wq4.sz4> r3 = wq4.sz4.class
            java.lang.Object r3 = r3.newInstance()     // Catch: java.lang.Exception -> L2e
            r4 = r3
            com.tencent.mm.protobuf.f r4 = (com.tencent.mm.protobuf.f) r4     // Catch: java.lang.Exception -> L2e
            r4.parseFrom(r2)     // Catch: java.lang.Exception -> L2e
            com.tencent.mm.protobuf.f r3 = (com.tencent.mm.protobuf.f) r3     // Catch: java.lang.Exception -> L2e
            goto L39
        L2e:
            r2 = move-exception
            java.lang.String r3 = "Intent.decodeProtoBuffer"
            java.lang.String r4 = "decode ProtoBuffer"
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L46
            com.tencent.mm.sdk.platformtools.m2.n(r3, r2, r4, r5)     // Catch: java.lang.Exception -> L46
        L38:
            r3 = r1
        L39:
            wq4.sz4 r3 = (wq4.sz4) r3     // Catch: java.lang.Exception -> L46
            if (r3 == 0) goto L3e
            goto Lab
        L3e:
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException     // Catch: java.lang.Exception -> L46
            java.lang.String r3 = "TmplSession"
            r2.<init>(r3)     // Catch: java.lang.Exception -> L46
            throw r2     // Catch: java.lang.Exception -> L46
        L46:
            r2 = move-exception
            java.lang.String r3 = r0.B1()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "session is null, "
            r4.<init>(r5)
            java.lang.String r2 = r2.getMessage()
            r4.append(r2)
            r2 = 32
            r4.append(r2)
            android.content.Intent r2 = r0.d0()
            java.lang.String r2 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.s.d(r2)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r1)
            r1 = 153(0x99, float:2.14E-43)
            tj4.a.c(r1)
            com.tencent.mm.plugin.report.service.g0 r1 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            android.content.Intent r0 = r0.d0()
            java.lang.String r0 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.s.d(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            r2 = 17260(0x436c, float:2.4186E-41)
            r1.c(r2, r0)
            com.tencent.mm.ui.widget.MMWebView r0 = r6.f424402e
            android.content.Context r1 = r0.getActivityContextIfHas()
            boolean r1 = r1 instanceof android.app.Activity
            if (r1 == 0) goto La6
            android.content.Context r0 = r0.getActivityContextIfHas()
            java.lang.String r1 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.o.e(r0, r1)
            android.app.Activity r0 = (android.app.Activity) r0
            r0.finish()
        La6:
            wq4.sz4 r3 = new wq4.sz4
            r3.<init>()
        Lab:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: xk1.w.invoke():java.lang.Object");
    }
}
