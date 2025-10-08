package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RelativeLayout f163065d;

    /* renamed from: e */
    public final /* synthetic */ AuthorizationRequestUI f163066e;

    public d0(RelativeLayout relativeLayout, AuthorizationRequestUI authorizationRequestUI) {
        this.f163065d = relativeLayout;
        this.f163066e = authorizationRequestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/AuthorizationRequestUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l44.a0 a0Var = (l44.a0) bv4.n0.c(l44.a0.class);
        Context context = this.f163065d.getContext();
        AuthorizationRequestUI authorizationRequestUI = this.f163066e;
        a0Var.O5(context, authorizationRequestUI.getIntent().getIntExtra("intent_extra_type", 0), authorizationRequestUI.getIntent().getStringExtra("intent_extra_key"), authorizationRequestUI.getIntent().getStringExtra("intent_extra_title"), authorizationRequestUI.getIntent().getStringExtra("intent_extra_digest"), authorizationRequestUI.getIntent().getStringExtra("intent_extra_content"), null, new c0(authorizationRequestUI));
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/AuthorizationRequestUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
