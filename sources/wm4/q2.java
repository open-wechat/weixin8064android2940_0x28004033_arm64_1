package wm4;

import java.util.Map;
import wq4.xu6;

/* loaded from: classes.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final q2 f393904d = new q2();

    public q2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return "\t" + ((String) it.getKey()) + ':' + ((xu6) it.getValue()).f414655f;
    }
}
