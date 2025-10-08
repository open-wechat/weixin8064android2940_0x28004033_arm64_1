package wv4;

import di5.l;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public static final c f417636d = new c();

    public c() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        o.g(it, "it");
        return ((String) it.getKey()) + " -> " + it.getValue();
    }
}
