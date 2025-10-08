package kl0;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class b0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f291250d = new b0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Map.Entry entry = (Map.Entry) obj;
        Map.Entry entry2 = (Map.Entry) obj2;
        kotlin.jvm.internal.o.g(entry, "<name for destructuring parameter 0>");
        kotlin.jvm.internal.o.g(entry2, "<name for destructuring parameter 1>");
        return -kotlin.jvm.internal.o.i(((Number) entry.getValue()).intValue(), ((Number) entry2.getValue()).intValue());
    }
}
