package com.tencent.mm.plugin.webwx.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f177875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q53.k f177876e;

    public v(k0 k0Var, q53.k kVar) {
        this.f177875d = k0Var;
        this.f177876e = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f177875d;
        boolean z16 = k0Var.f177828J;
        q53.k kVar = this.f177876e;
        if (z16) {
            i1 i1Var = new i1(k0Var.f177829d, 1, true);
            i1Var.q(k0Var.f177829d.getString(R.string.ghu), 17, is4.a.b(k0Var.f177829d, 14));
            i1Var.f198461i = new t(k0Var);
            i1Var.f198469q = new u(kVar, k0Var);
            i1Var.u();
        } else {
            m2.j("MicroMsg.LoginDeviceAdapter", kVar.f400920n + ", open message notify", null);
            k0.h(k0Var, kVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
