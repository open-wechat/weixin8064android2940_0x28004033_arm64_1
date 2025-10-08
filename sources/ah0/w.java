package ah0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w {

    /* renamed from: e, reason: collision with root package name */
    public static final w f3298e;

    /* renamed from: f, reason: collision with root package name */
    public static final w f3299f;

    /* renamed from: g, reason: collision with root package name */
    public static final w f3300g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ w[] f3301h;

    /* renamed from: d, reason: collision with root package name */
    public final int f3302d;

    static {
        w wVar = new w("TRICK", 0, 0);
        f3298e = wVar;
        w wVar2 = new w("WARNING", 1, 1);
        f3299f = wVar2;
        w wVar3 = new w("ERROR", 2, 110);
        f3300g = wVar3;
        w[] wVarArr = {wVar, wVar2, wVar3};
        f3301h = wVarArr;
        wh5.b.a(wVarArr);
    }

    public w(String str, int i16, int i17) {
        this.f3302d = i17;
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f3301h.clone();
    }
}
