package ck1;

import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactPlainListUI;
import com.tencent.mm.storage.d3;
import r53.i3;

/* loaded from: classes7.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f1 f24445d;

    public c1(f1 f1Var) {
        this.f24445d = f1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f1 f1Var = this.f24445d;
        f1Var.q();
        TextView textView = (TextView) f1Var.f24468q.findViewById(R.id.dh3);
        if (f1Var.f24468q.f88587f != null && textView != null) {
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(f1Var.f24468q.f88589h, true);
            if (d3VarN == null || !d3VarN.u2() || f1Var.f24468q.f88586e.getCount() <= 0) {
                f1Var.f24468q.f88587f.setVisibility(8);
                textView.setVisibility(0);
            } else {
                f1Var.f24468q.f88587f.setVisibility(0);
                textView.setVisibility(8);
                EnterpriseBizContactPlainListUI enterpriseBizContactPlainListUI = f1Var.f24468q;
                enterpriseBizContactPlainListUI.f88587f.setAdapter((ListAdapter) enterpriseBizContactPlainListUI.f88586e);
                EnterpriseBizContactPlainListUI enterpriseBizContactPlainListUI2 = f1Var.f24468q;
                enterpriseBizContactPlainListUI2.f88587f.setOnItemClickListener(enterpriseBizContactPlainListUI2.f88591m);
            }
        }
        f1Var.notifyDataSetChanged();
    }
}
