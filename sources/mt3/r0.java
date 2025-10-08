package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f306804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f306805e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f306806f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f306807g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a1 f306808h;

    public r0(a1 a1Var, long j16, int i16, boolean z16, boolean z17) {
        this.f306808h = a1Var;
        this.f306804d = j16;
        this.f306805e = i16;
        this.f306806f = z16;
        this.f306807g = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$2");
        this.f306808h.E(this.f306804d, this.f306805e, this.f306806f, this.f306807g);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$2");
    }
}
