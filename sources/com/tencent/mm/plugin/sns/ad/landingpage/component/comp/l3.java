package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class l3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f153157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f153158e;

    public l3(m3 m3Var, Object obj) {
        this.f153158e = m3Var;
        this.f153157d = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        qu3.d dVar;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp$FinderLogicCallback$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp$FinderLogicCallback");
        m3 m3Var = this.f153158e;
        WeakReference weakReference = m3Var.f153171a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp$FinderLogicCallback");
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp$FinderLogicCallback$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp$FinderLogicCallback");
        WeakReference weakReference2 = m3Var.f153171a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp$FinderLogicCallback");
        n3 n3Var = (n3) weakReference2.get();
        if (n3Var == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp$FinderLogicCallback$1");
            return;
        }
        Object obj = this.f153157d;
        if (obj instanceof String) {
            String str = (String) obj;
            try {
                String strK = n3Var.s().k();
                String strO = n3Var.s().o();
                String strA = n3Var.s().a();
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("followType");
                if (iOptInt == 1) {
                    int iOptInt2 = jSONObject.optInt("followFlg");
                    int iOptInt3 = jSONObject.optInt("followNum");
                    int iOptInt4 = jSONObject.optInt("feedNum");
                    SnsMethodCalculate.markStartTimeMs("updateFinderFollowFlag", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingQuickAddFinderBtnComp", "request ad finder contract status, followFlg is " + iOptInt2, null);
                    n3Var.G = iOptInt3;
                    n3Var.H = iOptInt4;
                    n3Var.e0(iOptInt2);
                    SnsMethodCalculate.markEndTimeMs("updateFinderFollowFlag", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
                } else if (iOptInt == 2) {
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
                    qu3.d dVar2 = n3Var.E;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
                    if (dVar2 == null) {
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp$FinderLogicCallback$1");
                        return;
                    }
                    boolean zOptBoolean = jSONObject.optBoolean("followRet");
                    String strB = dVar2.b();
                    if (zOptBoolean) {
                        dVar = dVar2;
                        qu3.s.b(strK, strO, strA, strB, 0, 2);
                        com.tencent.mm.sdk.platformtools.m2.j("AdLandingQuickAddFinderBtnComp", "add finder contract success, followFlg is 1", null);
                        n3Var.e0(1);
                        AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
                        Context context = n3Var.f155306d;
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
                        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
                        uq3.x xVar = n3Var.C;
                        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
                        adLandingPagesProxy.doJumpToFinderProfileUI(context, xVar.f375046a, strO, strK, 5);
                    } else {
                        dVar = dVar2;
                        qu3.s.b(strK, strO, strA, strB, 1, 2);
                    }
                    SnsMethodCalculate.markStartTimeMs("hideBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
                    qu3.d dVar3 = dVar;
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = dVar3.f340266b;
                    if (i1Var != null && i1Var.i()) {
                        dVar3.f340266b.t();
                    }
                    SnsMethodCalculate.markEndTimeMs("hideBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
                    dVar3.c();
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingQuickAddFinderBtnComp", "FinderLogicCallback callback, exp is " + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp$FinderLogicCallback$1");
    }
}
