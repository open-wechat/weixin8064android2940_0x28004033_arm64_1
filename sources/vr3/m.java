package vr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f385654a = oh5.h.a(c.f385644d);

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f385655b = oh5.h.a(e.f385646d);

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f385656c = oh5.h.a(g.f385648d);

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f385657d = oh5.h.a(i.f385650d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f385658e = oh5.h.a(j.f385651d);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f385659f = oh5.h.a(d.f385645d);

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f385660g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f385661h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f385662i;

    public m() {
        oh5.h.a(b.f385643d);
        this.f385660g = oh5.h.a(a.f385642d);
        oh5.h.a(h.f385649d);
        oh5.h.a(f.f385647d);
        this.f385661h = oh5.h.a(k.f385652d);
        this.f385662i = oh5.h.a(l.f385653d);
    }

    public final int e() {
        SnsMethodCalculate.markStartTimeMs("getLittlePadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue = ((Number) ((oh5.n) this.f385654a).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getLittlePadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        return iIntValue;
    }

    public final int f() {
        SnsMethodCalculate.markStartTimeMs("getSmallPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        int iIntValue = ((Number) ((oh5.n) this.f385656c).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getSmallPadding", "com.tencent.mm.plugin.sns.ad.improve.base.AdItemLayoutAttribute");
        return iIntValue;
    }
}
