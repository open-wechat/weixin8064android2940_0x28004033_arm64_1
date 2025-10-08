package x64;

import di5.l;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f421142d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        o.g(it, "it");
        return ((Number) it.getKey()).intValue() + ":[" + it.getValue() + "] ";
    }
}
