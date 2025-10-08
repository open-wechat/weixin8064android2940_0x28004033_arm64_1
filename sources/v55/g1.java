package v55;

import java.util.ArrayDeque;

/* loaded from: classes8.dex */
public class g1 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public Object initialValue() {
        return new ArrayDeque(8);
    }
}
