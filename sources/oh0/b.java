package oh0;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f319496a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f319497b;

    public final void a() {
        if (f319497b) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("live_karaoke");
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/live/ap/karaoke/MMKaraoke", "loadKaraokeSo", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mm/live/ap/karaoke/MMKaraoke", "loadKaraokeSo", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            f319497b = true;
        } catch (Throwable th6) {
            m2.j("MMKaraoke", "load error", th6);
        }
    }
}
