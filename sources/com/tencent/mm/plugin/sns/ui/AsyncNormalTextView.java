package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class AsyncNormalTextView extends CollapsibleTextView {
    public String A;
    public pp B;
    public BaseTimeLineItem.BaseViewHolder C;
    public int D;

    /* renamed from: z */
    public final Context f156491z;

    public AsyncNormalTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.D = 0;
        this.f156491z = context;
    }

    public String getContent() {
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        String str = this.A;
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        return str;
    }

    public void i() {
        CharSequence charSequenceF;
        String str;
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.A)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AsyncNormalTextView", "buildContent: show , textType:%d", Integer.valueOf(this.D));
            System.currentTimeMillis();
            setVisibility(0);
            int i16 = this.D;
            Context context = this.f156491z;
            if (i16 == 1) {
                if (this.A.length() > 100) {
                    str = this.A.substring(0, 100) + "...";
                } else {
                    str = this.A;
                }
                this.A = str;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str2 = this.A;
                float textSize = this.f156524f.getTextSize();
                ((w90.e) xVar).getClass();
                CharSequence charSequenceF2 = tw3.m.f(this.f156535t.f160842a.field_snsId, new SpannableStringBuilder(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize)), 0, 2);
                int i17 = this.D;
                TextView.BufferType bufferType = TextView.BufferType.NORMAL;
                pp ppVar = this.B;
                HashMap map = ppVar.f160260r;
                vs vsVar = this.f156535t;
                e(i17, charSequenceF2, bufferType, map, vsVar.f160854h, vsVar.f160855i, ppVar, this.A, vsVar.f160863q);
            } else {
                vs vsVar2 = this.f156535t;
                CharSequence charSequence = vsVar2 != null ? vsVar2.f160850e : null;
                if (charSequence == null) {
                    x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                    String str3 = this.A;
                    float textSize2 = this.f156524f.getTextSize();
                    ((w90.e) xVar2).getClass();
                    charSequenceF = tw3.m.f(this.f156535t.f160842a.field_snsId, new SpannableStringBuilder(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str3, textSize2)), 0, 2);
                } else {
                    charSequenceF = charSequence;
                }
                vs vsVar3 = this.f156535t;
                if (vsVar3 != null) {
                    int i18 = this.D;
                    TextView.BufferType bufferType2 = TextView.BufferType.SPANNABLE;
                    pp ppVar2 = this.B;
                    e(i18, charSequenceF, bufferType2, ppVar2.f160260r, vsVar3.f160854h, vsVar3.f160855i, ppVar2, this.A, vsVar3.f160863q);
                }
            }
            vs vsVar4 = this.f156535t;
            fm fmVar = new fm(vsVar4.f160855i, vsVar4.f160854h, false, false, 1);
            fmVar.f158581f = vsVar4.f160870x;
            this.f156524f.setTag(fmVar);
            SnsTextView snsTextView = this.f156525g;
            if (snsTextView != null) {
                snsTextView.setTag(fmVar);
            }
            BaseTimeLineItem.BaseViewHolder baseViewHolder = this.C;
            SnsMethodCalculate.markStartTimeMs("bindOpTvCollapseHolder", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
            this.f156526h.setTag(baseViewHolder);
            SnsMethodCalculate.markEndTimeMs("bindOpTvCollapseHolder", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
            setTag(this.C);
        }
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
    }

    public void j(com.tencent.mm.pluginsdk.ui.span.a aVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("setAdTagClickCallback", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        SnsMethodCalculate.markStartTimeMs("setAdTagClickCallback", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        this.f156536u = aVar;
        this.f156537v = i16;
        SnsMethodCalculate.markEndTimeMs("setAdTagClickCallback", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        SnsMethodCalculate.markEndTimeMs("setAdTagClickCallback", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
    }

    public void k(String str, pp ppVar, int i16, vs vsVar) {
        SnsMethodCalculate.markStartTimeMs("setContent", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        this.D = i16;
        this.A = str;
        this.B = ppVar;
        this.f156535t = vsVar;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("setContent", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        SnsMethodCalculate.markStartTimeMs("onInitializeAccessibilityNodeInfo", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.A);
        SnsMethodCalculate.markEndTimeMs("onInitializeAccessibilityNodeInfo", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
    }

    @Override // com.tencent.mm.plugin.sns.ui.CollapsibleTextView, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        super.onLayout(z16, i16, i17, i18, i19);
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        super.onMeasure(i16, i17);
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        SnsMethodCalculate.markStartTimeMs("onPopulateAccessibilityEvent", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.getText().add(this.A);
        SnsMethodCalculate.markEndTimeMs("onPopulateAccessibilityEvent", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
    }

    public void setContentWidth(int i16) {
        SnsMethodCalculate.markStartTimeMs("setContentWidth", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        if (this.f156525g != null) {
            this.f156524f.setSpecialWidth(i16);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i16, -2);
            this.f156525g.setLayoutParams(layoutParams);
            this.f156524f.setLayoutParams(layoutParams);
            this.f156526h.setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("setContentWidth", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
    }

    public void setShow(BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("setShow", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
        this.C = baseViewHolder;
        i();
        SnsMethodCalculate.markEndTimeMs("setShow", "com.tencent.mm.plugin.sns.ui.AsyncNormalTextView");
    }

    public AsyncNormalTextView(Context context) {
        super(context);
        this.D = 0;
        this.f156491z = context;
    }
}
