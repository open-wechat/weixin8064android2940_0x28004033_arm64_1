package jz3;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gf5.n20;

/* loaded from: classes4.dex */
public final class s2 extends com.tencent.mm.pluginsdk.ui.span.b1 {

    /* renamed from: g */
    public final /* synthetic */ a3 f285107g;

    /* renamed from: h */
    public final /* synthetic */ n20 f285108h;

    public s2(a3 a3Var, n20 n20Var) {
        this.f285107g = a3Var;
        this.f285108h = n20Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.b1, com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadAppNameView$1");
        kotlin.jvm.internal.o.g(widget, "widget");
        a3 a3Var = this.f285107g;
        Context context = a3Var.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String finderUsername = this.f285108h.getFinderUsername();
        kotlin.jvm.internal.o.f(finderUsername, "getFinderUsername(...)");
        SnsMethodCalculate.markStartTimeMs("access$jumpToFinderProfile", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        a3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("jumpToFinderProfile", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new r2(context, finderUsername, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("jumpToFinderProfile", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("access$jumpToFinderProfile", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadAppNameView$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.b1, com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        SnsMethodCalculate.markStartTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadAppNameView$1");
        kotlin.jvm.internal.o.g(ds5, "ds");
        int iD = is4.a.d(this.f285107g.getContext(), R.color.a61);
        if (getPress()) {
            ds5.bgColor = iD;
        } else {
            ds5.bgColor = 0;
        }
        SnsMethodCalculate.markEndTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadAppNameView$1");
    }
}
