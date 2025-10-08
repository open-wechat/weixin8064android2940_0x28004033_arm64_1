package com.tencent.mm.plugin.luckymoney.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.ListViewInScrollView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class p6 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyMyRecordUI f138667d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(LuckyMoneyMyRecordUI luckyMoneyMyRecordUI) {
        super(false);
        this.f138667d = luckyMoneyMyRecordUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        i13.k.f266230a.a(16);
        LuckyMoneyMyRecordUI luckyMoneyMyRecordUI = this.f138667d;
        if (luckyMoneyMyRecordUI.I == null) {
            luckyMoneyMyRecordUI.getClass();
            View viewInflate = LayoutInflater.from(luckyMoneyMyRecordUI).inflate(R.layout.bvb, (ViewGroup) null);
            ListViewInScrollView listViewInScrollView = (ListViewInScrollView) viewInflate.findViewById(R.id.j7h);
            t6 t6Var = new t6(luckyMoneyMyRecordUI);
            List list = luckyMoneyMyRecordUI.F;
            if (list == null) {
                t6Var.f138825d = new ArrayList();
            } else {
                t6Var.f138825d = list;
            }
            t6Var.notifyDataSetChanged();
            t6Var.f138826e = 0;
            listViewInScrollView.setAdapter((ListAdapter) t6Var);
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198315a = c05.b.a(luckyMoneyMyRecordUI).getString(R.string.gnm);
            aVar.L = viewInflate;
            aVar.G = null;
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(luckyMoneyMyRecordUI, R.style.f50314wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            luckyMoneyMyRecordUI.I = g0Var;
            listViewInScrollView.setOnItemClickListener(new q6(luckyMoneyMyRecordUI, t6Var));
            luckyMoneyMyRecordUI.I = luckyMoneyMyRecordUI.I;
        }
        luckyMoneyMyRecordUI.I.show();
    }
}
