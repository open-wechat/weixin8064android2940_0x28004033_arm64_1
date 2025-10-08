package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AdLandingHBCardComponent extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 implements androidx.lifecycle.x {
    public Bitmap A;
    public qr3.d B;
    public final qr3.b C;
    public m1 D;
    public final View.OnClickListener E;
    public boolean F;
    public final View.OnClickListener G;
    public final View.OnClickListener H;

    /* renamed from: s */
    public qr3.c f153003s;

    /* renamed from: t */
    public qr3.c f153004t;

    /* renamed from: u */
    public final js3.o f153005u;

    /* renamed from: v */
    public FrameLayout f153006v;

    /* renamed from: w */
    public int f153007w;

    /* renamed from: x */
    public String f153008x;

    /* renamed from: y */
    public String f153009y;

    /* renamed from: z */
    public js3.n f153010z;

    public AdLandingHBCardComponent(Context context, js3.o oVar, ViewGroup viewGroup) {
        super(context, oVar, viewGroup);
        this.f153007w = -1;
        this.f153008x = "";
        this.f153009y = "";
        this.E = new g1(this);
        this.F = false;
        this.G = new h1(this);
        this.H = new i1(this);
        this.f153005u = oVar;
        this.C = new qr3.b((SnsAdNativeLandingPagesUI) context, this, oVar);
    }

    public static /* synthetic */ qr3.c L(AdLandingHBCardComponent adLandingHBCardComponent) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        qr3.c cVar = adLandingHBCardComponent.f153004t;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        return cVar;
    }

    public static /* synthetic */ int N(AdLandingHBCardComponent adLandingHBCardComponent) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        int i16 = adLandingHBCardComponent.f153007w;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        return i16;
    }

    public static /* synthetic */ js3.o O(AdLandingHBCardComponent adLandingHBCardComponent) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        js3.o oVar = adLandingHBCardComponent.f153005u;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        return oVar;
    }

    public static /* synthetic */ qr3.b P(AdLandingHBCardComponent adLandingHBCardComponent) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        qr3.b bVar = adLandingHBCardComponent.C;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        return bVar;
    }

    public static void W(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("mergeIntValue", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        try {
            jSONObject.put(str, jSONObject.optInt(str) + jSONObject2.optInt(str));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHBCardComponent", "mergeIntValue exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("mergeIntValue", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean A(JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        qr3.b bVar = this.C;
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = null;
        if (B(jSONObject3)) {
            try {
                JSONArray jSONArrayA = bVar.a();
                if (jSONArrayA != null) {
                    bVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("getTotalExpCount", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
                    int i16 = bVar.f339374b;
                    SnsMethodCalculate.markEndTimeMs("getTotalExpCount", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
                    jSONObject3.put(gl.m.COL_EXPOSURECOUNT, i16);
                    jSONObject3.put("hbCard", jSONArrayA);
                }
                jSONArray.put(jSONObject3);
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "kv13387:" + jSONObject3.toString(), null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingHBCardComponent", "setComponentKVReportData, exp=" + e16.toString(), null);
            }
        }
        if (this.f153003s.f339388k != null) {
            jSONObject = new JSONObject();
            this.f153003s.f339388k.B(jSONObject);
        } else {
            jSONObject = null;
        }
        if (this.f153004t.f339388k != null) {
            jSONObject2 = new JSONObject();
            this.f153004t.f339388k.B(jSONObject2);
        } else {
            jSONObject2 = null;
        }
        Objects.toString(jSONObject);
        Objects.toString(jSONObject2);
        SnsMethodCalculate.markStartTimeMs("mergeVideoReportInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        if (jSONObject == null && jSONObject2 == null) {
            SnsMethodCalculate.markEndTimeMs("mergeVideoReportInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        } else {
            if (jSONObject != null && jSONObject2 == null) {
                SnsMethodCalculate.markEndTimeMs("mergeVideoReportInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            } else if (jSONObject2 == null || jSONObject != null) {
                W(gl.m.COL_EXPOSURECOUNT, jSONObject, jSONObject2);
                SnsMethodCalculate.markStartTimeMs("mergeLongValue", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                try {
                    jSONObject.put("stayTime", jSONObject.optLong("stayTime") + jSONObject2.optLong("stayTime"));
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingHBCardComponent", "mergeLongValue exp=" + e17.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("mergeLongValue", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                W("playTimeInterval", jSONObject, jSONObject2);
                W("playCount", jSONObject, jSONObject2);
                W("playCompletedCount", jSONObject, jSONObject2);
                W("doubleClickCount", jSONObject, jSONObject2);
                W("clickSightCount", jSONObject, jSONObject2);
                W("clickSightIconCount", jSONObject, jSONObject2);
                SnsMethodCalculate.markEndTimeMs("mergeVideoReportInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            } else {
                SnsMethodCalculate.markEndTimeMs("mergeVideoReportInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                jSONObject4 = jSONObject2;
            }
            jSONObject4 = jSONObject;
        }
        if (jSONObject4 != null) {
            try {
                nx3.g gVar = this.f153005u.G;
                if (gVar != null) {
                    String str = gVar.f315124d;
                    boolean z16 = x8.f182599a;
                    if (str == null) {
                        str = "";
                    }
                    jSONObject4.put("cid", str);
                }
            } catch (Exception unused) {
            }
            jSONArray.put(jSONObject4);
        }
        Objects.toString(jSONObject4);
        SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x003e  */
    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G() {
        /*
            r4 = this;
            java.lang.String r0 = "viewAppeared"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            super.G()
            int r2 = r4.f153007w
            r3 = 1
            if (r2 == r3) goto L46
            r3 = 2
            if (r2 == r3) goto L3e
            r3 = 3
            if (r2 == r3) goto L1a
            r3 = 4
            if (r2 == r3) goto L3e
            goto L4d
        L1a:
            qr3.c r2 = r4.f153003s
            if (r2 == 0) goto L2c
            android.view.View r2 = r2.f339380c
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L2c
            qr3.c r2 = r4.f153003s
            r2.c()
            goto L4d
        L2c:
            qr3.c r2 = r4.f153004t
            if (r2 == 0) goto L4d
            android.view.View r2 = r2.f339380c
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L4d
            qr3.c r2 = r4.f153004t
            r2.c()
            goto L4d
        L3e:
            qr3.c r2 = r4.f153004t
            if (r2 == 0) goto L4d
            r2.c()
            goto L4d
        L46:
            qr3.c r2 = r4.f153003s
            if (r2 == 0) goto L4d
            r2.c()
        L4d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent.G():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x003e  */
    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H() {
        /*
            r4 = this;
            java.lang.String r0 = "viewWillAppear"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            super.H()
            int r2 = r4.f153007w
            r3 = 1
            if (r2 == r3) goto L46
            r3 = 2
            if (r2 == r3) goto L3e
            r3 = 3
            if (r2 == r3) goto L1a
            r3 = 4
            if (r2 == r3) goto L3e
            goto L4d
        L1a:
            qr3.c r2 = r4.f153003s
            if (r2 == 0) goto L2c
            android.view.View r2 = r2.f339380c
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L2c
            qr3.c r2 = r4.f153003s
            r2.d()
            goto L4d
        L2c:
            qr3.c r2 = r4.f153004t
            if (r2 == 0) goto L4d
            android.view.View r2 = r2.f339380c
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L4d
            qr3.c r2 = r4.f153004t
            r2.d()
            goto L4d
        L3e:
            qr3.c r2 = r4.f153004t
            if (r2 == 0) goto L4d
            r2.d()
            goto L4d
        L46:
            qr3.c r2 = r4.f153003s
            if (r2 == 0) goto L4d
            r2.d()
        L4d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent.H():void");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        super.I();
        qr3.c cVar = this.f153003s;
        if (cVar != null) {
            SnsMethodCalculate.markStartTimeMs("cardWillDestroy", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
            cVar.f339380c.getVisibility();
            Objects.toString(cVar.f339388k);
            nx3.b bVar = cVar.f339388k;
            if (bVar != null) {
                bVar.I();
            }
            SnsMethodCalculate.markEndTimeMs("cardWillDestroy", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        }
        qr3.c cVar2 = this.f153004t;
        if (cVar2 != null) {
            SnsMethodCalculate.markStartTimeMs("cardWillDestroy", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
            cVar2.f339380c.getVisibility();
            Objects.toString(cVar2.f339388k);
            nx3.b bVar2 = cVar2.f339388k;
            if (bVar2 != null) {
                bVar2.I();
            }
            SnsMethodCalculate.markEndTimeMs("cardWillDestroy", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        super.K();
        qr3.c cVar = this.f153003s;
        if (cVar != null) {
            cVar.e();
        }
        qr3.c cVar2 = this.f153004t;
        if (cVar2 != null) {
            cVar2.e();
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    public void Q(String str) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("doGetHBCover", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        boolean zIsEmpty = TextUtils.isEmpty(str);
        js3.o oVar = this.f153005u;
        if (zIsEmpty) {
            String str3 = oVar.K;
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "doGetHBCover, dynamicUrl empty, use compInfo url", null);
            str2 = str3;
        } else {
            str2 = str;
        }
        nx3.n0 n0VarS = s();
        String strJ = n0VarS.j();
        long jE1 = x8.E1(strJ);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "doGetHBCover, subType=" + this.f153007w + ", jumpUrl=" + str2 + ", dynamicUrl=" + str + ", snsId=" + strJ, null);
        bv3.a0.a(this.f155306d, str2, n0VarS, n0VarS.l(), jE1, oVar.f315124d);
        SnsMethodCalculate.markEndTimeMs("doGetHBCover", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    public final FrameLayout.LayoutParams S() {
        SnsMethodCalculate.markStartTimeMs("getCardContentLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        nx3.d0 d0Var = this.f155307e;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) d0Var.f315130m, (int) d0Var.f315131n);
        layoutParams.gravity = 1;
        nx3.d0 d0Var2 = this.f155307e;
        layoutParams.topMargin = (int) d0Var2.f315126f;
        layoutParams.bottomMargin = (int) d0Var2.f315127g;
        layoutParams.leftMargin = (int) d0Var2.f315128h;
        layoutParams.rightMargin = (int) d0Var2.f315129i;
        SnsMethodCalculate.markEndTimeMs("getCardContentLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        return layoutParams;
    }

    public JSONObject T() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("getCurrentShowCardStatInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        try {
            JSONObject jSONObject = new JSONObject();
            int i16 = this.f153007w;
            if (i16 != 3) {
                jSONObject.put("subType", i16);
                jSONObject.put("isDoubleCard", 0);
            } else {
                jSONObject.put("isDoubleCard", 1);
                if (this.f153003s.f339380c.getVisibility() == 0) {
                    jSONObject.put("subType", 1);
                } else if (this.f153004t.f339380c.getVisibility() == 0) {
                    jSONObject.put("subType", 2);
                }
            }
            if (jSONObject.optInt("subType") != 1) {
                jSONObject.put("giveCardId", this.f153005u.F);
            }
            SnsMethodCalculate.markEndTimeMs("getCurrentShowCardStatInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            return jSONObject;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHBCardComponent", "getCurrentShowCardStatInfo, exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getCurrentShowCardStatInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            return null;
        }
    }

    public void U(qr3.c cVar, js3.n nVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("getHBStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        nx3.n0 n0VarS = s();
        int iL = n0VarS.l();
        String strO = n0VarS.o();
        boolean z16 = x8.f182599a;
        String str = strO == null ? "" : strO;
        String strE = n0VarS.e();
        if (strE == null) {
            strE = "";
        }
        js3.o oVar = this.f153005u;
        AdLandingPagesProxy.getInstance().getTwistAdCardStatus(str, iL, strE, oVar.A, oVar.F, i16, new p1(this, cVar, nVar, i16));
        SnsMethodCalculate.markEndTimeMs("getHBStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    public final boolean V(js3.n nVar) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("isHBExpired", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        if (this.B != null) {
            int syncServerTimeSecond = AdLandingPagesProxy.getInstance().getSyncServerTimeSecond();
            if (nVar == null || (i16 = nVar.f283976g) <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingHBCardComponent", "isHBExpired, use Default", null);
                i16 = 86400;
            }
            z = this.B.f339406f + ((long) i16) < ((long) syncServerTimeSecond);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "isHBExpired, shareTime=" + this.B.f339406f + ", expireTime=" + i16 + ", now=" + syncServerTimeSecond + ", sys.now=" + (System.currentTimeMillis() / 1000), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHBCardComponent", "isHBExpired, mShareInfo==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("isHBExpired", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        return z;
    }

    public void X() {
        qr3.c cVar;
        SnsMethodCalculate.markStartTimeMs("restoreVideoToOriginState", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHBCardComponent", "restoreVideoToOriginState, exp=" + e16.toString(), null);
        }
        if (o().getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "restoreVideoToOriginState, hbCardComp invisible, id=" + x(), null);
            SnsMethodCalculate.markEndTimeMs("restoreVideoToOriginState", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getCurrentShowCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        qr3.c cVar2 = this.f153003s;
        if (cVar2 == null || cVar2.f339380c.getVisibility() != 0) {
            qr3.c cVar3 = this.f153004t;
            if (cVar3 == null || cVar3.f339380c.getVisibility() != 0) {
                SnsMethodCalculate.markEndTimeMs("getCurrentShowCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                cVar = null;
            } else {
                cVar = this.f153004t;
                SnsMethodCalculate.markEndTimeMs("getCurrentShowCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            }
        } else {
            cVar = this.f153003s;
            SnsMethodCalculate.markEndTimeMs("getCurrentShowCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        }
        if (cVar != null && cVar.f339388k != null) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "restoreVideoToOriginState, vidoCompId=" + cVar.f339388k.x(), null);
            cVar.f339388k.N();
            cVar.f339388k.z();
        }
        SnsMethodCalculate.markEndTimeMs("restoreVideoToOriginState", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    public final void Y(qr3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("setCardLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        cVar.f339382e.setLayoutParams(S());
        cVar.f339381d.setLayoutParams(S());
        SnsMethodCalculate.markEndTimeMs("setCardLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0702  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Z(int r31) {
        /*
            Method dump skipped, instructions count: 1804
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent.Z(int):void");
    }

    public void a0(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("updateDynamicContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "updateDynamicContent, twistCardId=" + str2 + ", extInfo=" + str, null);
        try {
            if (TextUtils.isEmpty(str)) {
                this.f153008x = str2;
                Z(1);
            } else {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("subCardType");
                if (iOptInt == 4) {
                    this.B = qr3.d.a(str);
                } else {
                    this.B = null;
                }
                this.f153008x = str2;
                this.f153009y = jSONObject.optString("receiveUrl");
                this.f153005u.F = jSONObject.optString("giveCardId");
                Z(iOptInt);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHBCardComponent", "updateDyncContent, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("updateDynamicContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void f() {
        SnsMethodCalculate.markStartTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        SnsMethodCalculate.markEndTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        FrameLayout frameLayout = (FrameLayout) this.f155313n.findViewById(R.id.gxa);
        this.f153006v = frameLayout;
        Context context = this.f155306d;
        this.f153003s = qr3.c.g(context, frameLayout, 1);
        qr3.c cVarG = qr3.c.g(context, this.f153006v, 2);
        this.f153004t = cVarG;
        Y(cVarG);
        this.f153006v.addView(this.f153004t.f339380c, new FrameLayout.LayoutParams(-1, -1));
        View view = this.f153004t.f339380c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Y(this.f153003s);
        this.f153006v.addView(this.f153003s.f339380c, new FrameLayout.LayoutParams(-1, -1));
        View view2 = this.f153003s.f339380c;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        qr3.c cVar = this.f153003s;
        js3.o oVar = this.f153005u;
        cVar.l(oVar);
        this.f153004t.l(oVar);
        this.f153004t.f339382e.setBackgroundResource(R.drawable.bum);
        View view3 = this.f153004t.f339381d;
        SnsMethodCalculate.markStartTimeMs("setShadowPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        int iB = is4.a.b(context, 7);
        FrameLayout.LayoutParams layoutParamsS = S();
        layoutParamsS.bottomMargin += iB;
        layoutParamsS.rightMargin += iB;
        layoutParamsS.topMargin += iB;
        layoutParamsS.leftMargin += iB;
        int i16 = iB * 2;
        layoutParamsS.width -= i16;
        layoutParamsS.height -= i16;
        view3.setLayoutParams(layoutParamsS);
        SnsMethodCalculate.markEndTimeMs("setShadowPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        this.f153003s.f339382e.setClickable(true);
        if (context instanceof androidx.lifecycle.y) {
            ((androidx.lifecycle.y) context).getLifecycle().a(this);
        }
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        super.j();
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
    public void onUIDestroy() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "onUIDestroy", null);
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
    public void onUIPause() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "onUIPause", null);
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    public void onUIResume() {
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "onUIResume", null);
        if (this.F) {
            this.F = false;
            if (this.f153003s.f339380c.getVisibility() == 0) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                j1 j1Var = new j1(this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(j1Var, 500L, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        return R.layout.cpl;
    }
}
