package com.tencent.mm.pluginsdk.ui.span;

import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c0 extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f180729d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f180730e;

    /* renamed from: f, reason: collision with root package name */
    public final String f180731f;

    /* renamed from: g, reason: collision with root package name */
    public final u f180732g;

    public c0(String str, int i16, int i17, boolean z16, u uVar) {
        super(i16, i17);
        this.f180729d = true;
        this.f180730e = true;
        this.f180731f = "";
        this.f180730e = z16;
        this.f180731f = str;
        this.f180732g = uVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/span/MMSpanManager$LinkTextClickSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f180729d && (uVar = this.f180732g) != null) {
            uVar.a(this.f180731f);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/span/MMSpanManager$LinkTextClickSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0
    public void setColor(int i16, int i17) {
        super.setColor(i16, i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        if (this.f180730e) {
            oj.o0(textPaint, 0.8f);
        }
    }
}
