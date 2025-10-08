package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134416d;

    public k4(IPCallShareCouponCardUI iPCallShareCouponCardUI) {
        this.f134416d = iPCallShareCouponCardUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallShareCouponCardUI iPCallShareCouponCardUI = this.f134416d;
        zy2.d dVar = iPCallShareCouponCardUI.f134211u;
        dVar.d();
        dVar.f448204b = iPCallShareCouponCardUI.E;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 19L, 1L, true);
        if (iPCallShareCouponCardUI.C != null) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) iPCallShareCouponCardUI.getContext(), 0, true);
            i1Var.q(iPCallShareCouponCardUI.getString(R.string.g6e), 17, 0);
            i1Var.f198461i = new l4(iPCallShareCouponCardUI);
            i1Var.f198469q = new m4(iPCallShareCouponCardUI);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
