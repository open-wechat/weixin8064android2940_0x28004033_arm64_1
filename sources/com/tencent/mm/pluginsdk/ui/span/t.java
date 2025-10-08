package com.tencent.mm.pluginsdk.ui.span;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f180819d;

    /* renamed from: e, reason: collision with root package name */
    public final s f180820e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(int i16, s obj) {
        super(obj.f180816d, obj.f180817e);
        kotlin.jvm.internal.o.g(obj, "obj");
        this.f180819d = i16;
        this.f180820e = obj;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/span/LinkTextClickSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        s sVar = this.f180820e;
        r rVar = sVar.f180818f;
        if (rVar != null) {
            rVar.a(widget, this.f180819d, sVar);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/span/LinkTextClickSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
