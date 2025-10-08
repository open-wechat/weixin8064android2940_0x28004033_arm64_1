package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class o3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f98450d;

    /* renamed from: e */
    public final /* synthetic */ View f98451e;

    /* renamed from: f */
    public final /* synthetic */ f4 f98452f;

    /* renamed from: g */
    public final /* synthetic */ sf2.y0 f98453g;

    public o3(View view, View view2, f4 f4Var, sf2.y0 y0Var) {
        this.f98450d = view;
        this.f98451e = view2;
        this.f98452f = f4Var;
        this.f98453g = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$34", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f98450d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$34", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$34", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f98451e;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$34", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$34", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f98452f.f97744e.K(this.f98453g, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$34", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
