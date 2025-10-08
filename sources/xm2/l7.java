package xm2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class l7 {

    /* renamed from: d, reason: collision with root package name */
    public static final l7 f425039d;

    /* renamed from: e, reason: collision with root package name */
    public static final l7 f425040e;

    /* renamed from: f, reason: collision with root package name */
    public static final l7 f425041f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l7[] f425042g;

    static {
        l7 l7Var = new l7("SEEK_NORMAL", 0);
        f425039d = l7Var;
        l7 l7Var2 = new l7("SEEK_SILENTLY", 1);
        f425040e = l7Var2;
        l7 l7Var3 = new l7("NO_SEEK", 2);
        f425041f = l7Var3;
        l7[] l7VarArr = {l7Var, l7Var2, l7Var3};
        f425042g = l7VarArr;
        wh5.b.a(l7VarArr);
    }

    public l7(String str, int i16) {
    }

    public static l7 valueOf(String str) {
        return (l7) Enum.valueOf(l7.class, str);
    }

    public static l7[] values() {
        return (l7[]) f425042g.clone();
    }
}
