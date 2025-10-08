package g05;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f234759a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f234760b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final b f234761c;

    static {
        oh5.h.a(a.f234758d);
        f234761c = new b();
    }

    public static final ArrayList a(e eVar) {
        ArrayList arrayList;
        eVar.getClass();
        ArrayList arrayList2 = f234760b;
        synchronized (arrayList2) {
            arrayList = arrayList2.isEmpty() ^ true ? new ArrayList(arrayList2) : null;
        }
        return arrayList;
    }
}
