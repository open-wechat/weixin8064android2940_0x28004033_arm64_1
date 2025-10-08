package com.tencent.mm.plugin.hp.mmdiff;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import gy2.b;
import gy2.j;

/* loaded from: classes9.dex */
public class MMDiffPatchResultService extends AbstractMMdiffResultService {

    /* renamed from: e, reason: collision with root package name */
    public static j f133929e;

    /* renamed from: f, reason: collision with root package name */
    public static j f133930f;

    /* renamed from: d, reason: collision with root package name */
    public boolean f133931d = true;

    public static void b(Context context, b bVar, boolean z16) {
        try {
            Intent intent = new Intent();
            intent.setClass(context, MMDiffPatchResultService.class);
            intent.putExtra("result_extra", bVar);
            intent.putExtra("needKillProccess", z16);
            context.startService(intent);
        } catch (Throwable th6) {
            ShareTinkerLog.e("Tinker.MMDiffPatchResultService.HdiffApk", "run result service fail, exception:" + th6, new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.hp.mmdiff.AbstractMMdiffResultService
    public void a(b bVar) {
        j jVar;
        j jVar2;
        if (bVar == null) {
            m2.e("Tinker.MMDiffPatchResultService.HdiffApk", "MMDiffPatchResultService received null result!!!!", null);
            return;
        }
        m2.j("Tinker.MMDiffPatchResultService.HdiffApk", "MMDiffPatchResultService receive result: %s, needKillProccess = %s", bVar.toString(), Boolean.valueOf(this.f133931d));
        m2.j("Tinker.MMDiffPatchResultService.HdiffApk", "isAuto = %s, autoResultCallBack = %s, maunalResultCallBack = %s.", Boolean.valueOf(bVar.f257033f), f133930f, f133929e);
        if (bVar.f257033f && (jVar2 = f133930f) != null) {
            jVar2.a(bVar);
        }
        if (bVar.f257033f || (jVar = f133929e) == null) {
            return;
        }
        jVar.a(bVar);
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.hp.mmdiff.AbstractMMdiffResultService, android.app.IntentService
    public void onHandleIntent(Intent intent) {
        if (intent == null) {
            ShareTinkerLog.e("Tinker.MMDiffPatchResultService.HdiffApk", "AbstractResultService received a null intent, ignoring.", new Object[0]);
            return;
        }
        b bVar = (b) ShareIntentUtil.getSerializableExtra(intent, "result_extra");
        this.f133931d = intent.getBooleanExtra("needKillProccess", true);
        a(bVar);
    }
}
