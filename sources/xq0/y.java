package xq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f426839d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f426840e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f426841f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f426842g;

    static {
        y yVar = new y("NoLyric", 0);
        f426839d = yVar;
        y yVar2 = new y("Fetching", 1);
        f426840e = yVar2;
        y yVar3 = new y("FetchFailed", 2);
        f426841f = yVar3;
        y[] yVarArr = {yVar, yVar2, yVar3};
        f426842g = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16) {
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f426842g.clone();
    }
}
