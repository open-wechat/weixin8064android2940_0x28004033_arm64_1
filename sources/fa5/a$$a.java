package fa5;

import android.content.Context;
import android.net.ConnectivityManager;
import defpackage.h;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final /* synthetic */ class a$$a implements di5.a {
    @Override // di5.a
    public final Object invoke() {
        Context context = h.f257181a;
        o.d(context);
        Object systemService = context.getSystemService("connectivity");
        o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager) systemService;
    }
}
