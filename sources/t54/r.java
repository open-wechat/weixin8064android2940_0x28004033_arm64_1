package t54;

import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class r {

    /* renamed from: a */
    public final String f361650a;

    /* renamed from: b */
    public final String f361651b;

    /* renamed from: c */
    public WeakReference f361652c;

    public r(Object subject, String key, String str) {
        kotlin.jvm.internal.o.g(subject, "subject");
        kotlin.jvm.internal.o.g(key, "key");
        this.f361650a = key;
        this.f361651b = str;
        this.f361652c = new WeakReference(subject);
        Map map = c0.f361612b;
        synchronized (map) {
        }
    }

    public final WeakReference a() {
        WeakReference weakReference = this.f361652c;
        if (weakReference != null) {
            return weakReference;
        }
        kotlin.jvm.internal.o.o("ref");
        throw null;
    }

    public abstract void b();

    public /* synthetic */ r(Object obj, String str, String str2, int i16, kotlin.jvm.internal.i iVar) {
        this(obj, str, (i16 & 4) != 0 ? "" : str2);
    }
}
