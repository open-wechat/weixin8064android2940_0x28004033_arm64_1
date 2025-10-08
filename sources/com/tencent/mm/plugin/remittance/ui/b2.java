package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class b2 implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a */
    public final /* synthetic */ d2 f148320a;

    public b2(d2 d2Var) {
        this.f148320a = d2Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = is4.a.D(context) ? LayoutInflater.from(context).inflate(R.layout.ck7, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ck6, viewGroup, false);
        d2 d2Var = this.f148320a;
        d2Var.getClass();
        c2 c2Var = new c2(d2Var);
        c2Var.f148336a = (TextView) viewInflate.findViewById(R.id.odf);
        ((TextView) viewInflate.findViewById(R.id.cut)).setVisibility(8);
        c2Var.f148337b = (CheckBox) viewInflate.findViewById(R.id.mie);
        viewInflate.setEnabled(false);
        viewInflate.setTag(c2Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b bVar, com.tencent.mm.ui.contact.item.d dVar, boolean z16, boolean z17) {
        c2 c2Var = (c2) bVar;
        c2Var.f148336a.setText("");
        c2Var.f148337b.setVisibility(8);
    }
}
