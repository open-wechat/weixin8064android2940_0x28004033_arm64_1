package b94;

import java.util.Objects;

/* loaded from: classes15.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f13531a = new x();

    /* renamed from: b, reason: collision with root package name */
    public static volatile t f13532b;

    public static final t a() {
        t oVar;
        t tVar = f13532b;
        if (tVar == null) {
            synchronized (f13531a) {
                oVar = f13532b;
                if (oVar == null) {
                    oVar = new h74.o();
                    f13532b = oVar;
                }
            }
            tVar = oVar;
        }
        Objects.toString(f13532b);
        return tVar;
    }
}
