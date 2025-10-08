package vt3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ tt3.a f386128d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f386129e;

    public a(b bVar, tt3.a aVar, Bundle bundle) {
        this.f386128d = aVar;
        this.f386129e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl$1");
        this.f386128d.onCallbackFromServer(this.f386129e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl$1");
    }
}
