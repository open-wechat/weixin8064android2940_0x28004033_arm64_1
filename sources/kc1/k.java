package kc1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final j f288342e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f288343f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f288344g;

    /* renamed from: h, reason: collision with root package name */
    public static final k f288345h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ k[] f288346i;

    /* renamed from: d, reason: collision with root package name */
    public final int f288347d;

    static {
        k kVar = new k("UNTRANSLATED", 0, 0);
        f288343f = kVar;
        k kVar2 = new k("TRANSLATED", 1, 1);
        f288344g = kVar2;
        k kVar3 = new k("HIDE_TRANSLATE_BUTTON", 2, 2);
        f288345h = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f288346i = kVarArr;
        wh5.b.a(kVarArr);
        f288342e = new j(null);
    }

    public k(String str, int i16, int i17) {
        this.f288347d = i17;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f288346i.clone();
    }
}
