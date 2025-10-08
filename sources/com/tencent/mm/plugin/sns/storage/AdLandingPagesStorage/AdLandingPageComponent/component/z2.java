package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import wq4.ye3;
import wq4.ze3;

/* loaded from: classes4.dex */
public class z2 extends o2 {
    public boolean A;

    /* renamed from: u */
    public RoundedCornerFrameLayout f156136u;

    /* renamed from: v */
    public Button f156137v;

    /* renamed from: w */
    public View f156138w;

    /* renamed from: x */
    public boolean f156139x;

    /* renamed from: y */
    public boolean f156140y;

    /* renamed from: z */
    public boolean f156141z;

    public z2(Context context, nx3.u uVar, ViewGroup viewGroup) {
        super(context, uVar, viewGroup);
        this.f156141z = false;
        this.A = false;
    }

    public void S() {
        int i16;
        long j16;
        String str;
        String stringExtra;
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        nx3.u uVarV = V();
        Context context = this.f155306d;
        boolean z16 = context instanceof Activity;
        if (z16) {
            Activity activity = (Activity) context;
            long jN = com.tencent.mm.plugin.sns.storage.r2.n(activity.getIntent().getStringExtra("sns_landing_pages_share_sns_id"));
            int intExtra = activity.getIntent().getIntExtra("sns_landig_pages_from_source", 0);
            activity.getIntent().getIntExtra("sns_landing_pages_adType", 0);
            j16 = jN;
            i16 = intExtra;
        } else {
            i16 = 0;
            j16 = 0;
        }
        int i17 = uVarV.f315133p;
        if (i17 == 4) {
            nx3.h hVar = (nx3.h) uVarV;
            Intent intent = new Intent();
            intent.putExtra("key_card_id", hVar.f315150s1);
            nx3.n0 n0VarS = s();
            String str2 = hVar.f315150s1;
            n0VarS.getClass();
            SnsMethodCalculate.markStartTimeMs("getCanvasCardExt", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            String str3 = (String) ((HashMap) n0VarS.f315193v).get(str2);
            SnsMethodCalculate.markEndTimeMs("getCanvasCardExt", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                nx3.n0 n0VarS2 = s();
                String str4 = hVar.f315150s1;
                n0VarS2.getClass();
                SnsMethodCalculate.markStartTimeMs("getCanvasCardExt", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
                String str5 = (String) ((HashMap) n0VarS2.f315193v).get(str4);
                SnsMethodCalculate.markEndTimeMs("getCanvasCardExt", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
                hVar.f315151t1 = str5;
            }
            intent.putExtra("key_card_ext", hVar.f315151t1);
            intent.putExtra("key_from_scene", 21);
            intent.putExtra("key_stastic_scene", 15);
            oq4.l.j(context, "card", ".ui.CardDetailUI", intent, null);
            X();
            this.f155650t.b("cardTpId", hVar.f315150s1);
            this.f155650t.b("cardExt", hVar.f315151t1);
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return;
        }
        if (i17 == 8) {
            if (V() instanceof nx3.o) {
                if (z16 && s().d() == 2) {
                    Activity activity2 = (Activity) context;
                    String stringExtra2 = activity2.getIntent().getStringExtra("sns_landing_pages_sessionId");
                    stringExtra = activity2.getIntent().getStringExtra("sns_landing_pages_ad_buffer");
                    str = stringExtra2;
                } else {
                    str = "";
                    stringExtra = str;
                }
                String str6 = String.format("%s:%s:%s:%s:%d:%s:%s:%d", str, stringExtra, ((nx3.o) V()).f315124d, String.valueOf(System.currentTimeMillis() / 1000), Integer.valueOf(s().d()), s().o(), Long.valueOf(j16), Integer.valueOf(i16));
                nx3.o oVar = (nx3.o) V();
                String strC = pw3.l0.c(oVar.f315199t1, AdLandingPagesProxy.getInstance().isWeAppAppendClickTime(s().k(), i16));
                oVar.f315199t1 = strC;
                if (oVar.f315230q1) {
                    pw3.x0.p0(this.f155306d, oVar.f315198s1, strC, "", s().c(), s().m(), str6, s().o(), 1200);
                } else {
                    pw3.x0.q0(this.f155306d, oVar.f315198s1, strC, "", s().c(), s().m(), str6, s().o(), 1084);
                }
                this.f155650t.b("weappUserName", oVar.f315198s1);
                this.f155650t.b("weappPath", oVar.f315199t1);
                if (oVar.f315230q1) {
                    this.f155650t.a("isJumpInHalfScreenStyle", 1L);
                }
            }
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return;
        }
        if (i17 == 9) {
            nx3.k kVar = (nx3.k) uVarV;
            Intent intent2 = new Intent();
            intent2.putExtra("map_view_type", 1);
            intent2.putExtra("kwebmap_slat", kVar.f315163s1.f315157a);
            nx3.j jVar = kVar.f315163s1;
            intent2.putExtra("kwebmap_lng", jVar.f315158b);
            intent2.putExtra("kwebmap_scale", jVar.f315159c);
            String str7 = jVar.f315161e;
            intent2.putExtra("kPoiName", str7);
            intent2.putExtra("Kwebmap_locaion", jVar.f315160d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageBtnComponent", "locatint to slat " + jVar.f315157a + ", slong " + jVar.f315158b + ", " + str7, null);
            oq4.l.n(context, oa.b.LOCATION, ".ui.RedirectUI", intent2, 2002);
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return;
        }
        if (i17 == 10) {
            com.tencent.mm.pluginsdk.ui.span.o oVar2 = com.tencent.mm.pluginsdk.ui.span.n.f180799a;
            if (oVar2 == null) {
                SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
                return;
            }
            nx3.n nVar = (nx3.n) uVarV;
            int size = nVar.f315171s1.size();
            List list = nVar.f315171s1;
            if (size > 1) {
                ((ww.z0) oVar2).aa(context, list, new t2(this));
                this.f155650t.b("phonenumber", (String) list.get(0));
            } else if (list.size() > 0) {
                AdLandingPagesProxy.getInstance().confirmDialPhoneNum((Activity) context, (String) list.get(0));
                this.f155650t.b("phonenumber", (String) list.get(0));
            }
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return;
        }
        if (i17 == 11) {
            SnsMethodCalculate.markStartTimeMs("isProductActionValid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompentBtnInfo");
            SnsMethodCalculate.markEndTimeMs("isProductActionValid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompentBtnInfo");
            if (context instanceof SnsAdNativeLandingPagesUI) {
                ((SnsAdNativeLandingPagesUI) context).p8(uVarV.X, uVarV.U, uVarV.V, uVarV.W, uVarV.S == 1, uVarV.T == 1, V().R == 1);
            }
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return;
        }
        if (i17 != 12) {
            if (i17 != 16) {
                String str8 = uVarV.G;
                this.f155650t.b("btnJumpUrl", str8);
                if (uVarV.f315230q1) {
                    this.f155650t.a("isJumpInHalfScreenStyle", 1L);
                }
                if (uVarV.f315230q1) {
                    bv3.a0.c(this.f155306d, str8, s(), i16, j16);
                } else {
                    bv3.a0.a(this.f155306d, str8, s(), i16, j16, V().f315124d);
                }
                X();
                SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
                return;
            }
            nx3.i0 i0Var = (nx3.i0) uVarV;
            if (i0Var.f315156s1 != null) {
                String strN = s().n();
                if (TextUtils.isEmpty(strN)) {
                    strN = s().o();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageBtnComponent", "jumpScanUI, use old uxInfo=" + strN, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageBtnComponent", "jumpScanUI, use new uxInfo=" + strN, null);
                }
                nr3.q5.a(context, i0Var.f315156s1, strN, 8);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "scanJumpInfo == null", null);
            }
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return;
        }
        nx3.r rVar = (nx3.r) uVarV;
        SnsMethodCalculate.markStartTimeMs("openServiceChat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageBtnComponent", "openServiceChat:" + rVar, null);
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "openServiceChat exp:" + e16.toString(), null);
        }
        if (!TextUtils.isEmpty(rVar.f315213u1)) {
            if (TextUtils.isEmpty(rVar.f315211s1)) {
                SnsMethodCalculate.markEndTimeMs("openServiceChat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            } else if (com.tencent.mm.sdk.platformtools.w4.s(context)) {
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = new ye3();
                lVar.f66575b = new ze3();
                lVar.f66576c = "/cgi-bin/mmbiz-bin/wxausrevent/getsubbusinessinfo";
                lVar.f66577d = 1303;
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                ye3 ye3Var = (ye3) oVarA.f66620a.f66594a;
                ye3Var.f415129d = rVar.f315211s1;
                ye3Var.f415130e = rVar.f315213u1;
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new w2(this, rVar));
            } else {
                tw4.u7.makeText(context, R.string.j8c, 0).show();
                SnsMethodCalculate.markEndTimeMs("openServiceChat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            }
            this.f155650t.b("weappid", rVar.f315212t1);
            this.f155650t.b("weappUserName", rVar.f315211s1);
            this.f155650t.b("businessId", rVar.f315213u1);
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        }
        T(rVar, "");
        SnsMethodCalculate.markEndTimeMs("openServiceChat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        this.f155650t.b("weappid", rVar.f315212t1);
        this.f155650t.b("weappUserName", rVar.f315211s1);
        this.f155650t.b("businessId", rVar.f315213u1);
        SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
    }

    public final void T(nx3.r rVar, String str) {
        SnsMethodCalculate.markStartTimeMs("doEnterChatting", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        try {
            AdLandingPageChattingTask adLandingPageChattingTask = new AdLandingPageChattingTask();
            String str2 = rVar.f315211s1;
            if (str2 == null) {
                str2 = "";
            }
            h21.f5 f5Var = new h21.f5();
            f5Var.f258179a = rVar.f315212t1;
            f5Var.f258182d = str2;
            f5Var.f258183e = "";
            f5Var.f258184f = "";
            f5Var.f258186h = 0;
            f5Var.f258185g = 0;
            f5Var.f258187i = "";
            f5Var.f258188j = 14;
            f5Var.f258189k = "";
            f5Var.f258190l = "";
            if (TextUtils.isEmpty(str)) {
                str = str2;
            }
            adLandingPageChattingTask.f155263g = str;
            adLandingPageChattingTask.f155264h = "";
            adLandingPageChattingTask.f155262f = rVar.f315214v1;
            adLandingPageChattingTask.f155265i = new y2(this, adLandingPageChattingTask, f5Var, rVar);
            adLandingPageChattingTask.d();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "doEnterChatting exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doEnterChatting", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
    }

    public Button U() {
        SnsMethodCalculate.markStartTimeMs("getBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        Button button = this.f156137v;
        SnsMethodCalculate.markEndTimeMs("getBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        return button;
    }

    public nx3.u V() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        nx3.u uVar = (nx3.u) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        return uVar;
    }

    public void W() {
        SnsMethodCalculate.markStartTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        try {
            S();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "doBtnClick exp=" + e16.toString(), null);
        }
        N();
        SnsMethodCalculate.markEndTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
    }

    public void X() {
        SnsMethodCalculate.markStartTimeMs("overridePendingTransition", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        SnsMethodCalculate.markStartTimeMs("isInFloatJumpComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        boolean z16 = this.f156140y;
        SnsMethodCalculate.markEndTimeMs("isInFloatJumpComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        if (z16) {
            Context context = this.f155306d;
            if (context instanceof Activity) {
                ((Activity) context).overridePendingTransition(R.anim.df, R.anim.p);
            }
        }
        SnsMethodCalculate.markEndTimeMs("overridePendingTransition", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
    }

    public void Y() {
        SnsMethodCalculate.markStartTimeMs("refreshBtnDisableUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        if (this.f156137v == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "refreshBtnDisableUI, btn is null", null);
            SnsMethodCalculate.markEndTimeMs("refreshBtnDisableUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return;
        }
        try {
            d0(V().f315232x0);
            Drawable background = this.f156137v.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : new GradientDrawable();
            gradientDrawable.setShape(0);
            boolean zB0 = b0(gradientDrawable, V().f315227l1);
            boolean zC0 = c0(gradientDrawable, V().Y);
            boolean zA0 = a0(gradientDrawable, V().f315233y0);
            if (zB0 || zC0 || zA0) {
                this.f156137v.setBackgroundDrawable(gradientDrawable);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "refreshBtnDisableUI, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("refreshBtnDisableUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
    }

    public void Z() {
        boolean z16;
        boolean z17;
        int color;
        int color2;
        SnsMethodCalculate.markStartTimeMs("refreshBtnUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        float f16 = V().f315130m;
        int i16 = this.f155315p;
        if (f16 > 0.0f && V().f315130m <= i16) {
            i16 = ((int) V().f315129i) + ((int) V().f315130m) + ((int) V().f315128h);
        }
        this.f156136u.setBackgroundColor(this.f155308f);
        if (com.tencent.mm.sdk.platformtools.x8.K0(V().P)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            if (com.tencent.mm.sdk.platformtools.x8.K0(V().N) || V().K <= 0.0f) {
                z16 = false;
            } else {
                try {
                    color2 = Color.parseColor(V().N);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
                    color2 = 0;
                }
                gradientDrawable.setStroke((int) V().K, color2);
                if (V().Y > 0.0f) {
                    gradientDrawable.setCornerRadius(V().Y);
                }
                z16 = true;
            }
            z17 = z16;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(V().M)) {
                try {
                    color = Color.parseColor(V().M);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "parseColor exp=" + e17.toString(), null);
                    color = 0;
                }
                gradientDrawable.setColor(color);
                z16 = true;
            }
            if (z16) {
                this.f156137v.setBackgroundDrawable(gradientDrawable);
            }
        } else {
            mx3.t0.b("adId", V().P, false, 0, 0, new p2(this));
            z17 = false;
        }
        this.f156137v.setText(V().F);
        if (V().L == 1) {
            this.f156137v.setTypeface(Typeface.defaultFromStyle(1));
        } else if (V().L == 2) {
            this.f156137v.setTypeface(Typeface.defaultFromStyle(2));
        }
        Button button = this.f156137v;
        SnsMethodCalculate.markStartTimeMs("setClickAction", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        button.setOnClickListener(new s2(this));
        SnsMethodCalculate.markEndTimeMs("setClickAction", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        if (V().f315226J > 0.0f) {
            this.f156137v.setTextSize(0, V().f315226J);
        }
        if (V().I != null && V().I.length() > 0) {
            try {
                this.f156137v.setTextColor(Color.parseColor(V().I));
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "invalid color! %s", V().I);
            }
        }
        try {
            this.f156137v.setTextAlignment(4);
        } catch (Exception unused2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "the device has no method btn.setTextAlignment", null);
        }
        if (V().f315137t > 0.0f) {
            this.f156137v.setLayoutParams(new FrameLayout.LayoutParams((i16 - ((int) V().f315128h)) - ((int) V().f315129i), (int) V().f315137t));
        } else {
            this.f156137v.setLayoutParams(new FrameLayout.LayoutParams((i16 - ((int) V().f315128h)) - ((int) V().f315129i), this.f156137v.getLayoutParams().height));
        }
        if (V().Q == 1) {
            this.f156138w.setLayoutParams(new FrameLayout.LayoutParams((i16 - ((int) V().f315128h)) - ((int) V().f315129i), this.f156138w.getLayoutParams().height));
            View view = this.f156138w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBtnComponent", "refreshBtnUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBtnComponent", "refreshBtnUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f156138w.setOnLongClickListener(new q2(this));
            this.f156138w.setOnClickListener(new r2(this));
        } else {
            View view2 = this.f156138w;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBtnComponent", "refreshBtnUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBtnComponent", "refreshBtnUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (!z17) {
            this.f156136u.setRadius(V().Y);
            float f17 = V().Y;
            if (f17 > 0.0f && com.tencent.mm.sdk.platformtools.x8.K0(V().P)) {
                Drawable background = this.f156137v.getBackground();
                GradientDrawable gradientDrawable2 = background instanceof GradientDrawable ? (GradientDrawable) background : new GradientDrawable();
                gradientDrawable2.setShape(0);
                if (c0(gradientDrawable2, f17)) {
                    this.f156137v.setBackgroundDrawable(gradientDrawable2);
                }
            }
        }
        nr3.d4.e(this.f155306d, V(), this.f156137v);
        SnsMethodCalculate.markEndTimeMs("refreshBtnUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
    }

    public final boolean a0(GradientDrawable gradientDrawable, String str) {
        SnsMethodCalculate.markStartTimeMs("setBtnBackgroundColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        int color = 0;
        if (gradientDrawable == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "setBtnBackgroundColor, drawable is null", null);
            SnsMethodCalculate.markEndTimeMs("setBtnBackgroundColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("setBtnBackgroundColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return false;
        }
        try {
            color = Color.parseColor(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "setBtnBackgroundColor, parseColor exp=" + e16.toString() + " , backgroundColor is " + str, null);
        }
        gradientDrawable.setColor(color);
        SnsMethodCalculate.markEndTimeMs("setBtnBackgroundColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        return true;
    }

    public final boolean b0(GradientDrawable gradientDrawable, String str) {
        SnsMethodCalculate.markStartTimeMs("setBtnBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        int color = 0;
        if (gradientDrawable == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "setBtnBorderColor, drawable is null", null);
            SnsMethodCalculate.markEndTimeMs("setBtnBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || V().K <= 0.0f) {
            SnsMethodCalculate.markEndTimeMs("setBtnBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return false;
        }
        try {
            color = Color.parseColor(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "setBtnBorderColor, parseColor exp=" + e16.toString() + " , borderColor is " + str, null);
        }
        gradientDrawable.setStroke((int) V().K, color);
        SnsMethodCalculate.markEndTimeMs("setBtnBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        return true;
    }

    public final boolean c0(GradientDrawable gradientDrawable, float f16) {
        SnsMethodCalculate.markStartTimeMs("setBtnCornerRadius", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        if (f16 > 0.0f) {
            RoundedCornerFrameLayout roundedCornerFrameLayout = this.f156136u;
            if (roundedCornerFrameLayout != null) {
                roundedCornerFrameLayout.setRadius(f16);
            }
            if (gradientDrawable != null) {
                gradientDrawable.setCornerRadius(f16);
                SnsMethodCalculate.markEndTimeMs("setBtnCornerRadius", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setBtnCornerRadius", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        return false;
    }

    public void d0(String str) {
        SnsMethodCalculate.markStartTimeMs("setBtnFontColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        if (this.f156137v == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "setBtnFontColor, btn is null", null);
            SnsMethodCalculate.markEndTimeMs("setBtnFontColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            try {
                this.f156137v.setTextColor(Color.parseColor(str));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "setBtnFontColor, parseColor exp=" + e16.toString() + " , fontColor is " + str, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setBtnFontColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        View view = this.f155313n;
        this.f156136u = (RoundedCornerFrameLayout) view.findViewById(R.id.n4o);
        this.f156137v = (Button) view.findViewById(R.id.n4n);
        this.f156138w = view.findViewById(R.id.n4p);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        P(0);
        Z();
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        if (this.f156141z) {
            SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            return R.layout.cpd;
        }
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        return R.layout.cpc;
    }
}
