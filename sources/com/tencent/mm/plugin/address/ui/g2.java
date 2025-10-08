package com.tencent.mm.plugin.address.ui;

import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70179d;

    public g2(WalletAddAddressUI walletAddAddressUI) {
        this.f70179d = walletAddAddressUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletAddAddressUI walletAddAddressUI = this.f70179d;
        LinearLayout linearLayout = walletAddAddressUI.f70106s;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("addrCaptureContainer");
            throw null;
        }
        linearLayout.setVisibility(8);
        if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this.f70179d, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 64, null, null)) {
            ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String[] strArr = new String[2];
        AddrItemView addrItemView = walletAddAddressUI.f70113z;
        if (addrItemView == null) {
            kotlin.jvm.internal.o.o("addrRegion");
            throw null;
        }
        strArr[0] = addrItemView.getText();
        AddrItemView addrItemView2 = walletAddAddressUI.A;
        if (addrItemView2 == null) {
            kotlin.jvm.internal.o.o("addrDetailed");
            throw null;
        }
        strArr[1] = addrItemView2.getText();
        List listI = ph5.c0.i(strArr);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listI) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String strE0 = ph5.n0.e0(arrayList2, "", null, null, 0, null, null, 62, null);
        Intent intent = new Intent();
        intent.putExtra("wallet_address", strE0);
        intent.putExtra("map_view_type", 8);
        intent.putExtra("type_tag", -1);
        intent.putExtra("key_geo_coder_four_level", true);
        oq4.l.n(walletAddAddressUI, oa.b.LOCATION, ".ui.RedirectUI", intent, 2);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("region_select_map", "view_clk", walletAddAddressUI.f70100m, 33328);
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
