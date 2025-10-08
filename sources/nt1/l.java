package nt1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f314599d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f314600e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l[] f314601f;

    static {
        l lVar = new l("EMOJI", 0);
        f314599d = lVar;
        l lVar2 = new l("WORD", 1);
        f314600e = lVar2;
        l[] lVarArr = {lVar, lVar2};
        f314601f = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f314601f.clone();
    }
}
