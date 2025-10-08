package nq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f313305d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f313306e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f313307f;

    static {
        a aVar = new a("Undo", 0);
        f313305d = aVar;
        a aVar2 = new a("Redo", 1);
        f313306e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f313307f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f313307f.clone();
    }
}
