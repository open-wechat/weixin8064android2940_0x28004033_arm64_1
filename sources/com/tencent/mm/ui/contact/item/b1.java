package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class b1 implements c {

    /* renamed from: a */
    public final /* synthetic */ d1 f193906a;

    public b1(d1 d1Var) {
        this.f193906a = d1Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ckb, viewGroup, false);
        c1 c1Var = this.f193906a.C;
        c1Var.f193908b = (TextView) viewInflate.findViewById(R.id.odf);
        c1Var.f193907a = viewInflate.findViewById(R.id.mjc);
        c1Var.f193909c = (ImageView) viewInflate.findViewById(R.id.mk7);
        viewInflate.setTag(c1Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) {
        c1 c1Var = (c1) bVar;
        c1Var.f193908b.setText(R.string.ifn);
        if (z17) {
            c1Var.f193909c.setVisibility(0);
        } else {
            c1Var.f193909c.setVisibility(8);
        }
        c1Var.f193907a.setBackgroundResource(R.drawable.q6);
    }
}
