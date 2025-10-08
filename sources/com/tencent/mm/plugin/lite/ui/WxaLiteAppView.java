package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.provider.MediaStore;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;
import com.tencent.mm.plugin.game.ui.u6;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.i7;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class WxaLiteAppView extends WxaLiteAppBaseView implements i7 {

    /* renamed from: l1 */
    public static ContentObserver f135722l1;
    public boolean W;

    /* renamed from: p0 */
    public i40.y f135723p0;

    /* renamed from: x0 */
    public i40.u f135724x0;

    /* renamed from: y0 */
    public i40.v f135725y0;

    public WxaLiteAppView(Context context) {
        super(context);
        this.W = true;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView
    public void a() {
        super.a();
        if (f135722l1 != null) {
            getContext().getContentResolver().unregisterContentObserver(f135722l1);
            f135722l1 = null;
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        i40.v vVar = this.f135725y0;
        if (vVar != null) {
            ct3.h0 h0Var = (ct3.h0) vVar;
            h0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onCloseWindow", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$setupLiteAppView$liteAppView$1");
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.HalfScreenVangogh", "onCloseWindow", null);
            HalfScreenVangoghPageUI.L6(h0Var.f205915a);
            SnsMethodCalculate.markEndTimeMs("onCloseWindow", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$setupLiteAppView$liteAppView$1");
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView
    public void f() {
        super.f();
    }

    public final void h() {
        v1 v1Var = (v1) com.tencent.mm.plugin.lite.w.f135849q.get(Long.valueOf(getAppUuid()));
        if (v1Var != null) {
            HashMap map = new HashMap();
            boolean z16 = !this.W;
            if (this.I) {
                z16 = false;
            }
            map.put("popGestureEnable", Boolean.valueOf(z16));
            ((rd5.t0) rd5.t0.f344539d).B(new u1(v1Var, "popGestureEnable", map));
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onBodySizeChange(String str, long j16, long j17, float f16, float f17) {
        i40.u uVar = this.f135724x0;
        if (uVar != null) {
            uVar.onBodySizeChange(str, j16, j17, f16, f17);
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        super.onCheckBaseLibSumFail(str, list);
        com.tencent.mm.plugin.lite.p.f135520a.f(this.f27563d);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) throws Throwable {
        super.onCheckSumFail(str, list);
        com.tencent.mm.plugin.lite.logic.z0.r().A(str, this.f27563d);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView
    public void onResume() {
        super.onResume();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16 && oq4.l.f()) {
            if (f135722l1 == null) {
                f135722l1 = new s03.v(getContext(), new WeakReference(this));
            }
            getContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, f135722l1);
        } else if (f135722l1 != null) {
            getContext().getContentResolver().unregisterContentObserver(f135722l1);
            f135722l1 = null;
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setForbidRightGestureEnable(boolean z16) {
        super.setForbidRightGestureEnable(z16);
        i40.y yVar = this.f135723p0;
        if (yVar != null) {
            String str = this.f27574r;
            u6 u6Var = (u6) yVar;
            u6Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppGameTabUI", "onRightGestureForbidChange appId = %s, forbid = %b", str, Boolean.valueOf(z16));
            LiteAppGameTabUI liteAppGameTabUI = u6Var.f133338a;
            liteAppGameTabUI.f132571y = z16;
            if (z16) {
                liteAppGameTabUI.getSwipeBackLayout().setEnableGesture(false);
            } else {
                liteAppGameTabUI.getSwipeBackLayout().setEnableGesture(true);
            }
        }
        h();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseView, com.tencent.liteapp.ui.a
    public void setIsPopGestureEnabled(boolean z16) {
        super.setIsPopGestureEnabled(z16);
        this.W = z16;
        h();
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        LiteAppCenter.publishGlobalEventToTopPage(getAppUuid(), "app.screenshot", (JSONObject) null);
    }
}
