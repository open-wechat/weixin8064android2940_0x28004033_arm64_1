package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final f1 f80988d = new f1();

    public f1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        try {
            String str = AppBrandGlobalSystemConfig.b().f72786l1;
            return str != null ? new JSONObject(str) : new JSONObject();
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.TradeGuaranteeMenuSetting", "tradeGuaranteeMenuSettingJson#get, fail since " + e16, null);
            return new JSONObject();
        }
    }
}
