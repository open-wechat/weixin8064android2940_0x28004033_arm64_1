package vj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class z9 {

    /* renamed from: d, reason: collision with root package name */
    public static final z9 f383339d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ z9[] f383340e;

    static {
        z9 z9Var = new z9("Music", 0);
        f383339d = z9Var;
        z9[] z9VarArr = {z9Var, new z9("Audio", 1)};
        f383340e = z9VarArr;
        wh5.b.a(z9VarArr);
    }

    public z9(String str, int i16) {
    }

    public static z9 valueOf(String str) {
        return (z9) Enum.valueOf(z9.class, str);
    }

    public static z9[] values() {
        return (z9[]) f383340e.clone();
    }
}
