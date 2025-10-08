package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final Map f7277a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f7278b;

    public b(Map map) {
        this.f7278b = map;
        for (Map.Entry entry : map.entrySet()) {
            m mVar = (m) entry.getValue();
            List arrayList = (List) this.f7277a.get(mVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f7277a.put(mVar, arrayList);
            }
            arrayList.add((c) entry.getKey());
        }
    }

    public static void a(List list, y yVar, m mVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c cVar = (c) list.get(size);
                cVar.getClass();
                try {
                    int i16 = cVar.f7287a;
                    Method method = cVar.f7288b;
                    if (i16 == 0) {
                        method.invoke(obj, new Object[0]);
                    } else if (i16 == 1) {
                        method.invoke(obj, yVar);
                    } else if (i16 == 2) {
                        method.invoke(obj, yVar, mVar);
                    }
                } catch (IllegalAccessException e16) {
                    throw new RuntimeException(e16);
                } catch (InvocationTargetException e17) {
                    throw new RuntimeException("Failed to call observer method", e17.getCause());
                }
            }
        }
    }
}
