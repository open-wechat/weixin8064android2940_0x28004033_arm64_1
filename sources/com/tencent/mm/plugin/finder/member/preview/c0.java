package com.tencent.mm.plugin.finder.member.preview;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e0 f114282d;

    public c0(e0 e0Var) {
        this.f114282d = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewPayUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e0.J3(this.f114282d, null, null, 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewPayUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
