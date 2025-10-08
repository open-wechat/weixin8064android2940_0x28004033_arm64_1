package ck1;

import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizEntranceListUI;
import com.tencent.mm.storage.d3;
import r53.i3;

/* loaded from: classes7.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s1 f24531d;

    public q1(s1 s1Var) {
        this.f24531d = s1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        s1 s1Var = this.f24531d;
        TextView textView = (TextView) s1Var.f24549f.findViewById(R.id.dh3);
        if (s1Var.f24549f.f88594f != null && textView != null) {
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(s1Var.f24549f.f88595g, true);
            if (d3VarN == null || !d3VarN.u2() || s1Var.f24549f.f88593e.getCount() <= 0) {
                s1Var.f24549f.f88594f.setVisibility(8);
                textView.setVisibility(0);
            } else {
                s1Var.f24549f.f88594f.setVisibility(0);
                textView.setVisibility(8);
                EnterpriseBizEntranceListUI enterpriseBizEntranceListUI = s1Var.f24549f;
                enterpriseBizEntranceListUI.f88594f.setAdapter((ListAdapter) enterpriseBizEntranceListUI.f88593e);
                EnterpriseBizEntranceListUI enterpriseBizEntranceListUI2 = s1Var.f24549f;
                enterpriseBizEntranceListUI2.f88594f.setOnItemClickListener(enterpriseBizEntranceListUI2.f88596h);
            }
        }
        s1Var.notifyDataSetChanged();
    }
}
