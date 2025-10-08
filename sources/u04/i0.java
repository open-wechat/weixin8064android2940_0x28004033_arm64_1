package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class i0 extends t {

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f368832n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f368833o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
        this.f368832n = oh5.h.a(h0.f368830d);
        this.f368833o = oh5.h.a(new g0(this));
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc");
        return "SnsPublish.PicDraftPc";
    }
}
