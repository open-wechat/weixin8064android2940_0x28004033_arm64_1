package com.tencent.mm.wallet_core.model;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public abstract class h1 extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public boolean f200547m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f200548n = true;

    /* renamed from: o, reason: collision with root package name */
    public Context f200549o;

    /* renamed from: p, reason: collision with root package name */
    public Dialog f200550p;

    @Override // com.tencent.mm.modelbase.i
    public void g(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        Dialog dialog = this.f200550p;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f200550p.dismiss();
        this.f200550p = null;
        this.f200549o = null;
    }

    @Override // com.tencent.mm.modelbase.i
    public synchronized ma5.g j() {
        Context context;
        com.tencent.mm.modelbase.o oVar = this.f66557f;
        if (oVar != null) {
            com.tencent.mm.wallet_core.ui.b0.g(oVar.f66623d);
        }
        if (this.f200547m && (context = this.f200549o) != null && this.f200550p == null) {
            this.f200550p = tw4.e1.N(context, null, 3, R.style.f49779i6, context.getString(R.string.ggc), true, this.f200548n, new g1(this));
        }
        return super.j();
    }

    @Override // com.tencent.mm.modelbase.i
    public void k(com.tencent.mm.modelbase.o oVar) {
        if (oVar.getNewDNSBusinessType() == 0) {
            oVar.setNewDNSBusinessType(2);
        }
        super.k(oVar);
    }
}
