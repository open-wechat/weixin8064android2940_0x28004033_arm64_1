package com.tencent.mm.ui.contact.item;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class c0 extends a {
    public CharSequence B;
    public int C;
    public final b0 D;
    public final a0 E;

    public c0(int i16) {
        super(4, i16);
        this.C = 0;
        this.D = new b0(this);
        this.E = new a0(this);
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, b bVar) {
        if (this.C == 0 || this.B == null) {
            if (this.A == null) {
                this.f193895x = "";
                this.f193896y = "";
                return;
            }
            String strAa = ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).aa(this.A);
            this.f193895x = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, strAa, is4.a.h(context, R.dimen.f36708ia));
            this.f193896y = this.A.h1();
        }
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public c b() {
        return this.D;
    }
}
