package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class w implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f255064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f255065e;

    public w(p pVar, com.tencent.mm.modelbase.n1 n1Var) {
        this.f255065e = pVar;
        this.f255064d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f255064d);
        wn3.h hVar = this.f255065e.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }
}
