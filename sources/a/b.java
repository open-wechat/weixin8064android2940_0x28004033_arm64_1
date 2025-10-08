package a;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.r4;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import sj.c;
import sj.e;

/* loaded from: classes11.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static volatile b f16h;

    /* renamed from: a, reason: collision with root package name */
    public boolean f17a;

    /* renamed from: b, reason: collision with root package name */
    public final dh5.a f18b = new dh5.a();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f19c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public boolean f20d = false;

    /* renamed from: e, reason: collision with root package name */
    public sj.b f21e;

    /* renamed from: f, reason: collision with root package name */
    public c f22f;

    /* renamed from: g, reason: collision with root package name */
    public e f23g;

    public static b c() {
        if (f16h == null) {
            synchronized (b.class) {
                if (f16h == null) {
                    f16h = new b();
                }
            }
        }
        return f16h;
    }

    public final Activity a() {
        WeakReference weakReference;
        dh5.a aVar = this.f18b;
        aVar.d();
        try {
            weakReference = (WeakReference) aVar.f211596d.get(r0.size() - 1);
        } catch (IndexOutOfBoundsException unused) {
        }
        Object obj = weakReference != null ? weakReference.get() : null;
        return (Activity) obj;
    }

    public final String b() {
        return this.f21e != null ? r4.H("mmkv_id_amoeba_default").getString("amoeba_distinct_id", "") : "";
    }
}
