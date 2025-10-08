package vi;

import java.util.Map;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final x f381945d = new x();

    public x() {
        super(2);
    }

    public final int a(Map getInt, String key) {
        kotlin.jvm.internal.o.g(getInt, "$this$getInt");
        kotlin.jvm.internal.o.g(key, "key");
        String str = (String) getInt.get(key);
        if (str != null) {
            return Integer.parseInt(str);
        }
        return -1;
    }

    @Override // di5.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(a((Map) obj, (String) obj2));
    }
}
