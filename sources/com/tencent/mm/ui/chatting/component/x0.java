package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f188319d;

    public x0(a1 a1Var) {
        this.f188319d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/ChatItemQuickSelectComponent$onEnterEditMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((e5) ((hx4.x) this.f188319d.f186947d.f315255c.a(hx4.x.class))).j0();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChatItemQuickSelectComponent$onEnterEditMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
