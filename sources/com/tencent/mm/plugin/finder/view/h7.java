package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final h7 f124303d = new h7();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCommentFooter$refreshSwitchSceneView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$refreshSwitchSceneView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
