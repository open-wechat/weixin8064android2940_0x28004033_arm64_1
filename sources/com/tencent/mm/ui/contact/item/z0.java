package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;

/* loaded from: classes7.dex */
public class z0 implements c {

    /* renamed from: a */
    public final /* synthetic */ a1 f194026a;

    public z0(a1 a1Var) {
        this.f194026a = a1Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cka, viewGroup, false);
        y0 y0Var = (y0) this.f194026a.E;
        y0Var.f194023a = (TextView) viewInflate.findViewById(R.id.jrw);
        y0Var.f194024b = (ImageView) viewInflate.findViewById(R.id.jqn);
        viewInflate.setTag(y0Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) {
        y0 y0Var = (y0) bVar;
        a1 a1Var = (a1) dVar;
        Resources resources = context.getResources();
        if (this.f194026a.C) {
            e3.b(resources.getString(R.string.idk, resources.getString(a1Var.B)), y0Var.f194023a);
            y0Var.f194024b.setRotation(0.0f);
        } else {
            e3.b(resources.getString(R.string.idl), y0Var.f194023a);
            y0Var.f194024b.setRotation(180.0f);
        }
    }
}
