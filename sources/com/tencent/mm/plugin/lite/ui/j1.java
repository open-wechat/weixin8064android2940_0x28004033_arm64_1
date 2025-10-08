package com.tencent.mm.plugin.lite.ui;

import java.util.Map;

/* loaded from: classes6.dex */
public class j1 implements i40.f0 {
    public j1(k1 k1Var) {
    }

    @Override // i40.f0
    public void fail() {
        Map map = WxaLiteAppListUI.f135690n;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaLiteAppListUI", "page-level liteapp open failed", null);
    }

    @Override // i40.f0
    public boolean listenOnCreate() {
        return true;
    }

    @Override // i40.f0
    public void onCreate(long j16) {
        Map map = WxaLiteAppListUI.f135690n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppListUI", "page-level liteapp onCreate %d", Long.valueOf(j16));
    }

    @Override // i40.f0
    public void success() {
        Map map = WxaLiteAppListUI.f135690n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppListUI", "page-level liteapp open success", null);
    }
}
