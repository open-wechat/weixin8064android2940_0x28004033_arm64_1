package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.input.d4;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final View f86047d;

    /* renamed from: e */
    public final TextView f86048e;

    /* renamed from: f */
    public final TextView f86049f;

    /* renamed from: g */
    public final View f86050g;

    /* renamed from: h */
    public final View f86051h;

    /* renamed from: i */
    public ge1.b f86052i;

    /* renamed from: m */
    public final /* synthetic */ c f86053m;

    public b(c cVar, View view) {
        this.f86053m = cVar;
        this.f86047d = view;
        this.f86048e = (TextView) view.findViewById(R.id.obc);
        this.f86049f = (TextView) view.findViewById(R.id.cgi);
        View viewFindViewById = view.findViewById(R.id.bys);
        this.f86050g = viewFindViewById;
        this.f86051h = view.findViewById(R.id.d0v);
        view.setBackgroundResource(R.drawable.auo);
        view.setOnClickListener(this);
        viewFindViewById.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e0 e0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillAdapter$AutoFillViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f86052i != null) {
            int id6 = view.getId();
            c cVar = this.f86053m;
            if (id6 == R.id.bys) {
                cVar.remove(this.f86052i);
                e0 e0Var2 = cVar.f86059f;
                if (e0Var2 != null) {
                    e0Var2.a(this.f86052i.f237690a, d0.DELETE);
                }
            } else if (view == this.f86047d && (e0Var = cVar.f86059f) != null) {
                ge1.b bVar = this.f86052i;
                if (bVar != null) {
                    e0Var.a(bVar.f237690a, d0.SELECT);
                }
                cVar.f86060g = true;
                k kVar = cVar.f86058e;
                if (kVar != null) {
                    ((d4) kVar.f86073a).getView().clearFocus();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillAdapter$AutoFillViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
