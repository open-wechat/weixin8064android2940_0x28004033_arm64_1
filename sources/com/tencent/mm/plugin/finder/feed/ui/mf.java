package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class mf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderOriginalRequestUI f104538d;

    public mf(FinderOriginalRequestUI finderOriginalRequestUI) {
        this.f104538d = finderOriginalRequestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderOriginalRequestUI$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CheckBox checkBox = this.f104538d.f103699v;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("readCheckBox");
            throw null;
        }
        checkBox.toggle();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderOriginalRequestUI$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
