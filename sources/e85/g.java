package e85;

import android.os.HandlerThread;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public static final g f219809d = new g();

    public g() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("MTRHandlerThreadDispatcher-");
        int i16 = h.f219810h;
        h.f219810h = i16 + 1;
        sb6.append(i16);
        String name = sb6.toString();
        o.g(name, "name");
        m85.b bVar = m85.a.f303587a;
        if (bVar == null) {
            o.o("impl");
            throw null;
        }
        HandlerThread handlerThreadA = bVar.a(name, -16);
        handlerThreadA.start();
        n85.c.f309425a.i("MicroMsg.MTR.MTRHandlerThreadDispatcher", "worker thread start", new Object[0]);
        return handlerThreadA;
    }
}
