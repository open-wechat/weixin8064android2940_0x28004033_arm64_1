package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bs3.b f205761d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f205762e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f205763f;

    public f1(bs3.b bVar, String str, long j16) {
        this.f205761d = bVar;
        this.f205762e = str;
        this.f205763f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenWebView$doAction$2");
        bs3.b bVar = this.f205761d;
        bv3.a0.c(bVar.a(), this.f205762e, bVar.b(), bVar.b().l(), this.f205763f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenWebView$doAction$2");
    }
}
