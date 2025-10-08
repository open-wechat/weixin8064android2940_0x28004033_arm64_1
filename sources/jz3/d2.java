package jz3;

import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.rw;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class d2 extends p3 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g2 f284948h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(nz3.p pVar, g2 g2Var) {
        super(pVar);
        this.f284948h = g2Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.b1, com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure$loadAppNameView$1");
        kotlin.jvm.internal.o.g(widget, "widget");
        SnsMethodCalculate.markStartTimeMs("getFixInfo", "com.tencent.mm.plugin.sns.ui.improve.item.SnsClickableSpanV2");
        SnsMethodCalculate.markEndTimeMs("getFixInfo", "com.tencent.mm.plugin.sns.ui.improve.item.SnsClickableSpanV2");
        nz3.p pVar = this.f285085g;
        this.f284948h.x("MicroMsg.Improve.TimelineItemMeasure", "appNameStub click,snsId:".concat(pVar.f1()));
        SnsMethodCalculate.markStartTimeMs("getFixInfo", "com.tencent.mm.plugin.sns.ui.improve.item.SnsClickableSpanV2");
        SnsMethodCalculate.markEndTimeMs("getFixInfo", "com.tencent.mm.plugin.sns.ui.improve.item.SnsClickableSpanV2");
        widget.setTag(pVar.m1());
        rw.c(widget, 0);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure$loadAppNameView$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.b1, com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        SnsMethodCalculate.markStartTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure$loadAppNameView$1");
        kotlin.jvm.internal.o.g(ds5, "ds");
        int iD = is4.a.d(this.f284948h.getContext(), R.color.f36337a61);
        if (getPress()) {
            ds5.bgColor = iD;
        } else {
            ds5.bgColor = 0;
        }
        SnsMethodCalculate.markEndTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure$loadAppNameView$1");
    }
}
