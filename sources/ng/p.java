package ng;

import android.content.Context;

/* loaded from: classes8.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final r a(Context context, y yVar) {
        int iOrdinal = yVar.ordinal();
        if (iOrdinal == 0) {
            return new j(context);
        }
        if (iOrdinal == 1) {
            return new k(context);
        }
        throw new Exception("invalid viewType");
    }
}
