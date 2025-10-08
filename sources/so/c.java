package so;

import com.tencent.mm.sdk.platformtools.z;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class c extends q implements p {

    /* renamed from: d */
    public static final c f357637d = new c();

    public c() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zb.c type = (zb.c) obj;
        String name = (String) obj2;
        o.g(type, "type");
        o.g(name, "name");
        oh5.g gVar = g.f357641a;
        String str = z.f182616a;
        if (type == zb.c.f443232d) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(name);
            Object obj3 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj3, arrayList.toArray(), "com/tencent/mm/cso/CsoStartup", "originLoadByName", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            System.loadLibrary((String) arrayList.get(0));
            ie0.a.f(obj3, "com/tencent/mm/cso/CsoStartup", "originLoadByName", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        }
        return Boolean.FALSE;
    }
}
