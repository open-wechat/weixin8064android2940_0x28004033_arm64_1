package com.tencent.mm.ipcinvoker.wx_extension.service;

import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.ipcinvoker.BaseIPCService;
import com.tencent.mm.ipcinvoker.i0;

/* loaded from: classes6.dex */
public abstract class MMBaseIPCService extends BaseIPCService {
    @Override // com.tencent.mm.ipcinvoker.BaseIPCService, android.app.Service
    public IBinder onBind(Intent intent) {
        i0.b();
        return super.onBind(intent);
    }
}
