package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.f96;

/* loaded from: classes7.dex */
public abstract class i1 implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f139629d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f139630e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f139631f;

    public i1(MallIndexUI mallIndexUI, Context context, View view) {
        this.f139629d = context;
        a(view);
    }

    public abstract void a(View view);

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        if (z16) {
            this.f139630e.setVisibility(0);
            return true;
        }
        this.f139630e.setVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        if (!z16) {
            this.f139631f.setVisibility(8);
            return true;
        }
        this.f139631f.setVisibility(0);
        String string = f96Var.f398894d + "";
        if (f96Var.f398894d > 99) {
            string = this.f139629d.getString(R.string.f49068jo3);
        }
        this.f139631f.setText(string);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        if (!z16) {
            this.f139631f.setVisibility(8);
            return true;
        }
        this.f139631f.setVisibility(0);
        this.f139631f.setText(this.f139629d.getString(R.string.f46472wv));
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
