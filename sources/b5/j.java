package b5;

import android.util.SparseBooleanArray;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final g f12530e = new d();

    /* renamed from: a, reason: collision with root package name */
    public final List f12531a;

    /* renamed from: d, reason: collision with root package name */
    public final i f12534d;

    /* renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f12533c = new SparseBooleanArray();

    /* renamed from: b, reason: collision with root package name */
    public final Map f12532b = new t0.b();

    public j(List list, List list2) {
        this.f12531a = list;
        int size = list.size();
        int i16 = Integer.MIN_VALUE;
        i iVar = null;
        for (int i17 = 0; i17 < size; i17++) {
            i iVar2 = (i) list.get(i17);
            int i18 = iVar2.f12525e;
            if (i18 > i16) {
                iVar = iVar2;
                i16 = i18;
            }
        }
        this.f12534d = iVar;
    }
}
