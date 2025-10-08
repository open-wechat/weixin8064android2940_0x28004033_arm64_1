package com.tencent.mm.ui.tools;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.tencent.mm.ui.ad;

/* loaded from: classes10.dex */
public class q5 extends jb {

    /* renamed from: q */
    public final LayoutInflater f197363q;

    /* renamed from: r */
    public p5 f197364r;

    /* renamed from: s */
    public boolean f197365s;

    /* renamed from: t */
    public final tw4.g4 f197366t;

    /* renamed from: u */
    public tw4.o4 f197367u;

    /* renamed from: v */
    public tw4.t4 f197368v;

    public q5(Context context) {
        super(context);
        this.f197365s = true;
        this.f197363q = ad.b(context);
        this.f197366t = new tw4.g4(context);
    }

    @Override // com.tencent.mm.ui.tools.jb
    public BaseAdapter b() {
        if (this.f197364r == null) {
            this.f197364r = new p5(this, null);
        }
        return this.f197364r;
    }

    @Override // com.tencent.mm.ui.tools.jb
    public boolean d() throws Resources.NotFoundException {
        tw4.o4 o4Var = this.f197367u;
        tw4.g4 g4Var = this.f197366t;
        if (o4Var != null) {
            o4Var.onCreateMMMenu(g4Var);
        }
        CharSequence charSequence = g4Var.f367633e;
        this.f197365s = charSequence != null && charSequence.length() > 0;
        super.d();
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        boolean z16 = this.f197365s;
        if (z16 && i16 == 0) {
            return;
        }
        if (z16) {
            i16--;
        }
        tw4.t4 t4Var = this.f197368v;
        if (t4Var != null) {
            t4Var.onMMMenuItemSelected(this.f197366t.getItem(i16), i16);
        }
        a();
    }
}
