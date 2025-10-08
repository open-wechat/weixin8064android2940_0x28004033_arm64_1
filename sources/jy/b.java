package jy;

import gf5.g6;
import gf5.x5;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f284618a;

    /* renamed from: b, reason: collision with root package name */
    public final a f284619b;

    public b(String name) {
        o.g(name, "name");
        this.f284618a = name;
        this.f284619b = new a(this);
    }

    public abstract boolean a(np.a aVar, x5 x5Var);

    public abstract void b(np.a aVar, x5 x5Var, c cVar);

    public abstract void c(np.a aVar, x5 x5Var, g6 g6Var, c cVar);
}
