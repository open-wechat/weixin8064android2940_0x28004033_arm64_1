package kc;

import com.tencent.kinda.framework.app.KindaShakeCheckingManager;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final p f288306c = new p(null);

    /* renamed from: d, reason: collision with root package name */
    public static q f288307d;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f288308a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final String f288309b = "lite_app_module_shake_impl_session_id_";

    public final KindaShakeCheckingManager a(ic.d callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        String str = this.f288309b + callback.f269224a;
        HashMap map = this.f288308a;
        if (!map.containsKey(str)) {
            map.put(str, new KindaShakeCheckingManager());
        }
        Object obj = map.get(str);
        kotlin.jvm.internal.o.d(obj);
        return (KindaShakeCheckingManager) obj;
    }
}
