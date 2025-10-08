package vj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: f, reason: collision with root package name */
    public static final a f383557f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f383558g;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f383559d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f383560e;

    static {
        a aVar = new a("NO_ARGUMENTS", 0, false, false, 3, null);
        f383557f = aVar;
        a[] aVarArr = {aVar, new a("UNLESS_EMPTY", 1, true, false, 2, null), new a("ALWAYS_PARENTHESIZED", 2, true, true)};
        f383558g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, boolean z16, boolean z17) {
        this.f383559d = z16;
        this.f383560e = z17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f383558g.clone();
    }

    public /* synthetic */ a(String str, int i16, boolean z16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i17 & 1) != 0 ? false : z16, (i17 & 2) != 0 ? false : z17);
    }
}
