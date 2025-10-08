package com.tencent.mm.plugin.address.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class e3 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectAddrUI f70169d;

    public e3(WalletSelectAddrUI walletSelectAddrUI) {
        this.f70169d = walletSelectAddrUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        int headerViewsCount = i16 - this.f70169d.f70125m.getHeaderViewsCount();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectAddrUI", "select pos " + headerViewsCount, null);
        synchronized (this.f70169d.f70129q) {
            if (headerViewsCount < ((LinkedList) this.f70169d.f70120e).size()) {
                WalletSelectAddrUI walletSelectAddrUI = this.f70169d;
                walletSelectAddrUI.f70123h = (q01.b) ((LinkedList) walletSelectAddrUI.f70120e).get(headerViewsCount);
                WalletSelectAddrUI walletSelectAddrUI2 = this.f70169d;
                if (walletSelectAddrUI2.f70134v) {
                    Intent intent = new Intent();
                    q01.b bVar = this.f70169d.f70123h;
                    if (bVar != null) {
                        try {
                            intent.putExtra("launch_from_select_addr", bVar.toByteArray());
                        } catch (IOException e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletSelectAddrUI", "isLaunchFromSelectAddr error:" + e16.getMessage(), null);
                        }
                    }
                    this.f70169d.setResult(-1, intent);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectAddrUI", "[setResult] OK, selected address!", null);
                    this.f70169d.finish();
                } else if (walletSelectAddrUI2.f70131s || walletSelectAddrUI2.f70133u || walletSelectAddrUI2.f70123h == null || walletSelectAddrUI2.f70122g) {
                    q01.b bVar2 = walletSelectAddrUI2.f70123h;
                    if (bVar2 != null && (i17 = bVar2.f332028d) != 0) {
                        this.f70169d.f70126n.b(new o01.q(i17), true);
                    }
                } else {
                    HashMap map = new HashMap();
                    map.put("enter_scene_address", Integer.valueOf(this.f70169d.f70135w));
                    map.put("page_state", Integer.valueOf(this.f70169d.f70137y ? 2 : 1));
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("select_address", "view_clk", map, 33328);
                    WalletSelectAddrUI walletSelectAddrUI3 = this.f70169d;
                    walletSelectAddrUI3.L6(walletSelectAddrUI3.f70123h.f332028d, 1);
                }
            }
        }
        this.f70169d.f70124i.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
