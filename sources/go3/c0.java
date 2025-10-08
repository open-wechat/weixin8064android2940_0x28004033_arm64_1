package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class c0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s44.t0 f254848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f254849e;

    public c0(p pVar, s44.t0 t0Var) {
        this.f254849e = pVar;
        this.f254848d = t0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f254848d.cancel();
        wn3.h hVar = this.f254849e.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }
}
