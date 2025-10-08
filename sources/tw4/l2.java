package tw4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class l2 {

    /* renamed from: d, reason: collision with root package name */
    public static final l2 f367716d;

    /* renamed from: e, reason: collision with root package name */
    public static final l2 f367717e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l2[] f367718f;

    static {
        l2 l2Var = new l2("Left", 0);
        f367716d = l2Var;
        l2 l2Var2 = new l2("Right", 1);
        f367717e = l2Var2;
        l2[] l2VarArr = {l2Var, l2Var2};
        f367718f = l2VarArr;
        wh5.b.a(l2VarArr);
    }

    public l2(String str, int i16) {
    }

    public static l2 valueOf(String str) {
        return (l2) Enum.valueOf(l2.class, str);
    }

    public static l2[] values() {
        return (l2[]) f367718f.clone();
    }
}
