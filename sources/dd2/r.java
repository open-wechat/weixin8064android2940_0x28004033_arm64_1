package dd2;

import gl.m4;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class r implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((m4) obj).field_timeStamp), Long.valueOf(((m4) obj2).field_timeStamp));
    }
}
