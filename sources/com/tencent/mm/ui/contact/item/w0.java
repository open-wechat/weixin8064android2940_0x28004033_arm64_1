package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;

/* loaded from: classes7.dex */
public class w0 implements c {

    /* renamed from: a */
    public final /* synthetic */ x0 f194017a;

    public w0(x0 x0Var) {
        this.f194017a = x0Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ck_, viewGroup, false);
        v0 v0Var = (v0) this.f194017a.D;
        v0Var.f194014a = (TextView) viewInflate.findViewById(R.id.hcv);
        viewInflate.setTag(v0Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) {
        e3.a(this.f194017a.B, ((v0) bVar).f194014a);
    }
}
