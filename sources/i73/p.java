package i73;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p[] f268070d;

    static {
        p[] pVarArr = {new p("Text", 0), new p("Img", 1), new p("Video", 2), new p("Emoji", 3), new p("Voice", 4), new p("AppMsg", 5), new p("BypText", 6), new p("BypImg", 7), new p("BypVideo", 8), new p("BypEmoji", 9), new p("BypAppMsg", 10)};
        f268070d = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f268070d.clone();
    }
}
