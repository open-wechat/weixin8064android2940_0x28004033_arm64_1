package e75;

import android.content.Context;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final e a(Context context, a receiver, l lVar) {
        o.g(context, "context");
        o.g(receiver, "receiver");
        e eVar = new e(context, receiver, null);
        if (lVar != null) {
            lVar.invoke(eVar);
        }
        return eVar;
    }
}
