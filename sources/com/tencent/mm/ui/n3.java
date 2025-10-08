package com.tencent.mm.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.h3 f196229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f196230e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f196231f;

    public n3(tw4.h3 h3Var, Context context, Runnable runnable) {
        this.f196229d = h3Var;
        this.f196230e = context;
        this.f196231f = runnable;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/DismissConversationHelper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f196229d.z();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_CONVERSATION_DISMISS_INTRO_BOOLEAN_SYNC, Boolean.FALSE);
        p3.a(this.f196230e, this.f196231f);
        ie0.a.h(this, "com/tencent/mm/ui/DismissConversationHelper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
