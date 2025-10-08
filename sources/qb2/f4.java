package qb2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f4 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f4[] f334349d;

    static {
        f4[] f4VarArr = {new f4("QQMusic", 0, 0), new f4("Finder", 1, 1)};
        f334349d = f4VarArr;
        wh5.b.a(f4VarArr);
    }

    public f4(String str, int i16, int i17) {
    }

    public static f4 valueOf(String str) {
        return (f4) Enum.valueOf(f4.class, str);
    }

    public static f4[] values() {
        return (f4[]) f334349d.clone();
    }
}
