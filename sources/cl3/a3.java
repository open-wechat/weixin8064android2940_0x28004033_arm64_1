package cl3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a3[] f24749d;

    static {
        a3[] a3VarArr = {new a3("RANDOM_SVR_ID", 0), new a3("REFRESH_TIME", 1), new a3("PUSH", 2), new a3("VIDEO_EXPIRED", 3)};
        f24749d = a3VarArr;
        wh5.b.a(a3VarArr);
    }

    public a3(String str, int i16) {
    }

    public static a3 valueOf(String str) {
        return (a3) Enum.valueOf(a3.class, str);
    }

    public static a3[] values() {
        return (a3[]) f24749d.clone();
    }
}
