package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import xp4.l3;

/* loaded from: classes4.dex */
public class b1 extends x0 {

    /* renamed from: d */
    public final Object f180726d;

    /* renamed from: e */
    public final a1 f180727e;

    /* renamed from: f */
    public Boolean f180728f;

    public b1() {
        this.f180728f = Boolean.TRUE;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.pluginsdk.ui.span.SnsClickableSpan");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/span/SnsClickableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        a1 a1Var = this.f180727e;
        if (a1Var != null) {
            a1Var.a(view, this.f180726d);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/span/SnsClickableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.pluginsdk.ui.span.SnsClickableSpan");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        SnsMethodCalculate.markStartTimeMs("updateDrawState", "com.tencent.mm.pluginsdk.ui.span.SnsClickableSpan");
        super.updateDrawState(textPaint);
        if (this.f180728f.booleanValue()) {
            oj.o0(textPaint, 0.8f);
        }
        SnsMethodCalculate.markEndTimeMs("updateDrawState", "com.tencent.mm.pluginsdk.ui.span.SnsClickableSpan");
    }

    public b1(Context context, Object obj, a1 a1Var) {
        super(2, (l3) null);
        this.f180728f = Boolean.TRUE;
        this.f180727e = a1Var;
        this.f180726d = obj;
    }

    public b1(Context context, Object obj, a1 a1Var, int i16) {
        super(2, (l3) null);
        this.f180728f = Boolean.TRUE;
        this.f180727e = a1Var;
        this.f180726d = obj;
        setColorConfig(i16);
    }

    public b1(Object obj, a1 a1Var) {
        super(2, (l3) null);
        this.f180728f = Boolean.TRUE;
        this.f180727e = a1Var;
        this.f180726d = obj;
        setColorConfig(2);
    }
}
