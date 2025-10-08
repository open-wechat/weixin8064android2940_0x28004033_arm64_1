package si5;

import kotlin.jvm.internal.i0;
import ph5.n0;
import wi5.x0;

/* loaded from: classes14.dex */
public final class o extends qi5.o {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f356721h = {i0.e(new kotlin.jvm.internal.a0(i0.a(o.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};

    /* renamed from: f, reason: collision with root package name */
    public di5.a f356722f;

    /* renamed from: g, reason: collision with root package name */
    public final jk5.x f356723g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(jk5.c0 storageManager, j kind) {
        super(storageManager);
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(kind, "kind");
        this.f356723g = ((jk5.u) storageManager).b(new m(this, storageManager));
        int iOrdinal = kind.ordinal();
        if (iOrdinal == 1) {
            d(false);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            d(true);
        }
    }

    public final b0 M() {
        return (b0) jk5.b0.a(this.f356723g, this, f356721h[0]);
    }

    @Override // qi5.o
    public vi5.b e() {
        return M();
    }

    @Override // qi5.o
    public Iterable m() {
        Iterable iterableM = super.m();
        kotlin.jvm.internal.o.f(iterableM, "getClassDescriptorFactories(...)");
        jk5.c0 c0Var = this.f337502d;
        if (c0Var == null) {
            qi5.o.a(6);
            throw null;
        }
        x0 x0VarL = l();
        kotlin.jvm.internal.o.f(x0VarL, "getBuiltInsModule(...)");
        return n0.q0(iterableM, new i(c0Var, x0VarL, null, 4, null));
    }

    @Override // qi5.o
    public vi5.f q() {
        return M();
    }
}
