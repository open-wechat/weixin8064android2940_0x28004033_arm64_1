package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class ib implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f158816d;

    public ib(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f158816d = snsAdNativeLandingPagesUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        String localid;
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$16");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f158816d;
        snsAdNativeLandingPagesUI.e8();
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            String str = snsAdNativeLandingPagesUI.f156961e;
            switch (itemId) {
                case 1:
                    SnsMethodCalculate.markStartTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markStartTimeMs("doShareToChat", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    if (SnsAdNativeLandingPagesUI.Q7()) {
                        snsAdNativeLandingPagesUI.f7(new vb(snsAdNativeLandingPagesUI));
                    } else {
                        snsAdNativeLandingPagesUI.g7(snsAdNativeLandingPagesUI.D, null);
                    }
                    SnsMethodCalculate.markEndTimeMs("doShareToChat", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markEndTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1929, 1);
                    break;
                case 2:
                    SnsMethodCalculate.markStartTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markStartTimeMs("doShareToTimeline", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    if (SnsAdNativeLandingPagesUI.Q7()) {
                        snsAdNativeLandingPagesUI.f7(new xb(snsAdNativeLandingPagesUI));
                    } else {
                        snsAdNativeLandingPagesUI.h7(snsAdNativeLandingPagesUI.D, null);
                    }
                    SnsMethodCalculate.markEndTimeMs("doShareToTimeline", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markEndTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1929, 2);
                    break;
                case 3:
                    SnsMethodCalculate.markStartTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markStartTimeMs("doFav", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    snsAdNativeLandingPagesUI.f156979l1.f307549l++;
                    com.tencent.mm.sdk.platformtools.m2.j(str, "doFav snsAdNativeLadingPagesUI", null);
                    long j16 = snsAdNativeLandingPagesUI.getIntent().getExtras().getLong("msg_id", -2147483648L);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(snsAdNativeLandingPagesUI.Q)) {
                        localid = null;
                    } else {
                        SnsInfo snsInfo = AdLandingPagesProxy.getInstance().getSnsInfo(snsAdNativeLandingPagesUI.Q);
                        if (snsInfo == null) {
                            SnsMethodCalculate.markEndTimeMs("doFav", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                            SnsMethodCalculate.markEndTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1929, 3);
                            break;
                        } else {
                            localid = snsInfo.getLocalid();
                        }
                    }
                    String stringExtra = snsAdNativeLandingPagesUI.getIntent().getStringExtra("prePublishId");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    String str2 = stringExtra;
                    sc scVarS7 = snsAdNativeLandingPagesUI.s7();
                    String strM7 = snsAdNativeLandingPagesUI.m7();
                    String strL7 = snsAdNativeLandingPagesUI.l7(new y7(snsAdNativeLandingPagesUI.D, null, true, true));
                    if (scVarS7 != null) {
                        AdLandingPagesProxy.getInstance().doFavAdlanding(j16, localid, snsAdNativeLandingPagesUI.f156952J, snsAdNativeLandingPagesUI.P, str2, scVarS7.f160545a, scVarS7.f160546b, strL7, 34, snsAdNativeLandingPagesUI.t7(scVarS7.f160547c), strM7);
                    } else {
                        AdLandingPagesProxy.getInstance().doFavAdlanding(j16, localid, snsAdNativeLandingPagesUI.f156952J, snsAdNativeLandingPagesUI.P, str2, snsAdNativeLandingPagesUI.M, snsAdNativeLandingPagesUI.N, strL7, 34, snsAdNativeLandingPagesUI.t7(snsAdNativeLandingPagesUI.L), strM7);
                    }
                    vz1.n3 n3Var = (vz1.n3) bv4.n0.c(vz1.n3.class);
                    com.tencent.mm.ui.widget.snackbar.g gVar = snsAdNativeLandingPagesUI.f156958c3;
                    ((com.tencent.mm.pluginsdk.model.q1) n3Var).getClass();
                    com.tencent.mm.plugin.fav.ui.o1.g(0, 34, snsAdNativeLandingPagesUI, gVar);
                    SnsMethodCalculate.markEndTimeMs("doFav", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markEndTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1929, 3);
                case 4:
                    SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    String str3 = snsAdNativeLandingPagesUI.H;
                    SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    String str4 = snsAdNativeLandingPagesUI.I;
                    SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    snsAdNativeLandingPagesUI.V7(snsAdNativeLandingPagesUI, str3, str4, 1, 14);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1929, 4);
                    break;
                case 5:
                    SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markStartTimeMs("doOpenUrlInBrowser", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    FloatWebViewHelper floatWebViewHelper = snsAdNativeLandingPagesUI.f156976j2;
                    if (floatWebViewHelper != null) {
                        SnsMethodCalculate.markStartTimeMs("getFloatWebViewCompInfo", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
                        SnsMethodCalculate.markEndTimeMs("getFloatWebViewCompInfo", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
                        nx3.f fVar = floatWebViewHelper.f158689d;
                        if (fVar != null && !TextUtils.isEmpty(fVar.F)) {
                            String strB = fVar.F;
                            String strN = snsAdNativeLandingPagesUI.r7().n();
                            if (TextUtils.isEmpty(strN)) {
                                strN = snsAdNativeLandingPagesUI.r7().o();
                            }
                            if (!TextUtils.isEmpty(strN)) {
                                strB = pw3.x0.b(strB, strN);
                            }
                            ((xb0.r3) ((yb0.b3) bv4.n0.c(yb0.b3.class))).getClass();
                            ((vi4.v0) ((vj.l9) bv4.n0.c(vj.l9.class))).getClass();
                            new com.tencent.mm.plugin.webview.modeltools.h().c(snsAdNativeLandingPagesUI, strB);
                            com.tencent.mm.sdk.platformtools.m2.j(str, "doOpenInBrowser, url=" + strB, null);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("doOpenUrlInBrowser", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1929, 5);
                    break;
                case 6:
                    SnsMethodCalculate.markStartTimeMs("access$4900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markStartTimeMs("doOpenLBSAuthManagerPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    Intent intent = new Intent();
                    nx3.n0 n0VarR7 = snsAdNativeLandingPagesUI.r7();
                    String strL = pw3.l0.l(n0VarR7.k());
                    String strO = n0VarR7.o();
                    intent.putExtra("sns_landig_pages_from_source", n0VarR7.l());
                    intent.putExtra("sns_landing_pages_rawSnsId", strL);
                    intent.putExtra("sns_landing_pages_ux_info", strO);
                    oq4.l.j(snsAdNativeLandingPagesUI, "sns", ".ui.SnsAdLBSAuthManagerUI", intent, null);
                    SnsMethodCalculate.markEndTimeMs("doOpenLBSAuthManagerPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markEndTimeMs("access$4900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1929, 6);
                    break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$16");
    }
}
