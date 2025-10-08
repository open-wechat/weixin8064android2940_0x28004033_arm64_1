package nx;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f314988d = new t0();

    public t0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iC = ph5.b1.c(0);
        if (iC < 16) {
            iC = 16;
        }
        return new LinkedHashMap(iC);
    }
}
