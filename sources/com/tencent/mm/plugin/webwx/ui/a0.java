package com.tencent.mm.plugin.webwx.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.app.p7;
import java.util.ArrayList;
import vr.v1;

/* loaded from: classes7.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f177801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q53.k f177802e;

    public a0(k0 k0Var, q53.k kVar) {
        this.f177801d = k0Var;
        this.f177802e = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("Chat_User", "filehelper");
        intent.putExtra("key_show_bottom_app_panel", true);
        p7 p7Var = ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d;
        k0 k0Var = this.f177801d;
        p7Var.h(intent, k0Var.f177829d);
        int i16 = this.f177802e.f400920n;
        r rVar = k0Var.f177830e;
        if (rVar != null) {
            ((LoginDeviceListUI) rVar).finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
