package bk3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f16862d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f16863e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f16864f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f16865g;

    static {
        y yVar = new y("NORMAL", 0);
        f16862d = yVar;
        y yVar2 = new y("USED", 1);
        f16863e = yVar2;
        y yVar3 = new y("LOADING", 2);
        f16864f = yVar3;
        y[] yVarArr = {yVar, yVar2, yVar3};
        f16865g = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16) {
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f16865g.clone();
    }
}
