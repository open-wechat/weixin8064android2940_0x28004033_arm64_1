package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class vh implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hi f117425d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yh f117426e;

    public vh(hi hiVar, yh yhVar) {
        this.f117425d = hiVar;
        this.f117426e = yhVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileTemplateUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RefreshLoadMoreLayout refreshLoadMoreLayoutB3 = this.f117425d.B3();
        kotlin.jvm.internal.o.f(refreshLoadMoreLayoutB3, "access$getRlLayout(...)");
        RefreshLoadMoreLayout.T(refreshLoadMoreLayoutB3, 0, false, null, 7, null);
        this.f117426e.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTemplateUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
