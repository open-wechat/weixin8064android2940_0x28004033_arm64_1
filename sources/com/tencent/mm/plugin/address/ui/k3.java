package com.tencent.mm.plugin.address.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class k3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q01.b f70200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3 f70201e;

    public k3(o3 o3Var, q01.b bVar) {
        this.f70201e = o3Var;
        this.f70200d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$AddressesAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        HashMap map = new HashMap();
        o3 o3Var = this.f70201e;
        map.put("enter_scene_address", Integer.valueOf(o3Var.f70237g.f70135w));
        map.put("page_state", Integer.valueOf(o3Var.f70237g.f70137y ? 2 : 1));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("select_address", "view_clk", map, 33328);
        o3Var.f70237g.L6(this.f70200d.f332028d, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$AddressesAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
