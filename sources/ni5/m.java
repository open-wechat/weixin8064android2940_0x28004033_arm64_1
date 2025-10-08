package ni5;

import java.lang.reflect.Method;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final class m implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(((Method) obj).getName(), ((Method) obj2).getName());
    }
}
