package hi5;

import java.util.Random;

/* loaded from: classes6.dex */
public final class b extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public Object initialValue() {
        return new Random();
    }
}
