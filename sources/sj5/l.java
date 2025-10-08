package sj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f356909d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f356910e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f356911f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f356912g;

    static {
        l lVar = new l("BEGINNING", 0);
        f356909d = lVar;
        l lVar2 = new l("MIDDLE", 1);
        f356910e = lVar2;
        l lVar3 = new l("AFTER_DOT", 2);
        f356911f = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f356912g = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f356912g.clone();
    }
}
