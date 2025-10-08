package cs3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f205737d;

    /* renamed from: e */
    public final /* synthetic */ Activity f205738e;

    /* renamed from: f */
    public final /* synthetic */ c0 f205739f;

    public b0(String str, Activity activity, c0 c0Var) {
        this.f205737d = str;
        this.f205738e = activity;
        this.f205739f = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetLocationGeo$doAction$2");
        rx3.s.c("", this.f205737d, this.f205738e, true, false, null, new a0(this.f205739f));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetLocationGeo$doAction$2");
    }
}
