package vi2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final u f382391d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f382392e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ u[] f382393f;

    static {
        u uVar = new u("ATTACH", 0);
        f382391d = uVar;
        u uVar2 = new u("SCROLL", 1);
        f382392e = uVar2;
        u[] uVarArr = {uVar, uVar2};
        f382393f = uVarArr;
        wh5.b.a(uVarArr);
    }

    public u(String str, int i16) {
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f382393f.clone();
    }
}
