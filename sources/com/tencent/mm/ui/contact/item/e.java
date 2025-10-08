package com.tencent.mm.ui.contact.item;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import r53.i3;

/* loaded from: classes7.dex */
public class e extends c0 {
    public boolean F;
    public int G;
    public String H;

    public e(int i16) {
        super(i16);
        this.G = 0;
    }

    @Override // com.tencent.mm.ui.contact.item.c0, com.tencent.mm.ui.contact.item.d
    public void a(Context context, b bVar) {
        String str;
        int i16 = this.G;
        if (i16 != 0 && (str = this.H) != null) {
            this.C = i16;
            this.B = str;
            return;
        }
        d3 d3VarN = this.A;
        if (!this.F) {
            rg0.j1.i();
            d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f193896y, true);
            f(d3VarN);
            this.F = true;
        }
        if (d3VarN == null) {
            this.f193895x = "";
            return;
        }
        this.f193895x = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).aa(d3VarN), is4.a.h(context, R.dimen.f36708ia));
        this.f193896y = d3VarN.h1();
    }
}
