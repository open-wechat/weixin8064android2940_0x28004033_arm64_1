package vj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class la {

    /* renamed from: d, reason: collision with root package name */
    public static final la f383175d;

    /* renamed from: e, reason: collision with root package name */
    public static final la f383176e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ la[] f383177f;

    static {
        la laVar = new la("Append", 0);
        f383175d = laVar;
        la laVar2 = new la("Replace", 1);
        f383176e = laVar2;
        la[] laVarArr = {laVar, laVar2};
        f383177f = laVarArr;
        wh5.b.a(laVarArr);
    }

    public la(String str, int i16) {
    }

    public static la valueOf(String str) {
        return (la) Enum.valueOf(la.class, str);
    }

    public static la[] values() {
        return (la[]) f383177f.clone();
    }
}
