package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class d9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f126077d;

    /* renamed from: e */
    public final /* synthetic */ f9 f126078e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f126079f;

    public d9(Context context, f9 f9Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f126077d = context;
        this.f126078e = f9Var;
        this.f126079f = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderCreateAccountFullScreenUIC$initDialog$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f126077d;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(context));
        f9 f9Var = this.f126078e;
        if (!zK0) {
            f9.B3(f9Var, 4);
        } else if (context instanceof Activity) {
            Intent intent = new Intent();
            intent.putExtra("key_create_scene", f9Var.f126333h);
            intent.putExtra("key_router_to_profile", false);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ob(context, intent);
        }
        f9Var.f126335m = true;
        this.f126079f.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderCreateAccountFullScreenUIC$initDialog$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
