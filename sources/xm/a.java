package xm;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {
    public a(i iVar) {
    }

    public final int a(String prefixKey, int i16, int i17) {
        o.g(prefixKey, "prefixKey");
        return (prefixKey + '_' + i16 + '_' + i17).hashCode();
    }
}
