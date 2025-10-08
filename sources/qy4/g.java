package qy4;

import com.tencent.mm.storage.i8;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class g implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((i8) obj).W1()), Long.valueOf(((i8) obj2).W1()));
    }
}
