package br4;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.e4;
import rg0.j1;

/* loaded from: classes9.dex */
public final class h implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f17533d;

    public h(p pVar) {
        this.f17533d = pVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        s1 s1VarD = j1.d();
        p pVar = this.f17533d;
        s1VarD.s(281, pVar.f17546a);
        j1.d().s(282, pVar.f17547b);
        pVar.f17546a = null;
        pVar.f17547b = null;
        e4 e4Var = pVar.f17549d;
        if (e4Var != null) {
            if (e4Var != null) {
                e4Var.d();
            }
            pVar.f17549d = null;
        }
        ProgressDialog progressDialog = pVar.f17551f;
        if (progressDialog == null || progressDialog == null) {
            return;
        }
        progressDialog.dismiss();
    }
}
