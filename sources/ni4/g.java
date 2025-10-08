package ni4;

import java.util.Comparator;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes.dex */
public final class g implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final g f311615d = new g();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return o.i(((Number) ((l) obj2).f319907d).intValue(), ((Number) ((l) obj).f319907d).intValue());
    }
}
