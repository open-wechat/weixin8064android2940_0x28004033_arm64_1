package lb0;

import eo.d0;

/* loaded from: classes10.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f297078a;

    public static void a() {
        if (f297078a) {
            return;
        }
        if (!com.tencent.mm.plugin.sight.base.i.f152664a) {
            d0.o("xffmpeg");
            com.tencent.mm.plugin.sight.base.i.f152664a = true;
        }
        p.class.getClassLoader();
        d0.n("voipComm");
        p.class.getClassLoader();
        d0.n("voipCodec");
        f297078a = true;
    }
}
