package bd0;

import java.util.ArrayDeque;

/* loaded from: classes8.dex */
public class t1 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public Object initialValue() {
        return new ArrayDeque(8);
    }
}
