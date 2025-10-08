package av;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes6.dex */
public final class r extends bv4.w {

    /* renamed from: e, reason: collision with root package name */
    public static volatile r f9471e;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f9472d = new ConcurrentHashMap();

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        m2.j("BrsLivePlayHelperService", "BrsLivePlayHelperService initialized", null);
        synchronized (r.class) {
            if (f9471e == null) {
                f9471e = this;
            }
        }
        if (a3.q()) {
            m2.j("BrsLivePlayHelperService", "Initializing on main process", null);
        }
    }
}
