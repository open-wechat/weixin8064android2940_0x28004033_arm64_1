package uz3;

import android.content.res.Resources;
import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.b1;

/* loaded from: classes4.dex */
public class c extends b1 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseTimeLineItem f377116g;

    public c(BaseTimeLineItem baseTimeLineItem) {
        this.f377116g = baseTimeLineItem;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.b1, com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$AppClickSpan");
        this.f377116g.f159344h.f160252j.f160498k.onClick(view);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$AppClickSpan");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.b1, com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$AppClickSpan");
        int color = this.f377116g.f159342f.getResources().getColor(R.color.f36337a61);
        if (getPress()) {
            textPaint.bgColor = color;
        } else {
            textPaint.bgColor = 0;
        }
        SnsMethodCalculate.markEndTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$AppClickSpan");
    }
}
