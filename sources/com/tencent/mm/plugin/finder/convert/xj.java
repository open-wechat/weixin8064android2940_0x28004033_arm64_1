package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class xj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yj f99258d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f99259e;

    public xj(yj yjVar, c75.s0 s0Var) {
        this.f99258d = yjVar;
        this.f99259e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jz jzVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderHistoryDividerConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f99259e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int adapterPosition = s0Var.getAdapterPosition();
        this.f99258d.getClass();
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Hb(2, 2, adapterPosition, jzVar.J3());
        }
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a((MMActivity) context).a(FinderHomeUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        Bundle bundle = new Bundle();
        bundle.putInt("Source", 4);
        ((FinderHomeUIC) c1VarA).Q3(4, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderHistoryDividerConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
