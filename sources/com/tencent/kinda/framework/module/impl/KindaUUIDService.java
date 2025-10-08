package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.gen.KUUIDService;
import java.util.UUID;
import nt0.b2;
import vn.w0;

/* loaded from: classes10.dex */
public class KindaUUIDService implements KUUIDService {
    @Override // com.tencent.kinda.gen.KUUIDService
    public boolean adbEnable() {
        return w0.a();
    }

    @Override // com.tencent.kinda.gen.KUUIDService
    public boolean developmentSettingEnable() {
        return w0.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0168  */
    @Override // com.tencent.kinda.gen.KUUIDService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.kinda.gen.ITransmitKvData getExtendInfo() {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.kinda.framework.module.impl.KindaUUIDService.getExtendInfo():com.tencent.kinda.gen.ITransmitKvData");
    }

    @Override // com.tencent.kinda.gen.KUUIDService
    public String getOaid() {
        return w0.n();
    }

    @Override // com.tencent.kinda.gen.KUUIDService
    public String getUuid() {
        return UUID.randomUUID().toString();
    }

    @Override // com.tencent.kinda.gen.KUUIDService
    public boolean isWechatClient() {
        return b2.X();
    }
}
