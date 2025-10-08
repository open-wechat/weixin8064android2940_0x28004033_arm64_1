package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.h3 f195942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f195943e;

    public m3(tw4.h3 h3Var, Runnable runnable) {
        this.f195942d = h3Var;
        this.f195943e = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/DeleteConversationHelper$doDelete$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f195942d.z();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_CONVERSATION_DELETE_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
        this.f195943e.run();
        ie0.a.h(this, "com/tencent/mm/ui/DeleteConversationHelper$doDelete$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
