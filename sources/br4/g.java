package br4;

import android.app.ProgressDialog;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import rg0.j1;

/* loaded from: classes9.dex */
public final class g implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f17532d;

    public g(p pVar) {
        this.f17532d = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        s1 s1VarD = j1.d();
        p pVar = this.f17532d;
        s1VarD.s(281, pVar.f17546a);
        j1.d().s(282, pVar.f17547b);
        pVar.f17546a = null;
        pVar.f17547b = null;
        e4 e4Var = pVar.f17550e;
        if (e4Var != null) {
            e4Var.d();
        }
        ProgressDialog progressDialog = pVar.f17551f;
        if (progressDialog != null && progressDialog != null) {
            progressDialog.cancel();
        }
        pVar.c();
        return false;
    }
}
