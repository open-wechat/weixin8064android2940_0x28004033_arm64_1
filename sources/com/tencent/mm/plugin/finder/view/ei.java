package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ei implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fi f124127d;

    public ei(fi fiVar) {
        this.f124127d = fiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderShareProductWxaCoverWidget$setClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick data:");
        fi fiVar = this.f124127d;
        sb6.append(fiVar.f124199b);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareProductWxaCoverWidget", sb6.toString(), null);
        com.tencent.mm.ipcinvoker.d0.e(com.tencent.mm.sdk.platformtools.a3.f181961b, new IPCString(fiVar.f124199b), zh.class, new di(), null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderShareProductWxaCoverWidget$setClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
