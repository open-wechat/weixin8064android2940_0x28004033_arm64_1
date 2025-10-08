package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164061d;

    public i6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164061d = textStatusDoWhatActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164061d;
        Object value = ((oh5.n) textStatusDoWhatActivityV2.K).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((NestedScrollView) value).scrollTo(0, 0);
        textStatusDoWhatActivityV2.S6().f();
        if (!textStatusDoWhatActivityV2.S6().isExpand) {
            textStatusDoWhatActivityV2.Q++;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
