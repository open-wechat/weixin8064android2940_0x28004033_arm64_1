package com.tencent.mm.plugin.finder.account.component;

import android.view.View;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f96014d;

    public n(s sVar) {
        this.f96014d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife$initBottomLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b32.g gVar = b32.h.f11556a;
        s sVar = this.f96014d;
        gVar.b(sVar.f96026n);
        FinderAccountSwitchDrawer finderAccountSwitchDrawer = sVar.f96020e;
        if (finderAccountSwitchDrawer != null) {
            RecyclerViewDrawer.o(finderAccountSwitchDrawer, false, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife$initBottomLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
