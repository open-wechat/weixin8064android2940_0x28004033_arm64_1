package com.tencent.mm.plugin.wallet_core.ui;

import android.widget.BaseAdapter;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class y6 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f170778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoOldUI f170779e;

    public y6(WalletOrderInfoOldUI walletOrderInfoOldUI, List list) {
        int i16;
        this.f170779e = walletOrderInfoOldUI;
        this.f170778d = null;
        this.f170778d = new ArrayList();
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            Orders.Promotions promotions = (Orders.Promotions) list.get(i17);
            if (promotions != null && (!com.tencent.mm.sdk.platformtools.x8.K0(promotions.f169746i) || (i16 = promotions.f169750p) == 2 || i16 == 1)) {
                this.f170778d.add((Orders.Promotions) list.get(i17));
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f170778d;
        if (list != null) {
            return ((ArrayList) list).size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (Orders.Promotions) ((ArrayList) this.f170778d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x02c9  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r17, android.view.View r18, android.view.ViewGroup r19) {
        /*
            Method dump skipped, instructions count: 960
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.y6.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
