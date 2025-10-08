package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.MMPAGView;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class d3 {

    /* renamed from: a */
    public static final d3 f136561a = new d3();

    /* renamed from: b */
    public static final String f136562b = q7.b("luckymoney_resource") + "/dynamicPagResource/";

    /* renamed from: c */
    public static final String f136563c = "bubble/";

    /* renamed from: d */
    public static final String f136564d = "crop/";

    /* renamed from: e */
    public static final String f136565e = "cover/";

    /* renamed from: f */
    public static final String f136566f = "detail/";

    /* renamed from: g */
    public static final String f136567g = "bubble_atmosphere/";

    /* renamed from: h */
    public static final String f136568h = "cover_atmosphere/";

    /* renamed from: i */
    public static final String f136569i = "detail_atmosphere/";

    /* renamed from: j */
    public static final String f136570j = ".pag";

    public final void a(String str, String str2, kotlinx.coroutines.x0 x0Var, com.tencent.mm.wallet_core.model.y1 y1Var) {
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                if (w6.k(str2)) {
                    if (y1Var != null) {
                        y1Var.a(new com.tencent.mm.wallet_core.model.r1(str2));
                        return;
                    }
                    return;
                } else {
                    if (x0Var != null) {
                        kotlinx.coroutines.l.d(x0Var, null, null, new t2(str, str2, y1Var, null), 3, null);
                        return;
                    }
                    return;
                }
            }
        }
        if (y1Var != null) {
            com.tencent.mm.wallet_core.model.z1 z1Var = com.tencent.mm.wallet_core.model.z1.f200684a;
            y1Var.a(new com.tencent.mm.wallet_core.model.q1(CodecError.CONFIG_SURFACE_NULL));
        }
    }

    public final void b(em3 em3Var, int i16, kotlinx.coroutines.x0 x0Var, com.tencent.mm.wallet_core.model.y1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (em3Var == null) {
            com.tencent.mm.wallet_core.model.z1 z1Var = com.tencent.mm.wallet_core.model.z1.f200684a;
            callback.a(new com.tencent.mm.wallet_core.model.q1(CodecError.CONFIG_SURFACE_NULL));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "[get luckymoney pag resource] type : %s, subtype\uff1a%s", Integer.valueOf(i16), Integer.valueOf(em3Var.f398297e));
        int i17 = em3Var.f398297e;
        if (i17 <= 0) {
            e(em3Var, i16, x0Var, callback);
            return;
        }
        String strD = d(i17, i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "[luckymoney pag resource] get local result-path is\uff1a%s", strD);
        if (!(strD.length() == 0)) {
            callback.a(new com.tencent.mm.wallet_core.model.r1(strD));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "[luckymoney pag resource] use local failed\uff0ctry use net", null);
        String str = t3.f136910d;
        ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).aa(58);
        e(em3Var, i16, x0Var, callback);
    }

    public final String c(String str, String str2) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str2 == null || str2.length() == 0) {
            return "";
        }
        String str3 = f136562b;
        if (!w6.k(str3)) {
            w6.v(str3);
        }
        if (!w6.k(str3 + str2)) {
            w6.v(str3 + str2);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str3);
        sb6.append(str2);
        sb6.append("MMPag_LuckyMoney_");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
        sb6.append(f136570j);
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(int r8, int r9) {
        /*
            r7 = this;
            r0 = 0
            java.lang.String r1 = "MicroMsg.LuckyMoneyEnvelopePagLogic"
            java.lang.String r2 = ""
            if (r8 != 0) goto Ld
            java.lang.String r8 = "[getPagBySubType] subtype == 0, return"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r0)
            return r2
        Ld:
            java.lang.String r3 = com.tencent.mm.plugin.luckymoney.model.t3.b(r8)
            com.tencent.mm.plugin.luckymoney.model.v3 r4 = new com.tencent.mm.plugin.luckymoney.model.v3
            r4.<init>()
            r4.field_subtype = r8
            j13.m r8 = j13.m.ma()
            ma5.i r8 = r8.f276054m
            java.lang.Object r8 = r8.a()
            com.tencent.mm.plugin.luckymoney.model.w3 r8 = (com.tencent.mm.plugin.luckymoney.model.w3) r8
            r5 = 0
            java.lang.String[] r6 = new java.lang.String[r5]
            boolean r8 = r8.get(r4, r6)
            r4 = 1
            if (r8 == 0) goto Lbb
            if (r9 == 0) goto La9
            if (r9 == r4) goto L97
            r8 = 2
            if (r9 == r8) goto L85
            r8 = 3
            if (r9 == r8) goto L73
            switch(r9) {
                case 9: goto L61;
                case 10: goto L4f;
                case 11: goto L3d;
                default: goto L3b;
            }
        L3b:
            goto Lbb
        L3d:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            java.lang.String r9 = "detail_atmosphere.pag"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            goto Lbc
        L4f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            java.lang.String r9 = "cover_atmosphere.pag"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            goto Lbc
        L61:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            java.lang.String r9 = "bubble_atmosphere.pag"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            goto Lbc
        L73:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            java.lang.String r9 = "minilogo.pag"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            goto Lbc
        L85:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            java.lang.String r9 = "detail.pag"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            goto Lbc
        L97:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            java.lang.String r9 = "cover.pag"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            goto Lbc
        La9:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            java.lang.String r9 = "bubble.pag"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            goto Lbc
        Lbb:
            r8 = r2
        Lbc:
            int r9 = r8.length()
            if (r9 != 0) goto Lc3
            r5 = r4
        Lc3:
            if (r5 != 0) goto Ld5
            boolean r9 = com.tencent.mm.vfs.w6.k(r8)
            if (r9 == 0) goto Ld5
            java.lang.String r9 = "[getPagBySubType] get local res success, path \uff1a"
            java.lang.String r9 = r9.concat(r8)
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r0)
            return r8
        Ld5:
            java.lang.String r8 = "[getPagBySubType] get res failed"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r8, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.d3.d(int, int):java.lang.String");
    }

    public final void e(em3 hbEnvelopSource, int i16, kotlinx.coroutines.x0 x0Var, com.tencent.mm.wallet_core.model.y1 y1Var) {
        String strC;
        kotlin.jvm.internal.o.g(hbEnvelopSource, "hbEnvelopSource");
        fm3 fm3Var = hbEnvelopSource.f398299g;
        String str = null;
        if (fm3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopePagLogic", "hbEnvelopSource.sourceObject == null", null);
            if (y1Var != null) {
                com.tencent.mm.wallet_core.model.z1 z1Var = com.tencent.mm.wallet_core.model.z1.f200684a;
                y1Var.a(new com.tencent.mm.wallet_core.model.q1(CodecError.CONFIG_SURFACE_NULL));
                return;
            }
            return;
        }
        if (i16 == 0) {
            str = fm3Var.f399183w;
            strC = c(str, f136563c);
        } else if (i16 == 1) {
            str = fm3Var.f399184x;
            strC = c(str, f136565e);
        } else if (i16 == 2) {
            str = fm3Var.f399185y;
            strC = c(str, f136566f);
        } else if (i16 != 3) {
            switch (i16) {
                case 9:
                    str = fm3Var.E;
                    strC = c(str, f136567g);
                    break;
                case 10:
                    str = fm3Var.F;
                    strC = c(str, f136568h);
                    break;
                case 11:
                    str = fm3Var.G;
                    strC = c(str, f136569i);
                    break;
                default:
                    strC = null;
                    break;
            }
        } else {
            str = fm3Var.f399182v;
            strC = c(str, f136564d);
        }
        a(str, strC, x0Var, y1Var);
    }

    public final void f(int i16, String str, ListScrollPAGView pagView) {
        kotlin.jvm.internal.o.g(pagView, "pagView");
        g(i16, str, pagView, true);
    }

    public final void g(int i16, String str, ListScrollPAGView pagView, boolean z16) {
        kotlin.jvm.internal.o.g(pagView, "pagView");
        if (str == null || str.length() == 0) {
            return;
        }
        pagView.n();
        ((rd5.t0) rd5.t0.f344539d).g(new b3(i16, pagView, str, z16));
    }

    public final void h(int i16, String str, MMPAGView mMPAGView) {
        if (mMPAGView != null) {
            if (str == null || str.length() == 0) {
                return;
            }
            mMPAGView.n();
            ((rd5.t0) rd5.t0.f344539d).g(new y2(i16, mMPAGView, str, true));
        }
    }

    public final void i(ListScrollPAGView pagView) {
        kotlin.jvm.internal.o.g(pagView, "pagView");
        pagView.n();
        pagView.setProgress(0.0d);
        ((rd5.t0) rd5.t0.f344539d).g(new v2(pagView));
    }

    public final void j(ListScrollPAGView pagView) {
        kotlin.jvm.internal.o.g(pagView, "pagView");
        ((rd5.t0) rd5.t0.f344539d).B(new c3(pagView));
    }
}
