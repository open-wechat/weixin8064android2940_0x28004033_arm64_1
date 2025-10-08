package ub;

import java.util.HashMap;
import java.util.Map;
import tb.h0;

/* loaded from: classes11.dex */
public enum q {
    OBJECT(2, 0),
    /* JADX INFO: Fake field, exist only in values array */
    BOOLEAN(4, 1),
    CHAR(5, 2),
    /* JADX INFO: Fake field, exist only in values array */
    FLOAT(6, 4),
    /* JADX INFO: Fake field, exist only in values array */
    DOUBLE(7, 8),
    BYTE(8, 1),
    /* JADX INFO: Fake field, exist only in values array */
    SHORT(9, 2),
    /* JADX INFO: Fake field, exist only in values array */
    INT(10, 4),
    /* JADX INFO: Fake field, exist only in values array */
    LONG(11, 8);


    /* renamed from: i */
    public static final Map f371766i;

    /* renamed from: d */
    public final int f371768d;

    /* renamed from: e */
    public final int f371769e;

    /* renamed from: EF1 */
    q BOOLEAN;

    /* renamed from: EF6 */
    q FLOAT;

    /* renamed from: EF8 */
    q DOUBLE;

    /* renamed from: EF64 */
    q SHORT;

    /* renamed from: EF73 */
    q INT;

    /* renamed from: EF82 */
    q LONG;

    static {
        int i16 = h0.f362920a;
        f371766i = new HashMap();
        for (q qVar : values()) {
            ((HashMap) f371766i).put(Integer.valueOf(qVar.f371768d), qVar);
        }
    }

    q(int i16, int i17) {
        this.f371768d = i16;
        this.f371769e = i17;
    }

    public static q a(int i16) {
        return (q) ((HashMap) f371766i).get(Integer.valueOf(i16));
    }
}
