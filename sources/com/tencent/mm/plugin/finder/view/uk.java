package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class uk implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f125137d;

    /* renamed from: e */
    public final /* synthetic */ vk f125138e;

    /* renamed from: f */
    public final /* synthetic */ wk f125139f;

    public uk(kotlin.jvm.internal.h0 h0Var, vk vkVar, wk wkVar) {
        this.f125137d = h0Var;
        this.f125138e = vkVar;
        this.f125139f = wkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderWxProfileApi$IdConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((WeImageView) this.f125137d.f292782d).setVisibility(0);
        this.f125138e.f125194e.invoke(Integer.valueOf(this.f125139f.f125275e));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$IdConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
