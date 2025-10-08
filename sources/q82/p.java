package q82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f333670d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f333671e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p[] f333672f;

    static {
        p pVar = new p("kMusicChannel_Accompany", 0);
        f333670d = pVar;
        p pVar2 = new p("kMusicChannel_Original", 1);
        f333671e = pVar2;
        p[] pVarArr = {pVar, pVar2, new p("kMusicChannel_Smart", 2)};
        f333672f = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f333672f.clone();
    }
}
