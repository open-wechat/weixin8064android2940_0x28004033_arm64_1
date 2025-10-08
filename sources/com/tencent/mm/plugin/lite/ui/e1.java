package com.tencent.mm.plugin.lite.ui;

import android.view.View;
import java.util.Map;

/* loaded from: classes6.dex */
public class e1 implements i40.s {
    public e1(f1 f1Var) {
    }

    @Override // i40.s
    public void a(View view) {
        Map map = WxaLiteAppListUI.f135690n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppListUI", "view-level liteapp open success", null);
    }

    @Override // i40.s
    public void fail() {
        Map map = WxaLiteAppListUI.f135690n;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaLiteAppListUI", "view-level liteapp open failed", null);
    }
}
