package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class t extends s04.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f368859d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f368860e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f368861f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f368862g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f368863h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f368864i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f368865j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f368866k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f368867l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f368868m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
        this.f368859d = oh5.h.a(new p(this));
        oh5.h.a(new f(this));
        this.f368860e = oh5.h.a(new g(this));
        this.f368861f = oh5.h.a(new k(this));
        this.f368862g = oh5.h.a(new l(this));
        this.f368863h = oh5.h.a(new m(this));
        this.f368864i = oh5.h.a(new q(this));
        this.f368865j = oh5.h.a(new r(this));
        this.f368866k = oh5.h.a(new s(this));
        oh5.h.a(new h(this));
        this.f368867l = oh5.h.a(new n(this));
        oh5.h.a(new i(this));
        oh5.h.a(new o(this));
        this.f368868m = oh5.h.a(new j(this));
    }

    public final f0 j() {
        SnsMethodCalculate.markStartTimeMs("getDialogPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        f0 f0Var = (f0) ((oh5.n) this.f368868m).getValue();
        SnsMethodCalculate.markEndTimeMs("getDialogPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        return f0Var;
    }

    public final l0 k() {
        SnsMethodCalculate.markStartTimeMs("getFileManagerPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        l0 l0Var = (l0) ((oh5.n) this.f368862g).getValue();
        SnsMethodCalculate.markEndTimeMs("getFileManagerPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        return l0Var;
    }

    public final r0 l() {
        SnsMethodCalculate.markStartTimeMs("getLivePhotoWorkPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        r0 r0Var = (r0) ((oh5.n) this.f368867l).getValue();
        SnsMethodCalculate.markEndTimeMs("getLivePhotoWorkPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        return r0Var;
    }

    public final z0 m() {
        SnsMethodCalculate.markStartTimeMs("getModelPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        z0 z0Var = (z0) ((oh5.n) this.f368859d).getValue();
        SnsMethodCalculate.markEndTimeMs("getModelPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        return z0Var;
    }

    public final d1 n() {
        SnsMethodCalculate.markStartTimeMs("getReportPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        d1 d1Var = (d1) ((oh5.n) this.f368865j).getValue();
        SnsMethodCalculate.markEndTimeMs("getReportPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        return d1Var;
    }

    public final e1 o() {
        SnsMethodCalculate.markStartTimeMs("getScopePc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        e1 e1Var = (e1) ((oh5.n) this.f368866k).getValue();
        SnsMethodCalculate.markEndTimeMs("getScopePc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
        return e1Var;
    }
}
