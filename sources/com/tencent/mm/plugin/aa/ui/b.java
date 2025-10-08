package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final a f68382d;

    public b(a aVar) {
        super(2, (xp4.l3) null);
        this.f68382d = aVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/aa/ui/AAClickableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = this.f68382d;
        if (aVar != null) {
            ((f0) aVar).onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/aa/ui/AAClickableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
