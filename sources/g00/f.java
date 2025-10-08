package g00;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class f extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f f234493d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WeakReference it = (WeakReference) obj;
        o.g(it, "it");
        return Boolean.valueOf(it.get() == null);
    }
}
