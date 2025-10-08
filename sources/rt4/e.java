package rt4;

import kotlin.jvm.internal.q;
import oh5.g;
import oh5.n;

/* loaded from: classes10.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public static final e f349566d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public final Object invoke() {
        try {
            g gVar = f.f349567a;
            Class cls = (Class) ((n) f.f349567a).getValue();
            if (cls != null) {
                return cls.newInstance();
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
