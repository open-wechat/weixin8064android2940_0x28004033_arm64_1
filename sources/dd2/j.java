package dd2;

import gl.dd;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class j implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((dd) obj2).field_createTime), Integer.valueOf(((dd) obj).field_createTime));
    }
}
