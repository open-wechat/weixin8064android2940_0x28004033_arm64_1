package c14;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g implements a65.b {

    /* renamed from: a, reason: collision with root package name */
    public final c f19051a;

    /* renamed from: b, reason: collision with root package name */
    public final d f19052b;

    /* renamed from: c, reason: collision with root package name */
    public final e f19053c;

    /* renamed from: d, reason: collision with root package name */
    public final f f19054d;

    public g() {
        c cVar = new c();
        this.f19052b = new d(this);
        this.f19053c = new e(this);
        this.f19054d = new f(this);
        this.f19051a = cVar;
    }

    @Override // a65.b
    public Object a() {
        SnsMethodCalculate.markStartTimeMs("originalApi", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi");
        SnsMethodCalculate.markStartTimeMs("originalApi", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi");
        SnsMethodCalculate.markEndTimeMs("originalApi", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi");
        SnsMethodCalculate.markEndTimeMs("originalApi", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi");
        return this.f19051a;
    }
}
