package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class t1 extends z2 {
    public static r1 N;
    public static final Runnable P = new q1();
    public final nx3.c B;
    public final String C;
    public boolean D;
    public final String E;
    public final String F;
    public final String G;
    public final String H;
    public final String I;

    /* renamed from: J */
    public final String f155770J;
    public final int K;
    public final s1 L;
    public final boolean M;

    public t1(Context context, nx3.c cVar, ViewGroup viewGroup) {
        String stringExtra;
        int iG;
        super(context, cVar, viewGroup);
        this.M = false;
        this.B = cVar;
        SnsMethodCalculate.markStartTimeMs("obtainTargetApkPkg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        String str = "";
        if (cVar != null) {
            Intent intent = cVar.S1;
            stringExtra = intent != null ? intent.getStringExtra("target_app_id") : "";
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = cVar.A1;
            }
        } else {
            stringExtra = "";
        }
        SnsMethodCalculate.markEndTimeMs("obtainTargetApkPkg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        this.C = stringExtra;
        this.D = h0(stringExtra);
        SnsMethodCalculate.markStartTimeMs("getMarketPriority", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        try {
            iG = com.tencent.mm.sdk.platformtools.c2.g(cVar.S1, "market_priority", 1);
            SnsMethodCalculate.markEndTimeMs("getMarketPriority", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", "getMarketPriority has something wrong", null);
            SnsMethodCalculate.markEndTimeMs("getMarketPriority", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
            iG = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageAppMarketBtnComp", "init, pkg=" + this.C + ", priority=" + iG + ", IsInstalled=" + this.D, null);
        if (iG == 3) {
            j0(4, 1, "");
        } else {
            j0(4, 0, "");
        }
        j0(1, 0, "");
        try {
            String strO = s().o();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            this.E = strO == null ? "" : strO;
            String strA = s().a();
            this.F = strA == null ? "" : strA;
            String strC = s().c();
            this.G = strC == null ? "" : strC;
            String strQ = s().q();
            this.H = strQ == null ? "" : strQ;
            this.K = s().l();
            String strM = s().m();
            this.I = strM == null ? "" : strM;
            String strE = s().e();
            if (strE != null) {
                str = strE;
            }
            this.f155770J = str;
            this.L = new s1();
            this.M = mx3.k.l();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", th6.toString(), null);
        }
    }

    public static /* synthetic */ String e0(t1 t1Var) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        String str = t1Var.C;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        return str;
    }

    public static /* synthetic */ nx3.c f0(t1 t1Var) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        nx3.c cVar = t1Var.B;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        return cVar;
    }

    public static synchronized void i0() {
        SnsMethodCalculate.markStartTimeMs("registerPkgReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        try {
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdLandingPageAppMarketBtnComp", "register broadcast receiver failed", null);
        }
        if (N == null) {
            N = new r1(null);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addDataScheme("package");
            com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(N, intentFilter);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageAppMarketBtnComp", "the broadcast receiver register", null);
            SnsMethodCalculate.markEndTimeMs("registerPkgReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        } else {
            SnsMethodCalculate.markEndTimeMs("registerPkgReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        }
    }

    public static void k0(nx3.n0 n0Var, int i16, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("report19790", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        try {
            String strK = n0Var.k();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            String str3 = "";
            if (strK == null) {
                strK = "";
            }
            String strA = pw3.b0.a(n0Var.o());
            String strA2 = n0Var.a();
            if (strA2 != null) {
                str3 = strA2;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19790, strK, strA, str3, Integer.valueOf(i16), str, str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageAppMarketBtnComp", "report19790 snsId=" + strK + ", uxInfo=" + strA + ", adExtInfo =" + str3 + ", actType =" + i16 + ", actValue = " + str + ", extInfo = " + str2, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", "report19790 exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("report19790", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        super.H();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageAppMarketBtnComp", "viewWillAppear is called", null);
            if (this.M) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdLandingPageAppMarketBtnComp", "viewWillAppear, but disable register installReceiver", null);
            } else {
                com.tencent.mm.sdk.platformtools.x3.l(P);
                i0();
                r1 r1Var = N;
                if (r1Var != null) {
                    r1Var.b(this);
                }
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", "processor registerPkgReceiver error", null);
        }
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        super.I();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageAppMarketBtnComp", "viewWillDestroy is called", null);
            Runnable runnable = P;
            com.tencent.mm.sdk.platformtools.x3.l(runnable);
            com.tencent.mm.sdk.platformtools.x3.i(runnable, 300000L);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1958L, 5L, p());
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", "remove mProcessorForUnregisterPkgReceiver error", null);
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void S() {
        String str;
        String str2;
        int i16;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        String str11 = this.C;
        boolean zH0 = h0(str11);
        this.D = zH0;
        nx3.c cVar = this.B;
        if (zH0) {
            SnsMethodCalculate.markStartTimeMs("startTargetAppActivity", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
            Context context = this.f155306d;
            try {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                str7 = str11 == null ? "" : str11;
                String str12 = cVar.N1;
                str8 = str12 == null ? "" : str12;
                String str13 = cVar.f315123z1;
                str9 = str13 == null ? "" : str13;
                String str14 = cVar.f315118u1;
                str10 = str14 == null ? "" : str14;
                str = "doBtnClick";
            } catch (Throwable th6) {
                th = th6;
                str = "doBtnClick";
            }
            try {
                str5 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp";
            } catch (Throwable th7) {
                th = th7;
                str5 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp";
                str6 = "startTargetAppActivity";
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", "startTargetAppActivity, exp=" + th.toString(), null);
                String str15 = str5;
                SnsMethodCalculate.markEndTimeMs(str6, str15);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 4);
                str3 = str15;
                SnsMethodCalculate.markEndTimeMs(str, str3);
            }
            try {
                str6 = "startTargetAppActivity";
            } catch (Throwable th8) {
                th = th8;
                str6 = "startTargetAppActivity";
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", "startTargetAppActivity, exp=" + th.toString(), null);
                String str152 = str5;
                SnsMethodCalculate.markEndTimeMs(str6, str152);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 4);
                str3 = str152;
                SnsMethodCalculate.markEndTimeMs(str, str3);
            }
            try {
                mt3.o0 o0Var = new mt3.o0(s().k(), this.E, this.F, 1, this.f155770J, this.K, this.G, this.I, this.H);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageAppMarketBtnComp", "startTargetAppActivity, pkg=" + str7 + ", appId=" + str10 + ", appName=" + str9 + ", pageUrl=" + str8, null);
                pw3.l0.f0(context, str10, str7, str9, str8, 2, o0Var);
            } catch (Throwable th9) {
                th = th9;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", "startTargetAppActivity, exp=" + th.toString(), null);
                String str1522 = str5;
                SnsMethodCalculate.markEndTimeMs(str6, str1522);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 4);
                str3 = str1522;
                SnsMethodCalculate.markEndTimeMs(str, str3);
            }
            String str15222 = str5;
            SnsMethodCalculate.markEndTimeMs(str6, str15222);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 4);
            str3 = str15222;
        } else {
            str = "doBtnClick";
            SnsMethodCalculate.markStartTimeMs("startMarketActivity", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
            Intent intent = cVar.S1;
            Context context2 = this.f155306d;
            try {
                if (!(context2 instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "market_app_name");
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                str4 = strL == null ? "" : strL;
                str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp";
            } catch (Throwable th10) {
                th = th10;
                str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp";
            }
            try {
                pw3.c cVar2 = new pw3.c(this.E, this.f155770J, this.K, this.F, this.G, this.I, this.H);
                nr3.z.g(cVar2, 3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageAppMarketBtnComp", "startMarketActivity, appName=" + str4 + ", marketIntent=" + intent, null);
                ka.d(context2, intent.getPackage(), "", intent, str4, new p1(this, cVar2), 2);
                str3 = str2;
                i16 = 1;
            } catch (Throwable th11) {
                th = th11;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", "onLaunchApp, exp=" + th.toString(), null);
                i16 = 1;
                j0(2, 1, "");
                str3 = str2;
                SnsMethodCalculate.markEndTimeMs("startMarketActivity", str3);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, i16);
                SnsMethodCalculate.markEndTimeMs(str, str3);
            }
            SnsMethodCalculate.markEndTimeMs("startMarketActivity", str3);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, i16);
        }
        SnsMethodCalculate.markEndTimeMs(str, str3);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        super.g();
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
    }

    public final void g0() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("configDownloadBtnStyles", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        SnsMethodCalculate.markStartTimeMs("presetDownloadBtnStyles", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        HashMap map = new HashMap();
        nx3.c cVar = this.B;
        map.put("fontNormalColor", m0(cVar.K1, "#FFFFFF"));
        map.put("fontDisableColor", m0(cVar.L1, "#4CFFFFFF"));
        map.put("fontPressedColor", m0(cVar.M1, "#99FFFFFF"));
        map.put("NormalColor", m0(cVar.E1, "#1AAD19"));
        map.put("PressedColor", m0(cVar.G1, "#179B16"));
        map.put("DisableColor", m0(cVar.F1, "#661AAD19"));
        map.put("borderNormalColor", m0(cVar.H1, "#179E16"));
        map.put("borderPressedColor", m0(cVar.J1, "#158E14"));
        map.put("borderDisableColor", m0(cVar.I1, "#00179E16"));
        SnsMethodCalculate.markEndTimeMs("presetDownloadBtnStyles", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        int color = Color.parseColor((String) map.get("fontNormalColor"));
        int color2 = Color.parseColor((String) map.get("fontDisableColor"));
        int color3 = Color.parseColor((String) map.get("fontPressedColor"));
        int color4 = Color.parseColor((String) map.get("NormalColor"));
        int color5 = Color.parseColor((String) map.get("PressedColor"));
        int color6 = Color.parseColor((String) map.get("DisableColor"));
        int i16 = (int) V().K;
        int color7 = Color.parseColor((String) map.get("borderNormalColor"));
        int color8 = Color.parseColor((String) map.get("borderPressedColor"));
        int color9 = Color.parseColor((String) map.get("borderDisableColor"));
        int dimensionPixelSize = this.f155306d.getResources().getDimensionPixelSize(R.dimen.y);
        if (V().Y > 0.0f) {
            dimensionPixelSize = (int) V().Y;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float f16 = dimensionPixelSize;
        gradientDrawable.setCornerRadius(f16);
        gradientDrawable.setColor(color6);
        gradientDrawable.setStroke(i16, color9);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(f16);
        gradientDrawable2.setColor(color5);
        gradientDrawable2.setStroke(i16, color8);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setCornerRadius(f16);
        gradientDrawable3.setColor(color4);
        gradientDrawable3.setStroke(i16, color7);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawable);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawable3);
        this.f156137v.setBackground(stateListDrawable);
        this.f156137v.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_enabled}}, new int[]{color2, color3, color}));
        float f17 = cVar.f315226J;
        if (f17 > 0.0f) {
            this.f156137v.setTextSize(0, f17);
        }
        SnsMethodCalculate.markEndTimeMs("configDownloadBtnStyles", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
    }

    public final boolean h0(String str) {
        SnsMethodCalculate.markStartTimeMs("isApkInstalled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        try {
            boolean zIsPkgInstalled = AdLandingPagesProxy.getInstance().isPkgInstalled(str);
            SnsMethodCalculate.markEndTimeMs("isApkInstalled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
            return zIsPkgInstalled;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdLandingPageAppMarketBtnComp", "isApkInstalled occur something wrong!", null);
            SnsMethodCalculate.markEndTimeMs("isApkInstalled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        nx3.c cVar = this.B;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        try {
            super.j();
            g0();
            if (this.D) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(cVar.T1)) {
                    SnsMethodCalculate.markStartTimeMs("setBtnText", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
                    Button button = this.f156137v;
                    if (button != null) {
                        button.setText(R.string.j72);
                        nr3.d4.e(this.f155306d, V(), this.f156137v);
                    }
                    SnsMethodCalculate.markEndTimeMs("setBtnText", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
                } else {
                    l0(cVar.T1);
                }
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdLandingPageAppMarketBtnComp", "fill item data occur something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
    }

    public final void j0(int i16, int i17, String str) {
        SnsMethodCalculate.markStartTimeMs("report19790", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        try {
            k0(s(), i16, String.valueOf(i17), str);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageAppMarketBtnComp", "report19790 exp:" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("report19790", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
    }

    public final void l0(String str) {
        SnsMethodCalculate.markStartTimeMs("setBtnText", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        Button button = this.f156137v;
        if (button != null) {
            button.setText(str);
            nr3.d4.e(this.f155306d, V(), this.f156137v);
        }
        SnsMethodCalculate.markEndTimeMs("setBtnText", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
    }

    public final String m0(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("validColorDefaultAs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("validColorDefaultAs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
            return str2;
        }
        if (!str.matches("#[0-9A-Fa-f]{6}([0-9A-Fa-f]{2})?")) {
            str = str2;
        }
        SnsMethodCalculate.markEndTimeMs("validColorDefaultAs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppMarketBtnComp");
        return str;
    }
}
