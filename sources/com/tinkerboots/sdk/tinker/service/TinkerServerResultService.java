package com.tinkerboots.sdk.tinker.service;

import com.tencent.tinker.lib.service.DefaultTinkerResultService;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import ze5.a;

/* loaded from: classes9.dex */
public class TinkerServerResultService extends DefaultTinkerResultService {
    @Override // com.tencent.tinker.lib.service.DefaultTinkerResultService, com.tencent.tinker.lib.service.AbstractResultService
    public void a(a aVar) {
        if (aVar == null) {
            ShareTinkerLog.v("Tinker.TinkerServerResultService", "received null result!!!!", new Object[0]);
            return;
        }
        ShareTinkerLog.v("Tinker.TinkerServerResultService", "receive result: %s", aVar.toString());
        bf5.a.c(getApplicationContext());
        if (!aVar.f444460d) {
            ShareTinkerLog.v("Tinker.TinkerServerResultService", "patch fail, please check reason", new Object[0]);
            return;
        }
        ShareTinkerLog.v("Tinker.TinkerServerResultService", "patch success, please restart process", new Object[0]);
        d(new File(aVar.f444461e));
        if (c(aVar)) {
            return;
        }
        ShareTinkerLog.v("Tinker.TinkerServerResultService", "I have already install the newly patch version!", new Object[0]);
    }
}
