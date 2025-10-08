package i32;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import sf2.g4;
import sf2.j5;

/* loaded from: classes2.dex */
public final class h extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f266597d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j5 it = (j5) obj;
        o.g(it, "it");
        return Boolean.valueOf(it instanceof g4);
    }
}
