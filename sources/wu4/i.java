package wu4;

import com.tencent.mm.storage.b9;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class i implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparator f417541d;

    public i(Comparator comparator) {
        this.f417541d = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f417541d.compare(obj, obj2);
        return iCompare != 0 ? iCompare : rh5.a.b(Long.valueOf(((b9) obj2).f183286e), Long.valueOf(((b9) obj).f183286e));
    }
}
