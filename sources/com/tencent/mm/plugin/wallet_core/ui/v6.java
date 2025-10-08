package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.base.MaxListView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class v6 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoOldUI f170637d;

    public v6(WalletOrderInfoOldUI walletOrderInfoOldUI) {
        this.f170637d = walletOrderInfoOldUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f170637d.f170025n;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (Orders.Commodity) this.f170637d.f170025n.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        u6 u6Var;
        View viewInflate;
        WalletOrderInfoOldUI walletOrderInfoOldUI = this.f170637d;
        if (view == null) {
            viewInflate = View.inflate(walletOrderInfoOldUI, R.layout.d7l, null);
            u6Var = new u6(this);
            u6Var.f170603a = (TextView) viewInflate.findViewById(R.id.pdb);
            u6Var.f170607e = (TextView) viewInflate.findViewById(R.id.pdg);
            u6Var.f170606d = (TextView) viewInflate.findViewById(R.id.f43798pe3);
            u6Var.f170604b = (TextView) viewInflate.findViewById(R.id.pe8);
            TextView textView = (TextView) viewInflate.findViewById(R.id.pdv);
            u6Var.f170605c = textView;
            textView.getPaint().setFlags(16);
            u6Var.f170608f = (TextView) viewInflate.findViewById(R.id.pe9);
            u6Var.f170609g = (TextView) viewInflate.findViewById(R.id.pde);
            u6Var.f170610h = (TextView) viewInflate.findViewById(R.id.pda);
            u6Var.f170612j = (MaxListView) viewInflate.findViewById(R.id.pdx);
            u6Var.f170613k = viewInflate.findViewById(R.id.pdj);
            u6Var.f170611i = viewInflate.findViewById(R.id.f43796pe1);
            u6Var.f170615m = (TextView) viewInflate.findViewById(R.id.pea);
            u6Var.f170614l = (TextView) viewInflate.findViewById(R.id.peb);
            u6Var.f170616n = (TextView) viewInflate.findViewById(R.id.pec);
            u6Var.f170617o = (TextView) viewInflate.findViewById(R.id.ped);
            u6Var.f170619q = (ViewGroup) viewInflate.findViewById(R.id.f43800pe5);
            u6Var.f170620r = (CdnImageView) viewInflate.findViewById(R.id.o9y);
            u6Var.f170621s = (TextView) viewInflate.findViewById(R.id.o9u);
            u6Var.f170622t = (TextView) viewInflate.findViewById(R.id.o9z);
            u6Var.f170618p = viewInflate.findViewById(R.id.f43797pe2);
            viewInflate.setTag(u6Var);
        } else {
            u6Var = (u6) view.getTag();
            viewInflate = view;
        }
        Orders.Commodity commodity = (Orders.Commodity) walletOrderInfoOldUI.f170025n.get(i16);
        if (commodity != null && u6Var != null) {
            walletOrderInfoOldUI.A = commodity.f169684r;
            u6Var.f170604b.setText(com.tencent.mm.wallet_core.ui.r1.n(commodity.f169679m, commodity.f169686t));
            double d16 = commodity.f169680n;
            if (d16 < 0.0d || commodity.f169679m >= d16) {
                u6Var.f170605c.setVisibility(8);
            } else {
                u6Var.f170605c.setText(com.tencent.mm.wallet_core.ui.r1.n(d16, commodity.f169686t));
                u6Var.f170605c.setVisibility(0);
            }
            LinearLayout linearLayout = (LinearLayout) u6Var.f170613k;
            List list = commodity.A;
            linearLayout.removeAllViews();
            if (list != null) {
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.size() > 0) {
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        Orders.DiscountInfo discountInfo = (Orders.DiscountInfo) arrayList.get(i17);
                        TextView textView2 = new TextView(walletOrderInfoOldUI.getContext());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.bottomMargin = walletOrderInfoOldUI.getContext().getResources().getDimensionPixelOffset(R.dimen.f36380f);
                        textView2.setLayoutParams(layoutParams);
                        textView2.setTextAppearance(walletOrderInfoOldUI.getContext(), R.style.f49932md);
                        if (discountInfo.f169710d > 0.0d) {
                            textView2.setText(discountInfo.f169711e + com.tencent.mm.wallet_core.ui.r1.n(discountInfo.f169710d / 100.0d, walletOrderInfoOldUI.f170026o.f169649m));
                        } else {
                            textView2.setText(discountInfo.f169711e);
                        }
                        linearLayout.addView(textView2);
                        textView2.setTextColor(walletOrderInfoOldUI.getResources().getColor(R.color.a_s));
                    }
                }
            }
            if (linearLayout.getChildCount() > 0) {
                linearLayout.setVisibility(0);
            } else {
                linearLayout.setVisibility(8);
            }
            u6Var.f170603a.setText(nt0.w1.J() ? walletOrderInfoOldUI.getString(R.string.kso) : walletOrderInfoOldUI.getString(R.string.ksn));
            u6Var.f170606d.setText(commodity.f169676g);
            u6Var.f170607e.setText(commodity.f169677h);
            u6Var.f170607e.setTag(commodity.f169677h);
            TextView textView3 = u6Var.f170607e;
            View.OnLongClickListener onLongClickListener = walletOrderInfoOldUI.G;
            textView3.setOnLongClickListener(onLongClickListener);
            u6Var.f170607e.setBackgroundResource(R.drawable.ba9);
            u6Var.f170608f.setText(commodity.f169684r);
            u6Var.f170608f.setTag(commodity.f169684r);
            u6Var.f170608f.setOnLongClickListener(onLongClickListener);
            u6Var.f170608f.setBackgroundResource(R.drawable.ba9);
            u6Var.f170609g.setText(com.tencent.mm.wallet_core.ui.r1.p(commodity.f169683q));
            u6Var.f170610h.setText(commodity.f169685s);
            String str = commodity.B;
            if (u6Var.f170616n != null) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    u6Var.f170617o.setVisibility(8);
                    u6Var.f170616n.setVisibility(8);
                } else {
                    u6Var.f170616n.setText(str);
                    u6Var.f170616n.setVisibility(0);
                    u6Var.f170617o.setVisibility(0);
                }
            }
            String str2 = commodity.C;
            if (u6Var.f170615m != null) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    u6Var.f170614l.setVisibility(8);
                    u6Var.f170615m.setVisibility(8);
                } else {
                    u6Var.f170615m.setText(str2);
                    u6Var.f170615m.setVisibility(0);
                    u6Var.f170614l.setVisibility(0);
                }
            }
            if (((ArrayList) commodity.H).size() > 0) {
                Orders.Promotions promotions = (Orders.Promotions) ((ArrayList) commodity.H).get(0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13033, 1, promotions.f169746i, promotions.f169745h, promotions.f169743f, walletOrderInfoOldUI.A);
                y6 y6Var = new y6(walletOrderInfoOldUI, commodity.H);
                walletOrderInfoOldUI.f170035x = y6Var;
                u6Var.f170612j.setAdapter((ListAdapter) y6Var);
                u6Var.f170612j.setOnItemClickListener(new s6(this));
                walletOrderInfoOldUI.f170035x.notifyDataSetChanged();
                u6Var.f170612j.setVisibility(0);
                View view2 = u6Var.f170611i;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                u6Var.f170612j.setVisibility(8);
                u6Var.f170619q.setVisibility(8);
                View view3 = u6Var.f170611i;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Orders.RecommendTinyAppInfo recommendTinyAppInfo = commodity.D;
            if (recommendTinyAppInfo == null || com.tencent.mm.sdk.platformtools.x8.K0(recommendTinyAppInfo.f169764g)) {
                u6Var.f170619q.setVisibility(8);
                View view4 = u6Var.f170618p;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                u6Var.f170620r.setUrl(commodity.D.f169762e);
                u6Var.f170621s.setText(commodity.D.f169763f);
                u6Var.f170622t.setText(commodity.D.f169761d);
                u6Var.f170619q.setOnClickListener(new t6(this, commodity));
                View view5 = u6Var.f170618p;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return viewInflate;
    }
}
