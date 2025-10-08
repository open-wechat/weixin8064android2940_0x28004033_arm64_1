package xf4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class z {

    /* renamed from: d, reason: collision with root package name */
    public static final z f423199d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f423200e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f423201f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f423202g;

    static {
        z zVar = new z("None", 0);
        z zVar2 = new z("OneWeek", 1);
        f423199d = zVar2;
        z zVar3 = new z("OneMonth", 2);
        f423200e = zVar3;
        z zVar4 = new z("ThreeMonth", 3);
        f423201f = zVar4;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4};
        f423202g = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16) {
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f423202g.clone();
    }
}
