package com.tencent.mm.plugin.webwx.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelsimple.s1;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes6.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q53.k f177809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f177810e;

    public d0(q53.k kVar, k0 k0Var) {
        this.f177809d = kVar;
        this.f177810e = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q53.k kVar = this.f177809d;
        boolean z16 = kVar.L;
        k0 k0Var = this.f177810e;
        if (z16) {
            q53.i.K(kVar, s1.f67264e);
            kVar.L = false;
            k0Var.D.setChecked(!r9.isChecked());
        } else {
            Context context = k0Var.f177829d;
            String str = kVar.A;
            String string = context.getString(R.string.l7p);
            boolean z17 = x8.f182599a;
            if (str == null) {
                str = string;
            }
            e1.z(context, str, k0Var.f177829d.getString(R.string.l7r), k0Var.f177829d.getString(R.string.l7q), k0Var.f177829d.getString(R.string.f46319sg), new b0(kVar, k0Var), c0.f177807d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
