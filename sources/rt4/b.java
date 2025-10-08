package rt4;

import kotlin.jvm.internal.q;
import oh5.n;

/* loaded from: classes6.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public static final b f349561d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public final Object invoke() {
        try {
            c cVar = c.f349562a;
            Class cls = (Class) ((n) c.f349563b).getValue();
            if (cls != null) {
                return cls.newInstance();
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
