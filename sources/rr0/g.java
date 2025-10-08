package rr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f348665d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f348666e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g[] f348667f;

    static {
        g gVar = new g("NormalMove", 0);
        f348665d = gVar;
        g gVar2 = new g("AutoScrollMove", 1);
        f348666e = gVar2;
        g[] gVarArr = {gVar, gVar2};
        f348667f = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f348667f.clone();
    }
}
