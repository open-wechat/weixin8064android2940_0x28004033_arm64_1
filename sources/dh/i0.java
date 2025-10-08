package dh;

import java.util.Map;

/* loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f211372d = new i0();

    public i0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return ((String) it.getValue()) + '(' + ((Number) it.getKey()).intValue() + ')';
    }
}
