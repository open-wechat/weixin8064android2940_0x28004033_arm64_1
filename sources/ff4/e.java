package ff4;

import android.content.Context;
import android.content.DialogInterface;
import wq4.bq3;

/* loaded from: classes10.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f228723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bq3 f228724e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ df4.b f228725f;

    public e(Context context, bq3 bq3Var, df4.b bVar) {
        this.f228723d = context;
        this.f228724e = bq3Var;
        this.f228725f = bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        h.a(this.f228723d, this.f228724e.f395826e, this.f228725f);
    }
}
