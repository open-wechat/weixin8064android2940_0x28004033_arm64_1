package a62;

import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1397a = new a();

    public final int a(f obj) {
        o.g(obj, "obj");
        int i16 = 0;
        for (Object obj2 : c0.d(j.class)) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            if (((Class) obj2).isInstance(obj)) {
                return i16;
            }
            i16 = i17;
        }
        return -1;
    }
}
