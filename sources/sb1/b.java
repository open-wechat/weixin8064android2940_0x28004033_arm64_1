package sb1;

import java.util.HashMap;
import java.util.Map;
import s.e;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f354414a = new HashMap();

    public static void a(int i16) {
        Map map = f354414a;
        if (((HashMap) map).containsKey(Integer.valueOf(i16))) {
            e.a(((HashMap) map).get(Integer.valueOf(i16)));
        }
    }
}
