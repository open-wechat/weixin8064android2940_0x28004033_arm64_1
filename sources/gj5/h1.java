package gj5;

import java.lang.reflect.Modifier;

/* loaded from: classes14.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h1 f247625d = new h1();

    public h1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jj5.p it = (jj5.p) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(Modifier.isStatic(((zi5.f0) it).c().getModifiers()));
    }
}
