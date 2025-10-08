package br4;

import android.app.ProgressDialog;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelsimple.w0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import rg0.j1;

/* loaded from: classes.dex */
public final class n implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f17542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f17543e;

    public n(w0 w0Var, p pVar) {
        this.f17542d = w0Var;
        this.f17543e = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        j1.d().d(this.f17542d);
        s1 s1VarD = j1.d();
        p pVar = this.f17543e;
        s1VarD.s(255, pVar.f17548c);
        pVar.f17548c = null;
        e4 e4Var = pVar.f17549d;
        if (e4Var != null) {
            if (e4Var != null) {
                e4Var.d();
            }
            pVar.f17549d = null;
        }
        ProgressDialog progressDialog = pVar.f17551f;
        if (progressDialog != null && progressDialog != null) {
            progressDialog.cancel();
        }
        p.a(pVar);
        return false;
    }
}
