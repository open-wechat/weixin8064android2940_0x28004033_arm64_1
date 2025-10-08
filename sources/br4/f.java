package br4;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.e4;
import rg0.j1;

/* loaded from: classes9.dex */
public final class f implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p90.i f17530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f17531e;

    public f(p90.i iVar, p pVar) {
        this.f17530d = iVar;
        this.f17531e = pVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        s1 s1VarD = j1.d();
        Object obj = this.f17530d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
        s1VarD.d((n1) obj);
        s1 s1VarD2 = j1.d();
        p pVar = this.f17531e;
        s1VarD2.s(281, pVar.f17546a);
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
