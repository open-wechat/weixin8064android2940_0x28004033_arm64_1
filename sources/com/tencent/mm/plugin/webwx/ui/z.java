package com.tencent.mm.plugin.webwx.ui;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes6.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f177884d;

    /* renamed from: e */
    public final /* synthetic */ q53.k f177885e;

    /* renamed from: f */
    public final /* synthetic */ Animator f177886f;

    public z(k0 k0Var, q53.k kVar, Animator animator) {
        this.f177884d = k0Var;
        this.f177885e = kVar;
        this.f177886f = animator;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f177884d;
        if (k0Var.K) {
            k0Var.f177843u.setBackgroundResource(R.drawable.oy);
            k0Var.f177844v.setIconColor(k0Var.f177829d.getResources().getColor(R.color.FG_0));
        } else {
            k0Var.f177843u.setBackgroundResource(R.drawable.oz);
            k0Var.f177844v.setIconColor(k0Var.f177829d.getResources().getColor(R.color.BW_100_Alpha_0_8));
        }
        StringBuilder sb6 = new StringBuilder();
        q53.k kVar = this.f177885e;
        sb6.append(kVar.f400920n);
        sb6.append(", lockUnlockWebEx isLock:");
        sb6.append(k0Var.K);
        m2.j("MicroMsg.LoginDeviceAdapter", sb6.toString(), null);
        int i16 = k0Var.K ? 2 : 1;
        int iIntValue = kVar.f400913d;
        k0Var.getClass();
        Integer num = (Integer) ((HashMap) wk4.k0.f393214g).get(Integer.valueOf(iIntValue));
        if (num != null) {
            iIntValue = num.intValue();
        }
        new wk4.k0(i16, iIntValue, kVar.f400922p, 1).doScene(j1.d().f66669d, new y(k0Var, kVar));
        k0Var.f177846x.setVisibility(0);
        this.f177886f.start();
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
