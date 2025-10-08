package xp4;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e9;
import wq4.uj5;

/* loaded from: classes7.dex */
public class m implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f426053d;

    public m(o oVar) {
        this.f426053d = oVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        o oVar = this.f426053d;
        ProgressDialog progressDialog = oVar.f426072p;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (oVar.f426074r != null) {
            rg0.j1.i();
            rg0.j1.n().f345592b.s(106, oVar.f426074r);
        }
        if (oVar.f426072p == null && !oVar.f426080x) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "has cancel the loading dialog", null);
            oVar.b(0);
            return;
        }
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "searchContact onSceneEnd, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
            oVar.b(-1);
            return;
        }
        Context context = oVar.f426063d;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "searchContact, context is null, msghandler has already been detached!", null);
            oVar.b(-1);
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "searchContact, context isFinishing", null);
            oVar.b(-1);
            return;
        }
        uj5 uj5VarK = ((p53.q1) n1Var).K();
        String strG = yy0.j1.g(uj5VarK.f411670d);
        if (x8.K0(strG)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "searchContact, user is null", null);
            Context context2 = oVar.f426063d;
            tw4.e1.T(context2, context2.getResources().getString(R.string.las), 1);
            oVar.b(-1);
            return;
        }
        String str2 = oVar.f426076t;
        if (str2 == null || !str2.equals(strG)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AddContactDialog", "user not the same, %s, %s", oVar.f426076t, strG);
        }
        rg0.j1.i();
        oVar.f426075s = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strG, true);
        com.tencent.mm.storage.d3 d3Var = oVar.f426075s;
        if (d3Var == null || ((int) d3Var.f61774x2) == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContactDialog", "searchContact, no contact with username = " + strG + ", try get by alias", null);
            rg0.j1.i();
            oVar.f426075s = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().g0(strG);
            com.tencent.mm.storage.d3 d3Var2 = oVar.f426075s;
            if (d3Var2 == null || ((int) d3Var2.f61774x2) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContactDialog", "searchContact, no contact with alias, new Contact", null);
                oVar.f426075s = new com.tencent.mm.storage.d3(strG);
                oVar.f426075s.u1(uj5VarK.f411683t);
                oVar.f426075s.U1(yy0.j1.g(uj5VarK.f411671e));
                oVar.f426075s.W1(yy0.j1.g(uj5VarK.f411672f));
                oVar.f426075s.X1(yy0.j1.g(uj5VarK.f411673g));
                oVar.f426075s.g3(uj5VarK.f411674h);
                oVar.f426075s.d3(e9.q(uj5VarK.A, uj5VarK.f411676m, uj5VarK.f411677n));
                oVar.f426075s.h3(uj5VarK.f411678o);
                oVar.f426075s.e2(uj5VarK.f411680q);
                oVar.f426075s.o3(uj5VarK.f411681r);
                oVar.f426075s.f2(uj5VarK.f411685v);
                oVar.f426075s.g2(uj5VarK.f411684u);
                oVar.f426075s.p3(uj5VarK.f411682s);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContactDialog", "searchContact, contact in db, %s", strG);
        }
        oVar.g(oVar.f426075s);
    }
}
