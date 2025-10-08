package fb;

import com.luggage.trace.Event;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final e f227657d = new e();

    public e() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Event it = (Event) obj;
        o.g(it, "it");
        return it.toString();
    }
}
