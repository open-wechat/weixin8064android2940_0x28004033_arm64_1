package com.tencent.mm.plugin.webwx.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import tw4.e1;
import wq4.gu3;

/* loaded from: classes7.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q53.k f177822d;

    /* renamed from: e */
    public final /* synthetic */ k0 f177823e;

    public i0(q53.k kVar, k0 k0Var) {
        this.f177822d = kVar;
        this.f177823e = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q53.k kVar = this.f177822d;
        boolean z16 = kVar.N;
        k0 k0Var = this.f177823e;
        if (!z16) {
            Context context = k0Var.f177829d;
            String str = kVar.C;
            String string = context.getString(R.string.n3k);
            boolean z17 = x8.f182599a;
            if (str == null) {
                str = string;
            }
            e1.z(context, str, k0Var.f177829d.getString(R.string.n3l), k0Var.f177829d.getString(R.string.l7q), k0Var.f177829d.getString(R.string.sg), new g0(kVar, k0Var), h0.f177820d);
        } else if (x8.K0(kVar.D)) {
            q53.i.L(kVar, gu3.kKeepLoggedInDisabled);
            kVar.N = false;
            k0Var.F.setChecked(!r11.isChecked());
        } else {
            Context context2 = k0Var.f177829d;
            e1.z(context2, kVar.D, context2.getString(R.string.n3j), k0Var.f177829d.getString(R.string.so), k0Var.f177829d.getString(R.string.sg), new e0(kVar, k0Var), f0.f177814d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
