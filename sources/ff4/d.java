package ff4;

import android.content.Context;
import android.content.DialogInterface;
import wq4.bq3;

/* loaded from: classes10.dex */
public final class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f228720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bq3 f228721e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ df4.b f228722f;

    public d(Context context, bq3 bq3Var, df4.b bVar) {
        this.f228720d = context;
        this.f228721e = bq3Var;
        this.f228722f = bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        h.a(this.f228720d, this.f228721e.f395827f, this.f228722f);
    }
}
