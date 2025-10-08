package com.tencent.mm.plugin.taskbar.ui;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f162723d;

    public i2(o2 o2Var) {
        this.f162723d = o2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        ((com.tencent.mm.feature.appbrand.support.a) ((yr.a) bv4.n0.c(yr.a.class))).getClass();
        String str = AppBrandGlobalSystemConfig.b().f72794q1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "parseCommonSetting wxaCommUseSetting: " + str, null);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TaskBarViewPresenter", "wxaCommUseSettingJson#get, fail since " + e16, null);
            jSONObject = new JSONObject();
        }
        this.f162723d.f162761k = jSONObject.optInt("UpdateRegularlySwitch", 0);
    }
}
