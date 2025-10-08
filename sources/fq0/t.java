package fq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f232792d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f232793e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ t[] f232794f;

    static {
        t tVar = new t("APPEAR", 0);
        f232792d = tVar;
        t tVar2 = new t("DISAPPEAR", 1);
        f232793e = tVar2;
        t[] tVarArr = {tVar, tVar2};
        f232794f = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f232794f.clone();
    }
}
