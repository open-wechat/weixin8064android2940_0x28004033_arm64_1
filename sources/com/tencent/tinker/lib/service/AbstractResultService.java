package com.tencent.tinker.lib.service;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import ze5.a;

/* loaded from: classes9.dex */
public abstract class AbstractResultService extends IntentService {
    public AbstractResultService() {
        super("TinkerResultService");
    }

    public static void b(Context context, a aVar, String str) {
        if (str == null) {
            throw new TinkerRuntimeException("resultServiceClass is null.");
        }
        try {
            Intent intent = new Intent();
            intent.setClassName(context, str);
            intent.putExtra("result_extra", aVar);
            context.startService(intent);
        } catch (Throwable th6) {
            ShareTinkerLog.e("Tinker.AbstractResultService", "run result service fail, exception:" + th6, new Object[0]);
        }
    }

    public abstract void a(a aVar);

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        if (intent == null) {
            ShareTinkerLog.e("Tinker.AbstractResultService", "AbstractResultService received a null intent, ignoring.", new Object[0]);
        } else {
            a((a) ShareIntentUtil.getSerializableExtra(intent, "result_extra"));
        }
    }
}
