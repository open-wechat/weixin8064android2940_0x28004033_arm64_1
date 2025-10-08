package ig3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ h[] f269960d;

    static {
        h[] hVarArr = {new h("Unmodified", 0, 0), new h("Processing", 1, 1), new h("Modified", 2, 2)};
        f269960d = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16, int i17) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f269960d.clone();
    }
}
