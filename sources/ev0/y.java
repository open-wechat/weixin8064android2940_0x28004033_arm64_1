package ev0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f224150d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f224151e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f224152f;

    static {
        y yVar = new y("END", 0);
        f224150d = yVar;
        y yVar2 = new y("CONTINUE", 1);
        f224151e = yVar2;
        y[] yVarArr = {yVar, yVar2};
        f224152f = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16) {
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f224152f.clone();
    }
}
