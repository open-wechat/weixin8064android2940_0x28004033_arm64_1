package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.R;
import nt0.y7;
import org.json.JSONException;

/* loaded from: classes.dex */
public class z3 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f135223a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a4 f135224b;

    public z3(a4 a4Var, ProgressDialog progressDialog) {
        this.f135224b = a4Var;
        this.f135223a = progressDialog;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) throws JSONException {
        ProgressDialog progressDialog = this.f135223a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().g0(str);
        }
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            z16 = false;
        } else {
            str = d3VarN.h1();
        }
        a4 a4Var = this.f135224b;
        if (!z16) {
            Context context = a4Var.f134998d;
            co.a.makeText(context, context.getString(R.string.fds, 3, -1), 0).show();
            a4Var.f135002h.f134947f.a("fail");
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        com.tencent.mm.modelavatar.g.f(str, 3);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.aa().j(str);
        a4Var.f135000f.putExtra("Contact_User", str);
        if (d3VarN.o2()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ",42");
            a4Var.f135000f.putExtra("Contact_Scene", 42);
        }
        a4Var.f135002h.y(a4Var.f134998d, a4Var.f135001g, a4Var.f135000f);
        a4Var.f135002h.f134947f.b();
    }
}
