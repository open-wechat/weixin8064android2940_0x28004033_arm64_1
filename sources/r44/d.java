package r44;

import java.util.Comparator;

/* loaded from: classes4.dex */
public final class d implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((b64.f) obj2).field_CreateTime), Integer.valueOf(((b64.f) obj).field_CreateTime));
    }
}
