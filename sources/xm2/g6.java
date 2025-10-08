package xm2;

import com.tencent.mars.mm.ConnectRecord;
import java.util.Comparator;

/* loaded from: classes9.dex */
public final class g6 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((ConnectRecord) obj).beginTimestampMs), Long.valueOf(((ConnectRecord) obj2).beginTimestampMs));
    }
}
