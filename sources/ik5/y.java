package ik5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f270783d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f270784e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f270785f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f270786g;

    static {
        y yVar = new y("STABLE", 0);
        f270783d = yVar;
        y yVar2 = new y("FIR_UNSTABLE", 1);
        f270784e = yVar2;
        y yVar3 = new y("IR_UNSTABLE", 2);
        f270785f = yVar3;
        y[] yVarArr = {yVar, yVar2, yVar3};
        f270786g = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16) {
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f270786g.clone();
    }
}
