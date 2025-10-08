package fl0;

import java.util.Map;

/* loaded from: classes.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final s4 f231180d = new s4();

    public s4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return ((String) it.getKey()) + '=' + ((Number) it.getValue()).intValue();
    }
}
