package w;

import android.content.Context;
import kb5.b;
import kb5.c;
import kb5.d;
import s.n;

/* loaded from: classes11.dex */
public final class a implements c {
    public d a(Class cls, Context context) {
        if (cls == null) {
            throw new IllegalArgumentException("klass".concat(" can not be null"));
        }
        if (context != null) {
            return n.class.equals(cls) ? new nb5.c(context) : new kb5.a((b) c.f288281a);
        }
        throw new IllegalArgumentException("context".concat(" can not be null"));
    }
}
