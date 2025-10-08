package uh1;

import android.content.Context;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(Context context) {
        o.g(context, "context");
        return u3.j.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }
}
