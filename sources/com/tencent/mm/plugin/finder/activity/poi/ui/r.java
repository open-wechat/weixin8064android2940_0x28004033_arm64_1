package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class r implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f96185d;

    /* renamed from: e */
    public final /* synthetic */ FinderPoiLbsListUI f96186e;

    public r(ArrayList arrayList, FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96185d = arrayList;
        this.f96186e = finderPoiLbsListUI;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (i16 == 0) {
            return;
        }
        Object obj = this.f96185d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        l22.e eVar = (l22.e) obj;
        if (eVar.f295305e == 4) {
            return;
        }
        FinderPoiLbsListUI finderPoiLbsListUI = this.f96186e;
        finderPoiLbsListUI.f96116v = eVar;
        finderPoiLbsListUI.f96117w = Integer.valueOf(i16);
        ImageView imageView = (ImageView) holder.n(R.id.qvk);
        if (imageView != null) {
            Integer num = finderPoiLbsListUI.f96117w;
            imageView.setVisibility((num != null && num.intValue() == i16) ? 0 : 8);
        }
        adapter.notifyDataSetChanged();
        WeButton weButton = finderPoiLbsListUI.B;
        if (weButton != null) {
            weButton.setEnabled(true);
        }
        if (1 == eVar.f295305e && eVar.f295304d.getInteger(5) == 1 && finderPoiLbsListUI.U6()) {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            AppCompatActivity context = finderPoiLbsListUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.Ih(context, eVar, new q(finderPoiLbsListUI, eVar));
        }
    }
}
