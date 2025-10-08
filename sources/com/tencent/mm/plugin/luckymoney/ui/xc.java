package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Activity;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
public final class xc extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f139019d;

    /* renamed from: e, reason: collision with root package name */
    public CdnImageView f139020e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f139021f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f139022g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f139023h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f139024i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f139025m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f139026n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public static final void B3(xc xcVar, v43 v43Var) {
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI;
        xcVar.getClass();
        d60 d60Var = v43Var.f412227d;
        if (d60Var == null) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(d60Var.f397144g)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] reddot version is null, return", null);
            return;
        }
        AppCompatActivity activity = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        ja5 ja5VarW6 = luckyMoneyNewPrepareUI2 != null ? luckyMoneyNewPrepareUI2.W6() : null;
        if (ja5VarW6 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] local reddot is null, save reddot info", null);
            xcVar.J3(v43Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] version, local: " + ja5VarW6.f402205e + "\u3001svr:" + d60Var.f397144g, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(ja5VarW6.f402205e) && ja5VarW6.f402204d == 2 && d60Var.f397145h == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] old data is update_value\u3001new data is new_value \uff1a update old data to not show", null);
            ja5VarW6.f402207g = false;
            ja5VarW6.f402210m = false;
            xcVar.E3(ja5VarW6);
            com.tencent.mm.plugin.luckymoney.model.z4.a(ja5VarW6.f402205e);
            AppCompatActivity activity2 = xcVar.getActivity();
            luckyMoneyNewPrepareUI = activity2 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity2 : null;
            if (luckyMoneyNewPrepareUI != null) {
                luckyMoneyNewPrepareUI.f137558a2 = false;
            }
            xcVar.O3();
            return;
        }
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_PREPARE_UI_ENVELOPE_ENTRANCE_CLICKED_LAST_TIME_LONG_SYNC, 0L);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) objM).longValue();
        long jH = com.tencent.mm.plugin.luckymoney.model.z4.h();
        boolean z16 = jLongValue > 0 && jH - jLongValue < 43200000;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] inSaveProtectTimeExternal: " + z16 + "\uff0c curTime\uff1a" + jH + " , lastClickEntranceTime: " + jLongValue, null);
        if (d60Var.f397141d && z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] inSaveProtectTimeExternal, ignore", null);
            return;
        }
        long jH2 = com.tencent.mm.plugin.luckymoney.model.z4.h() / 1000;
        Boolean boolC = com.tencent.mm.plugin.luckymoney.model.z4.c(d60Var.f397144g);
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(ja5VarW6.f402205e) && wk5.i0.o(ja5VarW6.f402205e, d60Var.f397144g, false, 2, null) && jH2 > ja5VarW6.f402209i;
        if (d60Var.f397141d) {
            kotlin.jvm.internal.o.d(boolC);
            if (boolC.booleanValue() || z17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] ReDot is expired or clicked. Don't show Red Dot", null);
                return;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(ja5VarW6.f402205e) || !wk5.i0.o(ja5VarW6.f402205e, d60Var.f397144g, false, 2, null)) {
            if (com.tencent.mm.plugin.luckymoney.model.z4.c(d60Var.f397144g).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] version exist, ignore save svr reddot info, version is " + d60Var.f397144g, null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] version not exists, new reddot version is " + d60Var.f397144g + ", is_show is " + d60Var.f397141d, null);
                xcVar.J3(v43Var);
                return;
            }
        }
        if (boolC.booleanValue() || jH2 >= ja5VarW6.f402209i) {
            if (d60Var.f397141d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] do nothing ", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] update local reddot is_show to false ", null);
            ja5VarW6.f402207g = false;
            ja5VarW6.f402210m = false;
            xcVar.E3(ja5VarW6);
            AppCompatActivity activity3 = xcVar.getActivity();
            luckyMoneyNewPrepareUI = activity3 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity3 : null;
            if (luckyMoneyNewPrepareUI != null) {
                luckyMoneyNewPrepareUI.f137558a2 = false;
            }
            xcVar.O3();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] update local reddot.is_show to: " + d60Var.f397141d, null);
        boolean z18 = d60Var.f397141d;
        ja5VarW6.f402207g = z18;
        ja5VarW6.f402210m = z18;
        xcVar.E3(ja5VarW6);
        if (!d60Var.f397141d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[handleSelectSkinEntryRedDotInfo] refresh local reddot show flag to false", null);
            AppCompatActivity activity4 = xcVar.getActivity();
            luckyMoneyNewPrepareUI = activity4 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity4 : null;
            if (luckyMoneyNewPrepareUI != null) {
                luckyMoneyNewPrepareUI.f137558a2 = false;
            }
        }
        xcVar.O3();
    }

    public final void C3() {
        AppCompatActivity activity = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        boolean zZ6 = luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.Z6() : false;
        AppCompatActivity activity2 = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = activity2 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity2 : null;
        boolean z16 = luckyMoneyNewPrepareUI2 != null ? luckyMoneyNewPrepareUI2.f137560c2 : false;
        if (!zZ6 || z16) {
            TextView textView = this.f139026n;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView2 = this.f139026n;
        if (textView2 != null) {
            textView2.setTextColor(Color.parseColor("#806B48"));
        }
        TextView textView3 = this.f139026n;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(0);
    }

    public final void D3(TextView textView, int i16) {
        AppCompatActivity activity = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        boolean z16 = luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.f137560c2 : false;
        AppCompatActivity activity2 = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = activity2 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity2 : null;
        boolean zZ6 = luckyMoneyNewPrepareUI2 != null ? luckyMoneyNewPrepareUI2.Z6() : false;
        if (!zZ6) {
            if (textView != null) {
                textView.setTextColor(getActivity().getResources().getColor(R.color.FG_1));
            }
            if (textView != null) {
                textView.setTextSize(1, 14.0f);
            }
            if (textView != null) {
                textView.setMaxLines(1);
            }
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            com.tencent.mm.ui.oj.q0(textView != null ? textView.getPaint() : null);
        } else if (z16) {
            if (textView != null) {
                textView.setTextColor(getResources().getColor(R.color.adg));
            }
            if (textView != null) {
                textView.setTextSize(0, is4.a.a(getContext(), 14.0f) * is4.a.m(getContext()));
            }
            if (textView != null) {
                textView.setMaxLines(1);
            }
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            if (textView != null) {
                textView.setLineSpacing(0.0f, 0.9f);
            }
            com.tencent.mm.ui.oj.p0(textView != null ? textView.getPaint() : null);
        } else {
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#806B48"));
            }
            if (textView != null) {
                textView.setTextSize(1, 14.0f);
            }
            if (textView != null) {
                textView.setMaxLines(1);
            }
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            com.tencent.mm.ui.oj.p0(textView != null ? textView.getPaint() : null);
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        cd cdVar = (cd) zVar.a((AppCompatActivity) context).a(cd.class);
        cdVar.getClass();
        if (textView != null) {
            textView.post(new zc(textView, cdVar, i16, zZ6));
        }
    }

    public final void E3(ja5 ja5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[updateSelectSkinEntryRedDotLocalData]", null);
        if (ja5Var == null) {
            return;
        }
        AppCompatActivity activity = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        if (luckyMoneyNewPrepareUI != null) {
            luckyMoneyNewPrepareUI.Z1 = ja5Var;
        }
        com.tencent.mm.plugin.luckymoney.model.z4.e(ja5Var);
    }

    public final LinearLayout F3() {
        return (LinearLayout) findViewById(R.id.iy5);
    }

    public final String G3() {
        Object obj;
        if (!L3()) {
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

    public final boolean I3() {
        TextView textView;
        LinearLayout linearLayout = this.f139019d;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            return true;
        }
        LinearLayout linearLayout2 = this.f139023h;
        if (linearLayout2 != null && linearLayout2.getVisibility() == 0) {
            return true;
        }
        AppCompatActivity activity = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        return luckyMoneyNewPrepareUI != null && (textView = luckyMoneyNewPrepareUI.H) != null && textView.getVisibility() == 0;
    }

    public final void J3(v43 v43Var) {
        d60 d60Var;
        ja5 ja5Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[saveSelectSkinEntryRedDotLocalDataAndRefresh]", null);
        AppCompatActivity activity = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        if (luckyMoneyNewPrepareUI != null) {
            if (v43Var != null && (d60Var = v43Var.f412227d) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[doSaveLocalRedDotInfo] data source, is_show : " + Boolean.valueOf(d60Var.f397141d) + "\uff0c type\uff1a" + Integer.valueOf(d60Var.f397145h) + " , version: " + d60Var.f397144g + " , expired_time: " + Integer.valueOf(d60Var.f397146i) + ' ', null);
                ja5 ja5VarN = com.tencent.mm.plugin.luckymoney.model.z4.n();
                if (ja5VarN != null && ja5VarN.f402204d == 2 && d60Var.f397145h == 2) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewPrepareUIRedDotUIC", "[doModifySelectSkinEntryLocalRedDotInfo] old and new data is update_value, add old version to hasClickRedDotVersionList", null);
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
            luckyMoneyNewPrepareUI.Z1 = ja5Var;
        }
        O3();
    }

    public final void K3(boolean z16) {
        RelativeLayout relativeLayout;
        if (z16) {
            LinearLayout linearLayoutF3 = F3();
            if (linearLayoutF3 != null) {
                ViewParent parent = linearLayoutF3.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(linearLayoutF3);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(11);
                layoutParams.addRule(15);
                layoutParams.rightMargin = is4.a.b(getContext(), 16);
                linearLayoutF3.setLayoutParams(layoutParams);
                linearLayoutF3.setOrientation(0);
                AppCompatActivity activity = getActivity();
                LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
                if (luckyMoneyNewPrepareUI == null || (relativeLayout = luckyMoneyNewPrepareUI.A) == null) {
                    return;
                }
                relativeLayout.addView(linearLayoutF3);
                return;
            }
            return;
        }
        LinearLayout linearLayoutF32 = F3();
        if (linearLayoutF32 != null) {
            ViewParent parent2 = linearLayoutF32.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(linearLayoutF32);
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = is4.a.b(getContext(), 4);
            layoutParams2.gravity = 16;
            linearLayoutF32.setLayoutParams(layoutParams2);
            linearLayoutF32.setOrientation(0);
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            LinearLayout linearLayout = (LinearLayout) ((cd) zVar.a((AppCompatActivity) context).a(cd.class)).findViewById(R.id.f42167j12);
            if (linearLayout != null) {
                linearLayout.addView(linearLayoutF32);
            }
        }
    }

    public final boolean L3() {
        AppCompatActivity activity = getActivity();
        if (activity instanceof LuckyMoneyNewPrepareUI) {
        }
        boolean zGa = ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ga();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[shouldShowPersonalRedDot] " + zGa, null);
        return zGa;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean M3() {
        /*
            r10 = this;
            androidx.appcompat.app.AppCompatActivity r0 = r10.getActivity()
            boolean r1 = r0 instanceof com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI
            r2 = 0
            if (r1 == 0) goto Lc
            com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI r0 = (com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            boolean r0 = r10.L3()
            r1 = 0
            java.lang.String r3 = "MicroMsg.NewPrepareUIRedDotUIC"
            if (r0 == 0) goto L1c
            java.lang.String r0 = "[shouldShowSelectSkinEntryPlazaNewRedDot] shouldShowPersonalRedDot, return false"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            return r1
        L1c:
            long r4 = com.tencent.mm.plugin.luckymoney.model.z4.h()
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r6
            androidx.appcompat.app.AppCompatActivity r0 = r10.getActivity()
            boolean r6 = r0 instanceof com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI
            if (r6 == 0) goto L2e
            com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI r0 = (com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI) r0
            goto L2f
        L2e:
            r0 = r2
        L2f:
            if (r0 == 0) goto L36
            wq4.ja5 r0 = r0.W6()
            goto L37
        L36:
            r0 = r2
        L37:
            if (r0 != 0) goto L3f
            java.lang.String r0 = "[shouldShowSelectSkinEntryPlazaNewRedDot] redDotData == null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            return r1
        L3f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "[shouldShowSelectSkinEntryPlazaNewRedDot] version\uff1a "
            r6.<init>(r7)
            java.lang.String r7 = r0.f402205e
            r6.append(r7)
            java.lang.String r7 = ", type\uff1a"
            r6.append(r7)
            int r7 = r0.f402204d
            r6.append(r7)
            java.lang.String r7 = " , is_show\uff1a"
            r6.append(r7)
            boolean r7 = r0.f402207g
            r6.append(r7)
            java.lang.String r7 = " , currentTime\uff1a"
            r6.append(r7)
            r6.append(r4)
            java.lang.String r7 = ",  invalidateTimes\uff1a"
            r6.append(r7)
            long r7 = r0.f402209i
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r2)
            int r6 = r0.f402204d
            r7 = 1
            if (r6 == r7) goto L91
            r8 = 2
            if (r6 == r8) goto L86
            java.lang.String r0 = "[shouldShowSelectSkinEntryPlazaNewRedDot] unknown type"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            goto Lc1
        L86:
            long r8 = r0.f402209i
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 >= 0) goto Lc1
            boolean r0 = r0.f402207g
            if (r0 == 0) goto Lc1
            goto Lc0
        L91:
            rg0.b0 r6 = rg0.j1.u()
            com.tencent.mm.storage.r2 r6 = r6.d()
            com.tencent.mm.storage.y2 r8 = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SELECT_SKIN_REDDOT_CLICKEDSKIN_INT_SYNC
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            java.lang.Object r6 = r6.m(r8, r9)
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.o.e(r6, r8)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            if (r6 != r7) goto Lb6
            java.lang.String r0 = "[shouldShowSelectSkinEntryPlazaNewRedDot] user has clicked select skin entry, ignore show reddot"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            return r1
        Lb6:
            long r8 = r0.f402209i
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 >= 0) goto Lc1
            boolean r0 = r0.f402207g
            if (r0 == 0) goto Lc1
        Lc0:
            r1 = r7
        Lc1:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "[shouldShowSelectSkinEntryPlazaNewRedDot] shouldShow\uff1a"
            r0.<init>(r4)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.xc.M3():boolean");
    }

    public final boolean N3() {
        AppCompatActivity activity = getActivity();
        if (activity instanceof LuckyMoneyNewPrepareUI) {
        }
        if (L3()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewPrepareUIRedDotUIC", "[shouldShowSelectSkinNormalRedDot] shouldShowPersonalRedDot, return false", null);
            return false;
        }
        if (M3()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewPrepareUIRedDotUIC", "[shouldShowSelectSkinNormalRedDot] shouldShowSelectSkinEntryPlazaNewRedDot, return false", null);
            return false;
        }
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        return ke0.a.g().f(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_STRING_SYNC, com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_HOME_STRING_SYNC);
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3() {
        /*
            Method dump skipped, instructions count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.xc.O3():void");
    }
}
