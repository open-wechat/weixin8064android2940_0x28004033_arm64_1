package im0;

import java.util.List;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f270853a = new e();

    public final double a(int i16, int i17, List list) {
        return 2 * (((Number) list.get(i16)).longValue() - ((Number) list.get(i17)).longValue());
    }

    public final double b(int i16, int i17, List list, List list2) {
        return (((Number) list.get(i16)).longValue() + (((Number) list2.get(i16)).longValue() * ((Number) list2.get(i16)).longValue())) - (((Number) list.get(i17)).longValue() + (((Number) list2.get(i17)).longValue() * ((Number) list2.get(i17)).longValue()));
    }
}
