package com.tencent.mm.plugin.game.luggage;

import android.util.DisplayMetrics;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class o implements ValueCallback {
    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        if (!"undefined".equals(str)) {
            float fK = x8.K(str, -1.0f);
            if (fK > 0.0f) {
                m2.j("MicroMsg.GameWebUtil", "update density with window.devicePixelRatio = %s", str);
                if (fK > 0.0f) {
                    zc1.z.f443519b = Float.valueOf(fK);
                    return;
                } else {
                    DisplayMetrics displayMetrics = zc1.z.f443518a;
                    return;
                }
            }
        }
        m2.s("MicroMsg.GameWebUtil", "invalid window.devicePixelRatio %s", str);
    }
}
