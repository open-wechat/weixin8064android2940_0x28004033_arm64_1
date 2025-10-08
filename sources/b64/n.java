package b64;

import java.util.Comparator;

/* loaded from: classes4.dex */
public final class n implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((f) obj2).field_CreateTime), Integer.valueOf(((f) obj).field_CreateTime));
    }
}
