package md0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;

/* loaded from: classes11.dex */
public final class t {

    /* renamed from: f, reason: collision with root package name */
    public static final q f303922f = new q(null);

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f303923g = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public int f303926c;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f303924a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f303925b = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f303927d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public int f303928e = -1;

    public final r a() {
        Object objPrevious;
        r rVar;
        synchronized (this.f303924a) {
            ArrayList arrayList = this.f303924a;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (!((r) objPrevious).f303919d) {
                    break;
                }
            }
            rVar = (r) objPrevious;
        }
        return rVar;
    }
}
