package gd1;

import com.tencent.mm.vfs.r6;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class w implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f237589d;

    public w(Map map) {
        this.f237589d = map;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Map map = this.f237589d;
        Object obj3 = map.get((r6) obj);
        kotlin.jvm.internal.o.d(obj3);
        long jLongValue = ((Number) obj3).longValue();
        Object obj4 = map.get((r6) obj2);
        kotlin.jvm.internal.o.d(obj4);
        return (int) (jLongValue - ((Number) obj4).longValue());
    }
}
