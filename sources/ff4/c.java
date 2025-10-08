package ff4;

import android.content.Context;
import android.content.DialogInterface;
import wq4.bq3;

/* loaded from: classes10.dex */
public final class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f228717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bq3 f228718e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ df4.b f228719f;

    public c(Context context, bq3 bq3Var, df4.b bVar) {
        this.f228717d = context;
        this.f228718e = bq3Var;
        this.f228719f = bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        h.a(this.f228717d, this.f228718e.f395826e, this.f228719f);
    }
}
