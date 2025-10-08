package gr1;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a */
    public static final e f255482a = new e();

    /* renamed from: b */
    public static final SparseArray f255483b = new SparseArray();

    /* renamed from: c */
    public static final HashMap f255484c = new HashMap();

    /* renamed from: d */
    public static final SparseArray f255485d = new SparseArray();

    public final ql3.a a(int i16, boolean z16) {
        SparseArray sparseArray = f255483b;
        ql3.a aVar = (ql3.a) sparseArray.get(i16);
        if (!z16) {
            return aVar;
        }
        if (aVar == null) {
            try {
                aVar = (ql3.a) Class.forName("com.tencent.mm.autogen.mmdata.rpt.Struct" + i16).newInstance();
            } catch (Exception unused) {
                m2.e("MicroMsg.KVReportManager", "getInstance " + i16 + " error", null);
                aVar = null;
            }
            sparseArray.put(i16, aVar);
        }
        return aVar;
    }

    public final void b(int i16, String key, int i17) {
        o.g(key, "key");
        ql3.a aVarA = a(i16, true);
        if (aVarA == null) {
            return;
        }
        Object objF = aVarA.f(key);
        o.e(objF, "null cannot be cast to non-null type kotlin.Int");
        aVarA.j(key, Integer.valueOf(((Integer) objF).intValue() + i17));
    }

    public final void c(int i16, String key) {
        long jLongValue;
        o.g(key, "key");
        Long l16 = (Long) f255484c.remove(i16 + '-' + key);
        if (l16 == null) {
            l16 = -1L;
        }
        long jLongValue2 = l16.longValue();
        if (jLongValue2 <= 0) {
            m2.e("MicroMsg.KVReportManager", "report:" + i16 + " key:" + key + " error!", null);
            return;
        }
        ql3.a aVarA = a(i16, true);
        if (aVarA == null) {
            return;
        }
        Object objF = aVarA.f(key);
        if (objF instanceof Integer) {
            jLongValue = ((Number) objF).intValue();
        } else {
            o.e(objF, "null cannot be cast to non-null type kotlin.Long");
            jLongValue = ((Long) objF).longValue();
        }
        aVarA.j(key, Long.valueOf((System.currentTimeMillis() - jLongValue2) + jLongValue));
    }

    public final void d(int i16, String key) {
        o.g(key, "key");
        HashMap map = f255484c;
        if (map.containsKey(i16 + '-' + key)) {
            return;
        }
        map.put(i16 + '-' + key, Long.valueOf(System.currentTimeMillis()));
    }

    public final void e(int i16, String key, Object unique) {
        Object next;
        o.g(key, "key");
        o.g(unique, "unique");
        SparseArray sparseArray = f255485d;
        if (sparseArray.get(i16) == null) {
            sparseArray.put(i16, new HashSet());
        }
        HashSet hashSet = (HashSet) sparseArray.get(i16);
        if (hashSet == null) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (o.b(((h) next).f255489a, key)) {
                    break;
                }
            }
        }
        h hVar = (h) next;
        if (hVar == null) {
            hVar = new h(key, null, 2, null);
            hashSet.add(hVar);
        }
        hVar.f255490b.add(unique.toString());
        unique.toString();
        hVar.f255490b.size();
    }
}
