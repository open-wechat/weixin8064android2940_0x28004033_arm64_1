package com.tencent.mm.plugin.remittance.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j5 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f148455d;

    public j5(RemittanceDetailUI remittanceDetailUI, TextView textView) {
        this.f148455d = textView;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI$45", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        TextView textView = this.f148455d;
        o55.r rVar = new o55.r(textView.getContext(), textView);
        rVar.f316747u = new g5(this);
        rVar.f316750x = new h5(this);
        rVar.L = new i5(this);
        rVar.n(0, 0);
        ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI$45", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
