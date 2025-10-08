package kv0;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f294185a = new HashMap();

    public static void b(String str, a aVar) {
        nh5.a.d(null, str);
        nh5.a.d(null, aVar);
        HashMap map = f294185a;
        synchronized (map) {
            map.put(str.toLowerCase(), aVar);
        }
    }

    public abstract c a(Map map, i8 i8Var);
}
