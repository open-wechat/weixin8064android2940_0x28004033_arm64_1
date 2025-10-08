package ps4;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f330571a = new HashMap();

    public static void a(int i16, Object obj) {
        m2.j("MicroMsg.SandBoxCore", "regLifeCycle, id=" + i16 + ", class=%s", obj.getClass().getName());
        Map map = f330571a;
        ((HashMap) map).put(Integer.valueOf(i16), Boolean.TRUE);
        m2.j("MicroMsg.SandBoxCore", "regLifeCycle, map size=" + ((HashMap) map).size(), null);
    }

    public static void b(int i16, Object obj) {
        m2.j("MicroMsg.SandBoxCore", "unregLifeCycle, id=" + i16 + ", class=%s", obj.getClass().getName());
        Map map = f330571a;
        ((HashMap) map).remove(Integer.valueOf(i16));
        m2.j("MicroMsg.SandBoxCore", "unregLifeCycle, map size=" + ((HashMap) map).size(), null);
        if (((HashMap) map).size() == 0) {
            int iMyPid = Process.myPid();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iMyPid));
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/sandbox/SandBoxCore", "unregLifeCycle", "(ILjava/lang/Object;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj2, "com/tencent/mm/sandbox/SandBoxCore", "unregLifeCycle", "(ILjava/lang/Object;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            m2.s("MicroMsg.SandBoxCore", "Sandbox exit Now.", null);
            m2.c();
        }
    }
}
