package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class v implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f255054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f255055e;

    public v(p pVar, com.tencent.mm.modelbase.n1 n1Var) {
        this.f255055e = pVar;
        this.f255054d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f255054d);
        wn3.h hVar = this.f255055e.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }
}
