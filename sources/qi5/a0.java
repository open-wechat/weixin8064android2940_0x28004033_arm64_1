package qi5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class a0 {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a0[] f337478g;

    /* renamed from: d, reason: collision with root package name */
    public final sj5.b f337479d;

    /* renamed from: e, reason: collision with root package name */
    public final sj5.g f337480e;

    /* renamed from: f, reason: collision with root package name */
    public final sj5.b f337481f;

    static {
        a0[] a0VarArr = {new a0("UBYTE", 0, sj5.b.e("kotlin/UByte")), new a0("USHORT", 1, sj5.b.e("kotlin/UShort")), new a0("UINT", 2, sj5.b.e("kotlin/UInt")), new a0("ULONG", 3, sj5.b.e("kotlin/ULong"))};
        f337478g = a0VarArr;
        wh5.b.a(a0VarArr);
    }

    public a0(String str, int i16, sj5.b bVar) {
        this.f337479d = bVar;
        sj5.g gVarJ = bVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "getShortClassName(...)");
        this.f337480e = gVarJ;
        this.f337481f = new sj5.b(bVar.h(), sj5.g.k(gVarJ.h() + "Array"));
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f337478g.clone();
    }
}
