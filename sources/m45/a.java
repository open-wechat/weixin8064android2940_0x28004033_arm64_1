package m45;

import di5.l;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public static final a f302603d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        o.g(it, "it");
        return Boolean.valueOf(((e) it.getValue()).f302609d instanceof h);
    }
}
