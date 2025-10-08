package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h4 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f170270d;

    public h4(m4 m4Var) {
        this.f170270d = m4Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        rf4.m0 m0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletFavorDialog$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        j4 j4Var = this.f170270d.f170461i;
        rf4.o0 o0Var = j4Var.f170325g;
        if (i16 < o0Var.f345082c.size()) {
            rf4.m0 m0Var2 = ((rf4.n0) o0Var.f345082c.get(i16)).f345076b;
            rf4.m0 m0Var3 = rf4.m0.CHECKED;
            int i17 = 0;
            while (true) {
                int size = o0Var.f345082c.size();
                m0Var = rf4.m0.UNCHECKED;
                if (i17 >= size) {
                    break;
                }
                o0Var.b(i17, m0Var);
                i17++;
            }
            int iOrdinal = m0Var2.ordinal();
            if (iOrdinal == 1) {
                o0Var.b(i16, m0Var);
            } else if (iOrdinal == 2) {
                o0Var.b(i16, m0Var3);
            }
        }
        j4Var.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletFavorDialog$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
