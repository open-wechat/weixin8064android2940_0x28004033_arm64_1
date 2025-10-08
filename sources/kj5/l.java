package kj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f290756d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f290757e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l[] f290758f;

    static {
        l lVar = new l("READ_ONLY", 0);
        f290756d = lVar;
        l lVar2 = new l("MUTABLE", 1);
        f290757e = lVar2;
        l[] lVarArr = {lVar, lVar2};
        f290758f = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f290758f.clone();
    }
}
