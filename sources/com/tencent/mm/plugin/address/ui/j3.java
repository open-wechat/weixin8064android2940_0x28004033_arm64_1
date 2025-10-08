package com.tencent.mm.plugin.address.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class j3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q01.b f70194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3 f70195e;

    public j3(o3 o3Var, q01.b bVar) {
        this.f70195e = o3Var;
        this.f70194d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$AddressesAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        HashMap map = new HashMap();
        o3 o3Var = this.f70195e;
        map.put("enter_scene_address", Integer.valueOf(o3Var.f70237g.f70135w));
        map.put("page_state", Integer.valueOf(o3Var.f70237g.f70137y ? 2 : 1));
        map.put("oper_enter_type", 1);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).qc(50135, "copy_address", map, 33328);
        WalletSelectAddrUI.K6(o3Var.f70237g, this.f70194d);
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$AddressesAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
