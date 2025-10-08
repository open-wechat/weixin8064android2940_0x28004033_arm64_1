package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o1 implements fr3.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ut3.b f205806a;

    public o1(ut3.b bVar) {
        this.f205806a = bVar;
    }

    @Override // fr3.b
    public final void a(String str, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState$onServerRun$2");
        boolean zB = obj instanceof Integer ? kotlin.jvm.internal.o.b(obj, 513) : false;
        ut3.b bVar = this.f205806a;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("error", i17);
            bundle.putBoolean("noticed", zB);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState$onServerRun$2");
    }
}
