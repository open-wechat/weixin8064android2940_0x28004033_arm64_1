package com.tencent.mm.plugin.luckymoney.ui;

import android.graphics.Color;
import android.util.Pair;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.d60;
import wq4.da5;
import wq4.f96;
import wq4.ja5;
import wq4.v43;

/* loaded from: classes10.dex */
public final class ao extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f138083d;

    /* renamed from: e, reason: collision with root package name */
    public CdnImageView f138084e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f138085f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f138086g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f138087h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f138088i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f138089m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f138090n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public static final void B3(ao aoVar, v43 v43Var) {
        aoVar.getClass();
        d60 d60Var = v43Var.f412227d;
        if (d60Var == null) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(d60Var.f397144g)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] reddot version is null, return", null);
            return;
        }
        AppCompatActivity activity = aoVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
        ja5 ja5VarY6 = ((LuckyMoneyPrepareUI) activity).Y6();
        if (ja5VarY6 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] local reddot is null, save reddot info", null);
            aoVar.G3(v43Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] version, local: " + ja5VarY6.f402205e + "\u3001svr:" + d60Var.f397144g, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(ja5VarY6.f402205e) && ja5VarY6.f402204d == 2 && d60Var.f397145h == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] old data is update_value\u3001new data is new_value \uff1a update old data to not show", null);
            ja5VarY6.f402207g = false;
            ja5VarY6.f402210m = false;
            aoVar.E3(ja5VarY6);
            com.tencent.mm.plugin.luckymoney.model.z4.a(ja5VarY6.f402205e);
            AppCompatActivity activity2 = aoVar.getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
            ((LuckyMoneyPrepareUI) activity2).f137890f2 = false;
            aoVar.L3();
            return;
        }
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_PREPARE_UI_ENVELOPE_ENTRANCE_CLICKED_LAST_TIME_LONG_SYNC, 0L);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) objM).longValue();
        long jH = com.tencent.mm.plugin.luckymoney.model.z4.h();
        boolean z16 = jLongValue > 0 && jH - jLongValue < 43200000;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] inSaveProtectTimeExternal: " + z16 + "\uff0c curTime\uff1a" + jH + " , lastClickEntranceTime: " + jLongValue, null);
        if (d60Var.f397141d && z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] inSaveProtectTimeExternal, ignore", null);
            return;
        }
        long jH2 = com.tencent.mm.plugin.luckymoney.model.z4.h() / 1000;
        Boolean boolC = com.tencent.mm.plugin.luckymoney.model.z4.c(d60Var.f397144g);
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(ja5VarY6.f402205e) && wk5.i0.o(ja5VarY6.f402205e, d60Var.f397144g, false, 2, null) && jH2 > ja5VarY6.f402209i;
        if (d60Var.f397141d) {
            kotlin.jvm.internal.o.d(boolC);
            if (boolC.booleanValue() || z17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] ReDot is expired or clicked. Don't show Red Dot", null);
                return;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(ja5VarY6.f402205e) || !wk5.i0.o(ja5VarY6.f402205e, d60Var.f397144g, false, 2, null)) {
            if (com.tencent.mm.plugin.luckymoney.model.z4.c(d60Var.f397144g).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] version exist, ignore save svr reddot info, version is " + d60Var.f397144g, null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] version not exists, new reddot version is " + d60Var.f397144g + ", is_show is " + d60Var.f397141d, null);
                aoVar.G3(v43Var);
                return;
            }
        }
        if (boolC.booleanValue() || jH2 >= ja5VarY6.f402209i) {
            if (d60Var.f397141d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] do nothing ", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] update local reddot is_show to false ", null);
            ja5VarY6.f402207g = false;
            ja5VarY6.f402210m = false;
            aoVar.E3(ja5VarY6);
            AppCompatActivity activity3 = aoVar.getActivity();
            kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
            ((LuckyMoneyPrepareUI) activity3).f137890f2 = false;
            aoVar.L3();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] update local reddot.is_show to: " + d60Var.f397141d, null);
        boolean z18 = d60Var.f397141d;
        ja5VarY6.f402207g = z18;
        ja5VarY6.f402210m = z18;
        aoVar.E3(ja5VarY6);
        if (!d60Var.f397141d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[handleSelectSkinEntryRedDotInfo] refresh local reddot show flag to false", null);
            AppCompatActivity activity4 = aoVar.getActivity();
            kotlin.jvm.internal.o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
            ((LuckyMoneyPrepareUI) activity4).f137890f2 = false;
        }
        aoVar.L3();
    }

    public final void C3() {
        AppCompatActivity activity = getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI = activity instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity : null;
        if (luckyMoneyPrepareUI != null ? luckyMoneyPrepareUI.f137891g2 : false) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[doNormalTextStyle] mSourceDisableStatus is true\uff0c set gone", null);
            TextView textView = this.f138090n;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        AppCompatActivity activity2 = getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = activity2 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity2 : null;
        if (!(luckyMoneyPrepareUI2 != null ? luckyMoneyPrepareUI2.b7() : false)) {
            TextView textView2 = this.f138090n;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        TextView textView3 = this.f138090n;
        if (textView3 != null) {
            textView3.setTextColor(Color.parseColor("#806B48"));
        }
        TextView textView4 = this.f138090n;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(0);
    }

    public final void D3(TextView textView) {
        AppCompatActivity activity = getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI = activity instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity : null;
        if (luckyMoneyPrepareUI != null ? luckyMoneyPrepareUI.b7() : false) {
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#806B48"));
            }
            com.tencent.mm.ui.oj.p0(textView != null ? textView.getPaint() : null);
        } else {
            if (textView != null) {
                textView.setTextColor(getActivity().getResources().getColor(R.color.FG_1));
            }
            com.tencent.mm.ui.oj.q0(textView != null ? textView.getPaint() : null);
        }
    }

    public final void E3(ja5 ja5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[updateSelectSkinEntryRedDotLocalData]", null);
        if (ja5Var == null) {
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
        ((LuckyMoneyPrepareUI) activity).f137889e2 = ja5Var;
        com.tencent.mm.plugin.luckymoney.model.z4.e(ja5Var);
    }

    public final String F3() {
        Object obj;
        if (!I3()) {
            return "";
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        com.tencent.mm.plugin.newtips.model.p pVarGa = jc3.i.ga();
        Pair pairC = pVarGa != null ? pVarGa.c(new nc3.c(57)) : null;
        if ((pairC != null ? (com.tencent.mm.plugin.newtips.model.q) pairC.first : null) != com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE || (obj = pairC.second) == null) {
            return "";
        }
        f96 f96Var = (f96) obj;
        if (com.tencent.mm.sdk.platformtools.x8.K0(f96Var != null ? f96Var.f398895e : null)) {
            return "";
        }
        f96 f96Var2 = (f96) pairC.second;
        if (f96Var2 != null) {
            return f96Var2.f398895e;
        }
        return null;
    }

    public final void G3(v43 v43Var) {
        d60 d60Var;
        ja5 ja5Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[saveSelectSkinEntryRedDotLocalDataAndRefresh]", null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
        LuckyMoneyPrepareUI luckyMoneyPrepareUI = (LuckyMoneyPrepareUI) activity;
        if (v43Var != null && (d60Var = v43Var.f412227d) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[doSaveLocalRedDotInfo] data source, is_show : " + Boolean.valueOf(d60Var.f397141d) + "\uff0c type\uff1a" + Integer.valueOf(d60Var.f397145h) + " , version: " + d60Var.f397144g + " , expired_time: " + Integer.valueOf(d60Var.f397146i) + ' ', null);
            ja5 ja5VarN = com.tencent.mm.plugin.luckymoney.model.z4.n();
            if (ja5VarN != null && ja5VarN.f402204d == 2 && d60Var.f397145h == 2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[doModifySelectSkinEntryLocalRedDotInfo] old and new data is update_value, add old version to hasClickRedDotVersionList", null);
                com.tencent.mm.plugin.luckymoney.model.z4.a(ja5VarN.f402205e);
                ja5VarN.f402207g = false;
                ja5VarN.f402210m = false;
                com.tencent.mm.plugin.luckymoney.model.z4.e(ja5VarN);
            }
            ja5Var = new ja5();
            boolean z16 = d60Var.f397141d;
            ja5Var.f402207g = z16;
            ja5Var.f402210m = z16;
            ja5Var.f402204d = d60Var.f397145h;
            String str = d60Var.f397143f;
            if (str == null) {
                str = "";
            }
            ja5Var.f402213p = str;
            String str2 = d60Var.f397144g;
            if (str2 == null) {
                str2 = "";
            }
            ja5Var.f402205e = str2;
            String str3 = d60Var.f397147m;
            ja5Var.f402218u = str3 != null ? str3 : "";
            ja5Var.f402208h = 0L;
            ja5Var.f402211n = 0L;
            int i16 = d60Var.f397146i;
            long jH = i16 > 0 ? i16 : (com.tencent.mm.plugin.luckymoney.model.z4.h() / 1000) + 604800;
            ja5Var.f402209i = jH;
            ja5Var.f402212o = jH;
            LinkedList wordings = d60Var.f397142e;
            if (wordings != null) {
                kotlin.jvm.internal.o.f(wordings, "wordings");
                if (!wordings.isEmpty()) {
                    Iterator it = wordings.iterator();
                    while (it.hasNext()) {
                        da5 da5Var = (da5) it.next();
                        if (da5Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(da5Var.f397251d) && !com.tencent.mm.sdk.platformtools.x8.K0(da5Var.f397252e)) {
                            if (kotlin.jvm.internal.o.b(da5Var.f397251d, "zh_CN")) {
                                ja5Var.f402214q = da5Var.f397252e;
                            } else if (kotlin.jvm.internal.o.b(da5Var.f397251d, "zh_HK")) {
                                ja5Var.f402215r = da5Var.f397252e;
                            } else if (kotlin.jvm.internal.o.b(da5Var.f397251d, "zh_TW")) {
                                ja5Var.f402216s = da5Var.f397252e;
                            } else if (kotlin.jvm.internal.o.b(da5Var.f397251d, "en")) {
                                ja5Var.f402217t = da5Var.f397252e;
                            }
                        }
                    }
                }
            }
            com.tencent.mm.plugin.luckymoney.model.z4.e(ja5Var);
        }
        luckyMoneyPrepareUI.f137889e2 = ja5Var;
        L3();
    }

    public final boolean I3() {
        AppCompatActivity activity = getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI = activity instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity : null;
        if (luckyMoneyPrepareUI != null ? luckyMoneyPrepareUI.f137891g2 : false) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[shouldShowPersonalRedDot] mSourceDisableStatus is true, return false", null);
            return false;
        }
        boolean zGa = ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ga();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[shouldShowPersonalRedDot] " + zGa, null);
        return zGa;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean J3() {
        /*
            r10 = this;
            androidx.appcompat.app.AppCompatActivity r0 = r10.getActivity()
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI"
            kotlin.jvm.internal.o.e(r0, r1)
            com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI r0 = (com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI) r0
            boolean r0 = r0.f137891g2
            r2 = 0
            java.lang.String r3 = "MicroMsg.RedDotUIC-PrepareUI"
            r4 = 0
            if (r0 == 0) goto L19
            java.lang.String r0 = "[shouldShowSelectSkinEntryPlazaNewRedDot] mSourceDisableStatus is true, return false"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            return r4
        L19:
            boolean r0 = r10.I3()
            if (r0 == 0) goto L25
            java.lang.String r0 = "[shouldShowSelectSkinEntryPlazaNewRedDot] shouldShowPersonalRedDot, return false"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            return r4
        L25:
            long r5 = com.tencent.mm.plugin.luckymoney.model.z4.h()
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r7
            androidx.appcompat.app.AppCompatActivity r0 = r10.getActivity()
            kotlin.jvm.internal.o.e(r0, r1)
            com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI r0 = (com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI) r0
            wq4.ja5 r0 = r0.Y6()
            if (r0 != 0) goto L41
            java.lang.String r0 = "[shouldShowSelectSkinEntryPlazaNewRedDot] redDotData == null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            return r4
        L41:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "[shouldShowSelectSkinEntryPlazaNewRedDot] version\uff1a "
            r1.<init>(r7)
            java.lang.String r7 = r0.f402205e
            r1.append(r7)
            java.lang.String r7 = ", type\uff1a"
            r1.append(r7)
            int r7 = r0.f402204d
            r1.append(r7)
            java.lang.String r7 = " , is_show\uff1a"
            r1.append(r7)
            boolean r7 = r0.f402207g
            r1.append(r7)
            java.lang.String r7 = " , currentTime\uff1a"
            r1.append(r7)
            r1.append(r5)
            java.lang.String r7 = ",  invalidateTimes\uff1a"
            r1.append(r7)
            long r7 = r0.f402209i
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            int r1 = r0.f402204d
            r7 = 1
            if (r1 == r7) goto L94
            r8 = 2
            if (r1 == r8) goto L88
            java.lang.String r0 = "[shouldShowSelectSkinEntryPlazaNewRedDot] unknown type"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            goto Lc4
        L88:
            long r8 = r0.f402209i
            int r1 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r1 >= 0) goto Lc4
            boolean r0 = r0.f402207g
            if (r0 == 0) goto Lc4
        L92:
            r4 = r7
            goto Lc4
        L94:
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r8 = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SELECT_SKIN_REDDOT_CLICKEDSKIN_INT_SYNC
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            java.lang.Object r1 = r1.m(r8, r9)
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.o.e(r1, r8)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r1 != r7) goto Lb9
            java.lang.String r0 = "[shouldShowSelectSkinEntryPlazaNewRedDot] user has clicked select skin entry, ignore show reddot"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            return r4
        Lb9:
            long r8 = r0.f402209i
            int r1 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r1 >= 0) goto Lc4
            boolean r0 = r0.f402207g
            if (r0 == 0) goto Lc4
            goto L92
        Lc4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[shouldShowSelectSkinEntryPlazaNewRedDot] shouldShow\uff1a"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.ao.J3():boolean");
    }

    public final boolean K3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
        if (((LuckyMoneyPrepareUI) activity).f137891g2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[shouldShowSelectSkinNormalRedDot] mSourceDisableStatus is true, return false", null);
            return false;
        }
        if (I3()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[shouldShowSelectSkinNormalRedDot] shouldShowPersonalRedDot, return false", null);
            return false;
        }
        if (J3()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RedDotUIC-PrepareUI", "[shouldShowSelectSkinNormalRedDot] shouldShowSelectSkinEntryPlazaNewRedDot, return false", null);
            return false;
        }
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        return ke0.a.g().f(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_STRING_SYNC, com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_HOME_STRING_SYNC);
    }

    public final void L3() {
        AppCompatActivity activity = getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI = activity instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity : null;
        TextView textView = luckyMoneyPrepareUI != null ? luckyMoneyPrepareUI.M : null;
        if (I3()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[updateSelectSkinEntryRedDotStyle] show personal reddot", null);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.f138090n;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            LinearLayout linearLayout = this.f138083d;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.f138087h;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            String strF3 = F3();
            if (strF3 == null || strF3.length() == 0) {
                TextView textView3 = this.f138088i;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
            } else {
                TextView textView4 = this.f138088i;
                if (textView4 != null) {
                    textView4.setText(strF3);
                }
                TextView textView5 = this.f138088i;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                D3(this.f138088i);
            }
            TextView textView6 = this.f138089m;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
        } else if (J3()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[updateSelectSkinEntryRedDotStyle] show plaza new reddot", null);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView7 = this.f138090n;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            LinearLayout linearLayout3 = this.f138083d;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            LinearLayout linearLayout4 = this.f138087h;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
            ja5 ja5VarY6 = ((LuckyMoneyPrepareUI) activity2).Y6();
            if (ja5VarY6 == null || com.tencent.mm.sdk.platformtools.x8.K0(ja5VarY6.f402213p)) {
                CdnImageView cdnImageView = this.f138084e;
                if (cdnImageView != null) {
                    cdnImageView.setVisibility(8);
                }
            } else {
                CdnImageView cdnImageView2 = this.f138084e;
                if (cdnImageView2 != null) {
                    cdnImageView2.setVisibility(0);
                }
                CdnImageView cdnImageView3 = this.f138084e;
                if (cdnImageView3 != null) {
                    cdnImageView3.setUrl(ja5VarY6.f402213p);
                }
            }
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
            ((LuckyMoneyPrepareUI) activity3).b7();
            AppCompatActivity activity4 = getActivity();
            kotlin.jvm.internal.o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
            String strG = com.tencent.mm.plugin.luckymoney.model.z4.g(((LuckyMoneyPrepareUI) activity4).Y6());
            if (com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
                TextView textView8 = this.f138085f;
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
            } else {
                TextView textView9 = this.f138085f;
                if (textView9 != null) {
                    textView9.setVisibility(0);
                }
                TextView textView10 = this.f138085f;
                if (textView10 != null) {
                    textView10.setText(strG);
                }
                D3(this.f138085f);
            }
            TextView textView11 = this.f138086g;
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
            AppCompatActivity activity5 = getActivity();
            kotlin.jvm.internal.o.e(activity5, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
            if (!((LuckyMoneyPrepareUI) activity5).f137890f2) {
                AppCompatActivity activity6 = getActivity();
                kotlin.jvm.internal.o.e(activity6, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI");
                ((LuckyMoneyPrepareUI) activity6).f137890f2 = true;
            }
        } else if (K3()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[updateSelectSkinEntryRedDotStyle] show normal reddot", null);
            if (textView != null) {
                textView.setVisibility(0);
            }
            C3();
            LinearLayout linearLayout5 = this.f138083d;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            LinearLayout linearLayout6 = this.f138087h;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(8);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedDotUIC-PrepareUI", "[updateSelectSkinEntryRedDotStyle] dont show any reddot", null);
            if (textView != null) {
                textView.setVisibility(8);
            }
            C3();
            LinearLayout linearLayout7 = this.f138083d;
            if (linearLayout7 != null) {
                linearLayout7.setVisibility(8);
            }
            LinearLayout linearLayout8 = this.f138087h;
            if (linearLayout8 != null) {
                linearLayout8.setVisibility(8);
            }
        }
        AppCompatActivity activity7 = getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = activity7 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity7 : null;
        boolean zB7 = luckyMoneyPrepareUI2 != null ? luckyMoneyPrepareUI2.b7() : false;
        AppCompatActivity activity8 = getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI3 = activity8 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity8 : null;
        LinearLayout linearLayout9 = luckyMoneyPrepareUI3 != null ? luckyMoneyPrepareUI3.f137893h2 : null;
        if (zB7) {
            if (linearLayout9 != null) {
                linearLayout9.setBackgroundResource(R.color.aby);
            }
        } else if (linearLayout9 != null) {
            linearLayout9.setBackgroundResource(R.color.a9e);
        }
        float fB = is4.a.b(getContext(), 8);
        if (linearLayout9 != null) {
            linearLayout9.setOutlineProvider(new t55.a(true, true, fB));
        }
        if (linearLayout9 == null) {
            return;
        }
        linearLayout9.setClipToOutline(true);
    }
}
