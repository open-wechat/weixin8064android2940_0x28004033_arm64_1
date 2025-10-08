package pp2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d5 {

    /* renamed from: d, reason: collision with root package name */
    public static final d5 f329420d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ d5[] f329421e;

    static {
        d5 d5Var = new d5("image", 0);
        f329420d = d5Var;
        d5[] d5VarArr = {d5Var, new d5("emoji", 1)};
        f329421e = d5VarArr;
        wh5.b.a(d5VarArr);
    }

    public d5(String str, int i16) {
    }

    public static d5 valueOf(String str) {
        return (d5) Enum.valueOf(d5.class, str);
    }

    public static d5[] values() {
        return (d5[]) f329421e.clone();
    }
}
