package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class y implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f255078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f255079e;

    public y(p pVar, com.tencent.mm.modelbase.n1 n1Var) {
        this.f255079e = pVar;
        this.f255078d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f255078d);
        wn3.h hVar = this.f255079e.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }
}
