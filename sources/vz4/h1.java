package vz4;

import android.content.DialogInterface;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f387670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f387671e;

    public h1(i8 i8Var, nx4.c cVar) {
        this.f387670d = i8Var;
        this.f387671e = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        com.tencent.mm.pluginsdk.model.app.t0.z(this.f387670d);
        this.f387671e.H(true);
    }
}
