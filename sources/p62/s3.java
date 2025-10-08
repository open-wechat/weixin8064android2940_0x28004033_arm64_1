package p62;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class s3 {

    /* renamed from: d, reason: collision with root package name */
    public static final s3 f325114d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ s3[] f325115e;

    static {
        s3 s3Var = new s3("NEW", 0);
        f325114d = s3Var;
        s3[] s3VarArr = {s3Var, new s3("OPENED", 1), new s3("ALL_SNATCHED", 2)};
        f325115e = s3VarArr;
        wh5.b.a(s3VarArr);
    }

    public s3(String str, int i16) {
    }

    public static s3 valueOf(String str) {
        return (s3) Enum.valueOf(s3.class, str);
    }

    public static s3[] values() {
        return (s3[]) f325115e.clone();
    }
}
