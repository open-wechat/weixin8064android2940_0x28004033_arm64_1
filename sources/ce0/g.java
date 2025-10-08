package ce0;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes13.dex */
public enum g {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public WeakReference f23164d = null;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f23165e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public boolean f23166f = false;

    /* renamed from: g, reason: collision with root package name */
    public de5.b f23167g = null;

    /* renamed from: h, reason: collision with root package name */
    public final Object f23168h = new Object();

    g() {
    }

    public void h() {
        synchronized (this.f23168h) {
            if (this.f23166f) {
                de5.b bVar = this.f23167g;
                if (bVar != null) {
                    bVar.b();
                }
                this.f23166f = false;
                HashMap map = this.f23165e;
                if (map != null) {
                    map.clear();
                }
            }
        }
    }
}
