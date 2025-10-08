package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import wq4.uy6;

/* loaded from: classes7.dex */
public class n6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uy6 f94046d;

    /* renamed from: e */
    public final /* synthetic */ ExdeviceRankInfoUI f94047e;

    public n6(ExdeviceRankInfoUI exdeviceRankInfoUI, uy6 uy6Var) {
        this.f94047e = exdeviceRankInfoUI;
        this.f94046d = uy6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ew1.g gVar = ew1.g.f224358a;
        AppCompatActivity context = this.f94047e.getContext();
        uy6 uy6Var = this.f94046d;
        gVar.b(context, uy6Var.f412100d, uy6Var.f412101e, uy6Var.f412102f, uy6Var.f412103g);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
