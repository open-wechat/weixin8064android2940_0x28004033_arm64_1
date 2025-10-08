package vj4;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j f383521d = new j();

    public j() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = String.format("%.8f", Arrays.copyOf(new Object[]{Float.valueOf(((Number) obj).floatValue())}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
