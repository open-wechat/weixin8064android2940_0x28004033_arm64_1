package th5;

import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public static final c f364633d = new c();

    public c() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String acc = (String) obj;
        i element = (i) obj2;
        o.g(acc, "acc");
        o.g(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }
}
