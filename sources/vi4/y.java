package vi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f382922d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f382923e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f382924f;

    /* renamed from: g, reason: collision with root package name */
    public static final y f382925g;

    /* renamed from: h, reason: collision with root package name */
    public static final y f382926h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ y[] f382927i;

    static {
        y yVar = new y("Unknown", 0);
        f382922d = yVar;
        y yVar2 = new y("NeedTrans", 1);
        f382923e = yVar2;
        y yVar3 = new y("NoNeedTrans", 2);
        f382924f = yVar3;
        y yVar4 = new y("NotSure", 3);
        f382925g = yVar4;
        y yVar5 = new y("BadNet", 4);
        f382926h = yVar5;
        y[] yVarArr = {yVar, yVar2, yVar3, yVar4, yVar5};
        f382927i = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16) {
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f382927i.clone();
    }
}
