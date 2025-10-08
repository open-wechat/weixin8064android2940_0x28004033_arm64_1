package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class j0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f193962a;

    public j0(k0 k0Var) {
        this.f193962a = k0Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = is4.a.D(context) ? LayoutInflater.from(context).inflate(R.layout.ck7, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ck6, viewGroup, false);
        this.f193962a.getClass();
        a0 a0Var = new a0(new c0(0));
        a0Var.f193898a = (ImageView) viewInflate.findViewById(R.id.a_4);
        a0Var.f193899b = (TextView) viewInflate.findViewById(R.id.odf);
        TextView textView = (TextView) viewInflate.findViewById(R.id.cut);
        a0Var.f193900c = textView;
        textView.setVisibility(8);
        a0Var.f193901d = (CheckBox) viewInflate.findViewById(R.id.mie);
        viewInflate.setEnabled(false);
        viewInflate.setTag(a0Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) {
        a0 a0Var = (a0) bVar;
        a0Var.f193899b.setText("");
        a0Var.f193901d.setVisibility(8);
    }
}
