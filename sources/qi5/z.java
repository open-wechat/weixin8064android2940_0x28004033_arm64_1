package qi5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class z {

    /* renamed from: e, reason: collision with root package name */
    public static final z f337573e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f337574f;

    /* renamed from: g, reason: collision with root package name */
    public static final z f337575g;

    /* renamed from: h, reason: collision with root package name */
    public static final z f337576h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ z[] f337577i;

    /* renamed from: d, reason: collision with root package name */
    public final sj5.g f337578d;

    static {
        z zVar = new z("UBYTEARRAY", 0, sj5.b.e("kotlin/UByteArray"));
        f337573e = zVar;
        z zVar2 = new z("USHORTARRAY", 1, sj5.b.e("kotlin/UShortArray"));
        f337574f = zVar2;
        z zVar3 = new z("UINTARRAY", 2, sj5.b.e("kotlin/UIntArray"));
        f337575g = zVar3;
        z zVar4 = new z("ULONGARRAY", 3, sj5.b.e("kotlin/ULongArray"));
        f337576h = zVar4;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4};
        f337577i = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16, sj5.b bVar) {
        sj5.g gVarJ = bVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "getShortClassName(...)");
        this.f337578d = gVarJ;
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f337577i.clone();
    }
}
