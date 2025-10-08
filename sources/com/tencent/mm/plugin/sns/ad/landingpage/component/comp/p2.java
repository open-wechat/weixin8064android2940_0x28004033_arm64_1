package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;

/* loaded from: classes4.dex */
public final class p2 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 {
    public static final kotlinx.coroutines.q0 G;
    public final Context B;
    public final js3.y C;
    public kotlinx.coroutines.x0 D;
    public boolean E;
    public boolean F;

    static {
        new h2(null);
        G = new l2(kotlinx.coroutines.p0.f293213d);
    }

    public p2(Context context, js3.y yVar, ViewGroup viewGroup) {
        super(context, yVar, viewGroup);
        this.B = context;
        this.C = yVar;
        this.D = kotlinx.coroutines.y0.b();
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        js3.w wVarB;
        js3.x xVarB;
        String strA;
        js3.w wVarB2;
        js3.v vVarA;
        String strA2;
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        super.H();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHfScreenCombineFollowComp", "viewWillAppear() called", null);
        if (this.D == null) {
            this.D = kotlinx.coroutines.y0.b();
        }
        if (!e0()) {
            js3.y yVar = this.C;
            if (yVar == null || (wVarB = yVar.b()) == null || (xVarB = wVarB.b()) == null || (strA = xVarB.a()) == null) {
                SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
                return;
            }
            if (yVar == null || (wVarB2 = yVar.b()) == null || (vVarA = wVarB2.a()) == null || (strA2 = vVarA.a()) == null) {
                SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
                return;
            }
            kotlinx.coroutines.x0 x0Var = this.D;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, G, null, new o2(this, strA, strA2, null), 2, null);
            }
            SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("setBtnUIDisable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        if (this.f156137v == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "setBtnUIDisable, btn is null", null);
            SnsMethodCalculate.markEndTimeMs("setBtnUIDisable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        } else if (this.A) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Sns.AdLandingPageBtnComponent", "setBtnUIDisable, has already set!", null);
            SnsMethodCalculate.markEndTimeMs("setBtnUIDisable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        } else {
            this.A = true;
            try {
                int iA1 = (int) (x8.A1("0.6") * 255.0d);
                if (!x8.K0(V().f315232x0)) {
                    V().I = V().f315232x0;
                } else if (!x8.K0(V().I)) {
                    V().I = String.format("#%02x%s", Integer.valueOf(iA1), V().I.substring(1));
                }
                if (!x8.K0(V().f315227l1)) {
                    V().N = V().f315227l1;
                } else if (!x8.K0(V().N)) {
                    V().N = String.format("#%02x%s", Integer.valueOf(iA1), V().N.substring(1));
                }
                if (!x8.K0(V().f315233y0)) {
                    V().M = V().f315233y0;
                } else if (!x8.K0(V().M)) {
                    V().M = String.format("#%02x%s", Integer.valueOf(iA1), V().M.substring(1));
                }
                Z();
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "setBtnUIDisable, exp is " + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("setBtnUIDisable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        }
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        super.I();
        kotlinx.coroutines.x0 x0Var = this.D;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        this.D = null;
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void W() {
        js3.w wVarB;
        String str;
        View viewFindViewById;
        String str2;
        String str3;
        k2 k2Var;
        boolean z16;
        com.tencent.mm.ui.widget.dialog.o3 o3Var;
        i2 i2Var;
        String str4;
        boolean z17;
        boolean z18;
        boolean z19;
        String str5;
        String str6;
        SnsMethodCalculate.markStartTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        js3.y yVar = this.C;
        if (yVar == null || (wVarB = yVar.b()) == null) {
            N();
            SnsMethodCalculate.markEndTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
            return;
        }
        if (this.D == null) {
            this.D = kotlinx.coroutines.y0.b();
        }
        vx3.h hVar = this.f155650t;
        SnsMethodCalculate.markStartTimeMs("getHeadTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
        SnsMethodCalculate.markEndTimeMs("getHeadTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
        String str7 = wVarB.f284002a;
        hVar.b("headTitle", str7 == null ? "" : str7);
        vx3.h hVar2 = this.f155650t;
        String strA = wVarB.a().a();
        if (strA == null) {
            strA = "";
        }
        hVar2.b("brandUsername", strA);
        vx3.h hVar3 = this.f155650t;
        String strA2 = wVarB.b().a();
        if (strA2 == null) {
            strA2 = "";
        }
        hVar3.b("finderUsername", strA2);
        if (e0()) {
            com.tencent.mm.sdk.platformtools.m2.s("AdLandingHfScreenCombineFollowComp", "canNotJumpAddBrand!", null);
            N();
            str6 = "onBtnClick";
            str5 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp";
        } else {
            boolean z26 = this.E;
            Context context = this.B;
            if (z26 && this.F) {
                SnsMethodCalculate.markStartTimeMs("getAllFollowedJumpType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
                SnsMethodCalculate.markEndTimeMs("getAllFollowedJumpType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
                SnsMethodCalculate.markStartTimeMs("getJUMP_TYPE_TO_BRAND", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo$Companion");
                SnsMethodCalculate.markStartTimeMs("access$getJUMP_TYPE_TO_BRAND$cp", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
                SnsMethodCalculate.markEndTimeMs("access$getJUMP_TYPE_TO_BRAND$cp", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
                SnsMethodCalculate.markEndTimeMs("getJUMP_TYPE_TO_BRAND", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo$Companion");
                if (wVarB.f284004c == 0) {
                    int iL = s().l();
                    String strA3 = wVarB.a().a();
                    SnsMethodCalculate.markStartTimeMs("jumpBrandUI$default", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
                    f0(context, iL, strA3, 0);
                    SnsMethodCalculate.markEndTimeMs("jumpBrandUI$default", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
                } else {
                    String strA4 = wVarB.b().a();
                    nx3.n0 n0VarS = s();
                    String strO = n0VarS != null ? n0VarS.o() : null;
                    if (strO == null) {
                        strO = "";
                    }
                    nx3.n0 n0VarS2 = s();
                    String strK = n0VarS2 != null ? n0VarS2.k() : null;
                    h0(context, strA4, strO, strK != null ? strK : "");
                }
            } else {
                kotlinx.coroutines.q0 q0Var = nr3.y.f313923a;
                kotlinx.coroutines.x0 x0Var = this.D;
                boolean z27 = this.F;
                i2 i2Var2 = new i2(z26, z27);
                k2 k2Var2 = new k2(this, wVarB);
                SnsMethodCalculate.markStartTimeMs("showHfScreen", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper");
                if (context == null) {
                    SnsMethodCalculate.markEndTimeMs("showHfScreen", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper");
                } else {
                    com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(context, 1, 0);
                    o3Var2.m(context.getString(R.string.f46319sg), context.getString(R.string.f46478x1));
                    View viewInflate = ad.b(context).inflate(R.layout.f45486cp0, (ViewGroup) null);
                    View viewFindViewById2 = viewInflate != null ? viewInflate.findViewById(R.id.n3z) : null;
                    if (viewInflate != null) {
                        viewFindViewById = viewInflate.findViewById(R.id.f43208n40);
                        str = "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper";
                    } else {
                        str = "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper";
                        viewFindViewById = null;
                    }
                    CheckBox checkBox = viewFindViewById2 != null ? (CheckBox) viewFindViewById2.findViewById(R.id.n5e) : null;
                    CheckBox checkBox2 = viewFindViewById != null ? (CheckBox) viewFindViewById.findViewById(R.id.n5e) : null;
                    if (x0Var != null) {
                        str2 = "onBtnClick";
                        k2Var = k2Var2;
                        z16 = z27;
                        i2Var = i2Var2;
                        str4 = "showHfScreen";
                        str3 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp";
                        o3Var = o3Var2;
                        kotlinx.coroutines.l.d(x0Var, nr3.y.f313923a, null, new nr3.m(viewInflate, wVarB, context, null), 2, null);
                    } else {
                        str2 = "onBtnClick";
                        str3 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp";
                        k2Var = k2Var2;
                        z16 = z27;
                        o3Var = o3Var2;
                        i2Var = i2Var2;
                        str4 = "showHfScreen";
                    }
                    TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.n3y) : null;
                    if (textView != null) {
                        SnsMethodCalculate.markStartTimeMs("getHeadTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
                        SnsMethodCalculate.markEndTimeMs("getHeadTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
                        textView.setText(str7);
                    }
                    TextView textView2 = viewFindViewById2 != null ? (TextView) viewFindViewById2.findViewById(R.id.n5h) : null;
                    if (textView2 != null) {
                        textView2.setText(context.getString(R.string.j7f));
                    }
                    TextView textView3 = viewFindViewById2 != null ? (TextView) viewFindViewById2.findViewById(R.id.n5f) : null;
                    if (textView3 != null) {
                        js3.v vVarA = wVarB.a();
                        vVarA.getClass();
                        SnsMethodCalculate.markStartTimeMs("getBrandDesc", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$BrandFollowInfo");
                        SnsMethodCalculate.markEndTimeMs("getBrandDesc", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$BrandFollowInfo");
                        String str8 = vVarA.f284000b;
                        if (str8 == null) {
                            str8 = "";
                        }
                        textView3.setText(str8);
                    }
                    TextView textView4 = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.n5h) : null;
                    if (textView4 != null) {
                        textView4.setText(context.getString(R.string.j7h));
                    }
                    TextView textView5 = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.n5f) : null;
                    if (textView5 != null) {
                        js3.x xVarB = wVarB.b();
                        xVarB.getClass();
                        SnsMethodCalculate.markStartTimeMs("getFinderDesc", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$FinderFollowInfo");
                        SnsMethodCalculate.markEndTimeMs("getFinderDesc", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$FinderFollowInfo");
                        String str9 = xVarB.f284009b;
                        if (str9 == null) {
                            str9 = "";
                        }
                        textView5.setText(str9);
                    }
                    CheckBox checkBox3 = checkBox;
                    if (checkBox3 == null) {
                        z17 = true;
                    } else {
                        z17 = true;
                        checkBox3.setChecked(true);
                    }
                    if (checkBox2 != null) {
                        checkBox2.setChecked(z17);
                    }
                    SnsMethodCalculate.markStartTimeMs("getBrandStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$FollowStatus");
                    SnsMethodCalculate.markEndTimeMs("getBrandStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$FollowStatus");
                    if (z16) {
                        TextView textView6 = viewFindViewById2 != null ? (TextView) viewFindViewById2.findViewById(R.id.n5g) : null;
                        if (textView6 == null) {
                            z19 = false;
                        } else {
                            z19 = false;
                            textView6.setVisibility(0);
                        }
                        if (checkBox3 != null) {
                            checkBox3.setEnabled(z19);
                        }
                    } else if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(new nr3.n(checkBox3));
                    }
                    SnsMethodCalculate.markStartTimeMs("getFinderStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$FollowStatus");
                    SnsMethodCalculate.markEndTimeMs("getFinderStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$FollowStatus");
                    if (z26) {
                        TextView textView7 = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.n5g) : null;
                        if (textView7 == null) {
                            z18 = false;
                        } else {
                            z18 = false;
                            textView7.setVisibility(0);
                        }
                        if (checkBox2 != null) {
                            checkBox2.setEnabled(z18);
                        }
                    } else if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(new nr3.o(checkBox2));
                    }
                    if (checkBox3 != null) {
                        checkBox3.setOnCheckedChangeListener(new nr3.p(checkBox3, i2Var, checkBox2, o3Var));
                    }
                    if (checkBox2 != null) {
                        checkBox2.setOnCheckedChangeListener(new nr3.q(checkBox3, i2Var, checkBox2, o3Var));
                    }
                    o3Var.o(0);
                    nr3.r rVar = new nr3.r(o3Var);
                    nr3.w wVar = new nr3.w(context, o3Var, x0Var, k2Var, checkBox3, i2Var, wVarB, checkBox2);
                    o3Var.D = rVar;
                    o3Var.E = wVar;
                    o3Var.j(viewInflate);
                    o3Var.A();
                    SnsMethodCalculate.markEndTimeMs(str4, str);
                    N();
                    str5 = str3;
                    str6 = str2;
                }
            }
            str2 = "onBtnClick";
            str3 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp";
            N();
            str5 = str3;
            str6 = str2;
        }
        SnsMethodCalculate.markEndTimeMs(str6, str5);
    }

    public final boolean e0() {
        SnsMethodCalculate.markStartTimeMs("canNotJumpAddBrand", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        int iL = s().l();
        int iG = s().g();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHfScreenCombineFollowComp", "canNotJumpAddBrand, source=" + iL + ", originSource=" + iG, null);
        boolean z16 = SnsAdNativeLandingPagesUI.I7(iL) || SnsAdNativeLandingPagesUI.I7(iG) || iL == 27 || iG == 27 || iL == 7 || iG == 7;
        SnsMethodCalculate.markEndTimeMs("canNotJumpAddBrand", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f0(android.content.Context r21, int r22, java.lang.String r23, int r24) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.p2.f0(android.content.Context, int, java.lang.String, int):void");
    }

    public final void g0(String str, int i16, Context context) {
        SnsMethodCalculate.markStartTimeMs("jumpBrandUIInternal", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        SnsAdClick snsAdClick = new SnsAdClick();
        snsAdClick.f67323g = 101;
        intent.putExtra("KSnsAdTag", snsAdClick);
        intent.putExtra("Contact_Scene", 181);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", i16 == 0 ? 6 : 1);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("jumpBrandUIInternal", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
    }

    public final void h0(Context context, String finderUserName, String uxInfo, String snsId) {
        SnsMethodCalculate.markStartTimeMs("jumpFinderUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        AdLandingPagesProxy.getInstance().doJumpToFinderProfileUI(context, finderUserName, uxInfo, snsId, 5);
        SnsMethodCalculate.markEndTimeMs("jumpFinderUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
    }
}
