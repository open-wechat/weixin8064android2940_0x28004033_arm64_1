package com.tencent.mm.plugin.setting.ui.setting;

import java.util.Map;

/* loaded from: classes9.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(k kVar, int i16, byte[] bArr, String str) {
        kVar.getClass();
        if (bArr != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "save " + i16 + " to companion object Cache", null);
            v.D.put(Integer.valueOf(i16), bArr);
            Integer numValueOf = Integer.valueOf(i16);
            Map map = v.E;
            if (str == null) {
                str = "";
            }
            map.put(numValueOf, str);
        }
    }
}
