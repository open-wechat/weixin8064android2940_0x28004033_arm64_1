package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderWxMsgUI f121619d;

    public gj(FinderWxMsgUI finderWxMsgUI) {
        this.f121619d = finderWxMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderWxMsgUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("finder_wx_msg_settings_scene", true);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity context = this.f121619d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Cd(context, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderWxMsgUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
