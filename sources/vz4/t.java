package vz4;

import android.content.DialogInterface;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class t implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i8 f387758d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387759e;

    public t(i8 i8Var, nx4.c cVar) {
        this.f387758d = i8Var;
        this.f387759e = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        i8 i8Var = this.f387758d;
        if (i8Var.n2()) {
            com.tencent.mm.pluginsdk.model.app.t0.z(i8Var);
            this.f387759e.H(true);
        }
    }
}
