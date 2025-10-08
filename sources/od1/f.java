package od1;

import java.util.TreeMap;

/* loaded from: classes8.dex */
public abstract class f implements e {

    /* renamed from: a, reason: collision with root package name */
    public final TreeMap f317965a = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    public String a(String str) {
        String str2 = (String) this.f317965a.get(str);
        return str2 == null ? "" : str2;
    }

    public void b(String str, String str2) {
        this.f317965a.put(str, str2);
    }
}
