package pw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f331400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f331401e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f331402f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f331403g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f331404h;

    public c0(String str, String str2, int i16, int i17, String str3) {
        this.f331400d = str;
        this.f331401e = str2;
        this.f331402f = i16;
        this.f331403g = i17;
        this.f331404h = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdTecReportUtil$1");
        d0.a(this.f331400d, this.f331401e, this.f331402f, this.f331403g, this.f331404h);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdTecReportUtil$1");
    }
}
