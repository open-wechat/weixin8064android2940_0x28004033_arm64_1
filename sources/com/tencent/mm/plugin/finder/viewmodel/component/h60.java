package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class h60 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p60 f126527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126528e;

    public h60(p60 p60Var, c75.s0 s0Var) {
        this.f126527d = p60Var;
        this.f126528e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC$attachSubtitleContainer$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f126527d.G3(this.f126528e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC$attachSubtitleContainer$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
