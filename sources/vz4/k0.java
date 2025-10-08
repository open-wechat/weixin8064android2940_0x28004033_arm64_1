package vz4;

import android.content.DialogInterface;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class k0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i8 f387690d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387691e;

    public k0(i8 i8Var, nx4.c cVar) {
        this.f387690d = i8Var;
        this.f387691e = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        com.tencent.mm.pluginsdk.model.app.t0.z(this.f387690d);
        this.f387691e.H(true);
    }
}
