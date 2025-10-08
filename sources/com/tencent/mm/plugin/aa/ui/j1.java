package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public class j1 extends com.tencent.mm.ui.contact.item.a {
    public final i1 B;
    public final g1 C;

    static {
        Pattern.compile(",");
    }

    public j1(int i16) {
        super(2, i16);
        this.B = new i1(this);
        this.C = new g1(this);
    }

    public static boolean g(j1 j1Var, j1 j1Var2) {
        j1Var.getClass();
        return com.tencent.mm.storage.d3.d4(j1Var2.f193896y) || (Boolean.valueOf(j1Var2.f193923n).booleanValue() && nt0.w1.s().equals(j1Var2.f193896y)) || !Boolean.valueOf(j1Var2.f193924o).booleanValue();
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, com.tencent.mm.ui.contact.item.b bVar) {
        String strD;
        com.tencent.mm.storage.d3 d3Var = this.A;
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactDataItem", "filling dataItem Occur Error Contact is null, position=%d", Integer.valueOf(this.f193911b));
            return;
        }
        this.f193896y = d3Var.h1();
        if (x8.K0(this.f193926q)) {
            strD = ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).aa(this.A);
        } else {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String strH1 = this.A.h1();
            String str = this.f193926q;
            ((o53.a) u0Var).getClass();
            strD = nt0.x1.d(strH1, str);
        }
        if (nt0.w1.s().equals(this.f193896y)) {
            strD = strD + context.getString(R.string.f45724ao);
        }
        this.f193895x = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, strD, is4.a.h(context, R.dimen.f36708ia));
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public com.tencent.mm.ui.contact.item.c b() {
        return this.B;
    }
}
