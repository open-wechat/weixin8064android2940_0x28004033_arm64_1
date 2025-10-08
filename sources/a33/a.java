package a33;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f908e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f909f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f910g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f911h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ a[] f912i;

    /* renamed from: d, reason: collision with root package name */
    public final int f913d;

    static {
        a aVar = new a("Success", 0, 0);
        f908e = aVar;
        a aVar2 = new a("PhysicalPathEmpty", 1, 1);
        f909f = aVar2;
        a aVar3 = new a("ScriptEmpty", 2, 2);
        f910g = aVar3;
        a aVar4 = new a("InjectError", 3, 3);
        a aVar5 = new a("FsError", 4, 4);
        f911h = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        f912i = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f913d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f912i.clone();
    }
}
