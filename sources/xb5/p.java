package xb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p[] f422302d;

    static {
        p[] pVarArr = {new p("NONE", 0, 0), new p("WXFLV", 1, 1), new p("SDKFLV", 2, 2), new p("SDKLEB", 3, 3)};
        f422302d = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16, int i17) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f422302d.clone();
    }
}
