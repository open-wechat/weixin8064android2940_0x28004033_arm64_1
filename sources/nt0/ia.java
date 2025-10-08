package nt0;

import java.util.Map;

/* loaded from: classes.dex */
public final class ia extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final ia f314267d = new ia();

    public ia() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return ((String) it.getKey()) + "->" + ((String) it.getValue());
    }
}
