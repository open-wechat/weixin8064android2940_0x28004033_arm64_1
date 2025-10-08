package je;

import android.util.ArrayMap;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class k implements r11.f {

    /* renamed from: d */
    public final String f279558d;

    /* renamed from: e */
    public final ArrayMap f279559e;

    /* renamed from: f */
    public final oh5.g f279560f;

    /* renamed from: g */
    public di5.a f279561g;

    public k(String appId) {
        o.g(appId, "appId");
        this.f279558d = appId;
        this.f279559e = new ArrayMap(((ph5.b) h.f279555a).d());
        this.f279560f = oh5.h.a(new j(this));
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        di5.a aVar;
        if ((str == null || str.length() == 0) || !o.b(str, this.f279558d) || bVar == null || (aVar = (di5.a) this.f279559e.get(bVar)) == null) {
            return;
        }
        aVar.invoke();
    }

    public final void b(di5.a callback) {
        o.g(callback, "callback");
        this.f279559e.put(r11.b.BACKGROUND, callback);
    }

    public final void c(di5.a callback) {
        o.g(callback, "callback");
        this.f279559e.put(r11.b.DESTROYED, callback);
    }
}
