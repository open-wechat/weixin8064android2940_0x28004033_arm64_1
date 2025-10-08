package com.tencent.mm.plugin.lite;

import com.tencent.mm.app.e5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class n0 implements e5 {
    @Override // com.tencent.mm.app.e5
    public void S0(String str) {
        if (w.f135847o[0]) {
            m2.j("MicroMsg.MMWxaLiteAppCenter", "onProcessBackground", null);
            LiteAppCenter.onBackground("", 0L);
        }
    }

    @Override // com.tencent.mm.app.e5
    public void d6(String str) {
        if (w.f135847o[0]) {
            m2.j("MicroMsg.MMWxaLiteAppCenter", "onProcessForeground", null);
            LiteAppCenter.onForeground("", 0L);
        }
    }
}
