package b52;

import android.view.View;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import y42.l0;

/* loaded from: classes2.dex */
public final class i implements k {

    /* renamed from: d */
    public final ConcurrentHashMap f12670d = new ConcurrentHashMap();

    @Override // b52.k
    public void c(s0 holder, View jumpView, l0 infoEx, boolean z16, di5.a aVar) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
    }

    @Override // b52.k
    public void d(s0 holder, View jumpView, l0 infoEx, boolean z16, di5.a aVar) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
    }

    public final void e(int i16, h observer) {
        o.g(observer, "observer");
        this.f12670d.put(Integer.valueOf(i16), observer);
        m2.j("FeedJumperObserverWrapper", "[addObserver] key:" + i16 + " observer:" + observer.hashCode() + " observerWrapper:" + hashCode(), null);
    }
}
