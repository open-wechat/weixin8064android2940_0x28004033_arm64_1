package ea1;

import java.util.Map;

/* loaded from: classes7.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f219966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f219967e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f219968f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f219969g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, String str, Map map, int i17) {
        super(1);
        this.f219966d = i16;
        this.f219967e = str;
        this.f219968f = map;
        this.f219969g = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bb  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r13) {
        /*
            r12 = this;
            android.view.View r13 = (android.view.View) r13
            java.lang.String r0 = "it"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "on force notify click, jump type: "
            r13.<init>(r0)
            int r0 = r12.f219966d
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            java.lang.String r1 = "MicroMsg.DyeingTemplateMsgHandler"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r2)
            java.lang.Class<e10.s> r13 = e10.s.class
            bv4.m r13 = bv4.n0.c(r13)
            e10.s r13 = (e10.s) r13
            d10.k r13 = (d10.k) r13
            e10.r r13 = r13.aa()
            as2.l1 r13 = (as2.l1) r13
            java.util.ArrayList r13 = r13.f8960q
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r13 = r13.iterator()
        L38:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r13.next()
            boolean r5 = r4 instanceof e10.m
            if (r5 == 0) goto L38
            r3.add(r4)
            goto L38
        L4a:
            int r10 = r3.size()
            java.lang.Class<e10.q> r13 = e10.q.class
            bv4.m r13 = bv4.n0.c(r13)
            e10.q r13 = (e10.q) r13
            r7 = 1
            r8 = 5
            java.lang.String r9 = ""
            java.lang.String r11 = r12.f219967e
            r6 = r13
            xr2.c0 r6 = (xr2.c0) r6
            r6.ma(r7, r8, r9, r10, r11)
            int r13 = r12.f219969g
            if (r0 == 0) goto Ld5
            r3 = 2
            if (r0 == r3) goto L6f
            ea1.c r0 = ea1.c.f219970d
            r0.aa(r13)
            goto Lda
        L6f:
            ea1.c r0 = ea1.c.f219970d
            java.util.Map r3 = r12.f219968f
            java.lang.String r4 = "$values"
            kotlin.jvm.internal.o.f(r3, r4)
            r0.getClass()
            java.lang.String r4 = "handleGameForcePushJump2H5"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r2)
            java.lang.String r4 = ".msgsource.forcepushinfov2.forcepushinfocontent.jumpinfo"
            java.lang.Object r3 = r3.get(r4)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r4 != 0) goto La6
            lf0.g r4 = new lf0.g     // Catch: lf0.f -> L9b
            r4.<init>(r3)     // Catch: lf0.f -> L9b
            java.lang.String r3 = "url"
            java.lang.String r3 = r4.optString(r3)     // Catch: lf0.f -> L9b
            goto Lac
        L9b:
            r3 = move-exception
            java.lang.String r4 = "parse json fail"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r4, r3)
            goto Lab
        La6:
            java.lang.String r3 = "jump info is empty"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r2)
        Lab:
            r3 = r2
        Lac:
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r4 == 0) goto Lbb
            java.lang.String r3 = "handleGameForcePushJump2H5 jumpUrl illegal, fallback to jump to service notify"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r3, r2)
            r0.aa(r13)
            goto Lda
        Lbb:
            android.content.Intent r13 = new android.content.Intent
            r13.<init>()
            java.lang.String r0 = "rawUrl"
            r13.putExtra(r0, r3)
            java.lang.String r0 = "forcePushJumpToH5"
            nl.w.g(r13, r0)
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "webview"
            java.lang.String r3 = ".ui.tools.WebViewUI"
            oq4.l.j(r0, r1, r3, r13, r2)
            goto Lda
        Ld5:
            ea1.c r0 = ea1.c.f219970d
            r0.aa(r13)
        Lda:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ea1.b.invoke(java.lang.Object):java.lang.Object");
    }
}
