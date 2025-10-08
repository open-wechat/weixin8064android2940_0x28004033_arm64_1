package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j60 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p60 f126736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126737e;

    public j60(p60 p60Var, c75.s0 s0Var) {
        this.f126736d = p60Var;
        this.f126737e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC$attachSubtitleContainer$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f126736d.G3(this.f126737e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC$attachSubtitleContainer$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
