package com.tencent.kinda.framework.app;

import com.tencent.kinda.gen.KindaLocationManager;
import com.tencent.mm.sdk.platformtools.m2;
import rf4.g0;
import wq4.r1;

/* loaded from: classes10.dex */
public class KindaLocationManagerImpl implements KindaLocationManager {
    private static final String TAG = "KindaLocationManagerImpl";

    @Override // com.tencent.kinda.gen.KindaLocationManager
    public String getCellInfo() {
        r1 r1VarB = g0.b();
        String str = r1VarB != null ? r1VarB.f408636p : "";
        m2.j(TAG, "getCellInfo return: " + str, null);
        return str;
    }

    @Override // com.tencent.kinda.gen.KindaLocationManager
    public String getEncryptInfo(boolean z16, boolean z17) {
        r1 r1VarB = g0.b();
        String str = r1VarB != null ? r1VarB.f408634n : "";
        m2.j(TAG, "getEncryptInfo return: " + str, null);
        return str;
    }

    @Override // com.tencent.kinda.gen.KindaLocationManager
    public String getEncryptKey() {
        r1 r1VarB = g0.b();
        String str = r1VarB != null ? r1VarB.f408635o : "";
        m2.j(TAG, "getEncryptKey return: " + str, null);
        return str;
    }
}
