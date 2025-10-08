package gi;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public enum c {
    /* JADX INFO: Fake field, exist only in values array */
    OBJECT(2, 0),
    /* JADX INFO: Fake field, exist only in values array */
    BOOLEAN(4, 1),
    /* JADX INFO: Fake field, exist only in values array */
    CHAR(5, 2),
    /* JADX INFO: Fake field, exist only in values array */
    FLOAT(6, 4),
    /* JADX INFO: Fake field, exist only in values array */
    DOUBLE(7, 8),
    /* JADX INFO: Fake field, exist only in values array */
    BYTE(8, 1),
    /* JADX INFO: Fake field, exist only in values array */
    SHORT(9, 2),
    /* JADX INFO: Fake field, exist only in values array */
    INT(10, 4),
    /* JADX INFO: Fake field, exist only in values array */
    LONG(11, 8);


    /* renamed from: f, reason: collision with root package name */
    public static final Map f247232f = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final int f247234d;

    /* renamed from: e, reason: collision with root package name */
    public final int f247235e;

    static {
        for (c cVar : values()) {
            ((HashMap) f247232f).put(Integer.valueOf(cVar.f247234d), cVar);
        }
    }

    c(int i16, int i17) {
        this.f247234d = i16;
        this.f247235e = i17;
    }

    public static c a(int i16) {
        return (c) ((HashMap) f247232f).get(Integer.valueOf(i16));
    }
}
