package qf;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum c {
    /* JADX INFO: Fake field, exist only in values array */
    None(0),
    JPEGs(1);


    /* renamed from: f, reason: collision with root package name */
    public static final Map f336394f = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final int f336396d;

    static {
        for (c cVar : values()) {
            ((HashMap) f336394f).put(Integer.valueOf(cVar.f336396d), cVar);
        }
    }

    c(int i16) {
        this.f336396d = i16;
    }
}
