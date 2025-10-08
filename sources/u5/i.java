package u5;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes11.dex */
public class i implements i5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f369948a;

    public i(Context context) {
        this.f369948a = context;
    }

    @Override // i5.e
    public i5.f a(i5.d dVar) {
        String str = dVar.f266966b;
        i5.c cVar = dVar.f266967c;
        if (cVar == null) {
            throw new IllegalArgumentException("Must set a callback to create the configuration.");
        }
        Context context = this.f369948a;
        if (context == null) {
            throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        i5.d dVar2 = new i5.d(context, str, cVar, true);
        boolean z16 = dVar2.f266968d;
        return new j5.f(dVar2.f266965a, dVar2.f266966b, dVar2.f266967c, z16);
    }
}
