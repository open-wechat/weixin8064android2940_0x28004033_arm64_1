package com.tencent.mm.plugin.address.ui;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.LinkedList;
import tw4.t4;

/* loaded from: classes10.dex */
public class y2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public q01.b f70275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f70276e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WalletSelectAddrUI f70277f;

    public y2(WalletSelectAddrUI walletSelectAddrUI, int i16) {
        this.f70277f = walletSelectAddrUI;
        this.f70276e = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        synchronized (this.f70277f.f70129q) {
            if (this.f70276e < ((LinkedList) this.f70277f.f70120e).size()) {
                this.f70275d = (q01.b) ((LinkedList) this.f70277f.f70120e).get(this.f70276e);
                int itemId = menuItem.getItemId();
                if (itemId == 1) {
                    this.f70277f.L6(this.f70275d.f332028d, 2);
                } else if (itemId == 2) {
                    HashMap map = new HashMap();
                    map.put("enter_scene_address", Integer.valueOf(this.f70277f.f70135w));
                    map.put("page_state", Integer.valueOf(this.f70277f.f70137y ? 2 : 1));
                    map.put("oper_enter_type", 2);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).qc(50135, "copy_address", map, 33328);
                    WalletSelectAddrUI.K6(this.f70277f, this.f70275d);
                } else if (itemId == 3) {
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f70277f.getContext(), 1, true);
                    i1Var.f198461i = new w2(this);
                    i1Var.f198469q = new x2(this);
                    i1Var.q(this.f70277f.getString(R.string.htg), 17, 0);
                    i1Var.u();
                }
            }
        }
    }
}
