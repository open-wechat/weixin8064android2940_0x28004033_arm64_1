package jk4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class z {

    /* renamed from: d, reason: collision with root package name */
    public static final z f280797d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f280798e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f280799f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f280800g;

    static {
        z zVar = new z("UNKNOWN", 0);
        z zVar2 = new z("ENRTY", 1);
        f280797d = zVar2;
        z zVar3 = new z("EXIT", 2);
        f280798e = zVar3;
        z zVar4 = new z("HIDE", 3);
        f280799f = zVar4;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4};
        f280800g = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16) {
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f280800g.clone();
    }
}
