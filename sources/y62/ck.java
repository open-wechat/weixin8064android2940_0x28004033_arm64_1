package y62;

import wq4.i47;

/* loaded from: classes.dex */
public final class ck extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ nk f430379d;

    /* renamed from: e */
    public final /* synthetic */ boolean f430380e;

    /* renamed from: f */
    public final /* synthetic */ i47 f430381f;

    /* renamed from: g */
    public final /* synthetic */ boolean f430382g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(nk nkVar, boolean z16, i47 i47Var, boolean z17) {
        super(0);
        this.f430379d = nkVar;
        this.f430380e = z16;
        this.f430381f = i47Var;
        this.f430382g = z17;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        if (r8.h4(r1, r2 != null ? java.lang.Integer.valueOf(r2.getInteger(2)) : null) != false) goto L44;
     */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r15 = this;
            g92.g r0 = g92.g.f236858e
            java.lang.Class<zd2.x0> r1 = zd2.x0.class
            y62.nk r8 = r15.f430379d
            androidx.lifecycle.c1 r1 = r8.business(r1)
            zd2.x0 r1 = (zd2.x0) r1
            wq4.jp1 r1 = r1.f444317q
            r2 = 0
            long r3 = r1.getLong(r2)
            boolean r12 = r15.f430380e
            wq4.i47 r1 = r15.f430381f
            int r13 = r1.f401334d
            g92.d r14 = r8.F
            r0.getClass()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "dolike "
            r5.<init>(r6)
            r5.append(r3)
            r6 = 32
            r5.append(r6)
            r5.append(r12)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "Finder.FinderLiveLikeActionMgr"
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r7)
            g92.c r5 = new g92.c
            r9 = r5
            r10 = r3
            r9.<init>(r10, r12, r13, r14)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.util.concurrent.ConcurrentHashMap r4 = r0.f236861c
            r4.put(r3, r5)
            g92.j r3 = new g92.j
            r3.<init>(r5)
            g92.e r4 = new g92.e
            r4.<init>(r0, r5)
            pj0.o r0 = r0.f236859a
            r0.b(r3, r4)
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r0 = r8.f431347u
            boolean r3 = r15.f430380e
            if (r3 == 0) goto L9b
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SHOW_LIKE_RECOMMEND_ROLE_BOOLEAN_SYNC
            boolean r2 = r3.o(r4, r2)
            java.lang.String r3 = r8.f431342p
            java.lang.String r4 = "[likeOrCancel] "
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r7)
            if (r2 != 0) goto L92
            androidx.lifecycle.j0 r2 = r8.f431349w
            java.lang.Object r2 = r2.getValue()
            wq4.uy1 r2 = (wq4.uy1) r2
            if (r2 == 0) goto L8a
            r3 = 2
            int r2 = r2.getInteger(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L8b
        L8a:
            r2 = r7
        L8b:
            boolean r1 = r8.h4(r1, r2)
            if (r1 == 0) goto L92
            goto Ldf
        L92:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
            y62.nk.Y3(r8)
            goto Lc5
        L9b:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.postValue(r1)
            boolean r0 = r15.f430382g
            if (r0 == 0) goto Lc5
            android.content.Context r0 = r8.B3()
            int r1 = com.tencent.mm.ui.widget.dialog.c4.f198366n
            com.tencent.mm.ui.widget.dialog.b4 r1 = new com.tencent.mm.ui.widget.dialog.b4
            r1.<init>(r0)
            r0 = 2131691166(0x7f0f069e, float:1.9011396E38)
            r1.b(r0)
            android.content.Context r0 = r8.B3()
            r2 = 2131764188(0x7f1023dc, float:1.9159502E38)
            java.lang.String r0 = r0.getString(r2)
            r1.f198353c = r0
            r1.c()
        Lc5:
            kotlinx.coroutines.q2 r0 = r8.f431351y
            if (r0 == 0) goto Lcd
            r1 = 1
            kotlinx.coroutines.o2.a(r0, r7, r1, r7)
        Lcd:
            r3 = 0
            r4 = 0
            y62.bk r5 = new y62.bk
            java.lang.String r0 = "likeOrCancel"
            r5.<init>(r8, r0, r7)
            r6 = 3
            r7 = 0
            r2 = r8
            kotlinx.coroutines.q2 r0 = ld2.u.p(r2, r3, r4, r5, r6, r7)
            r8.f431351y = r0
        Ldf:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ck.invoke():java.lang.Object");
    }
}
