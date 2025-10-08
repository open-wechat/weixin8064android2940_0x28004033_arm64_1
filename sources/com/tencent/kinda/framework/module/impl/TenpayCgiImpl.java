package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.gen.TenpayCgi;
import com.tencent.kinda.gen.TenpayCgiCallback;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes7.dex */
public class TenpayCgiImpl implements TenpayCgi {
    private static final String TAG = "WXP";

    @Override // com.tencent.kinda.gen.TenpayCgi
    public void request(int i16, String str, HashMap<String, String> map, HashMap<String, String> map2, TenpayCgiCallback tenpayCgiCallback) {
        String.format("requestTenpay: cgiId:%d", Integer.valueOf(i16));
        NetSceneTenpay netSceneTenpay = new NetSceneTenpay(i16, str, map, map2, tenpayCgiCallback);
        j1.i();
        j1.n().f345592b.g(netSceneTenpay);
        String.format("MMCore.getNetSceneQueue().doScene %s", netSceneTenpay);
    }
}
