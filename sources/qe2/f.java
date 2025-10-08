package qe2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f336142d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f336143e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f336144f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f336145g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f[] f336146h;

    static {
        f fVar = new f("Page_None", 0);
        f336142d = fVar;
        f fVar2 = new f("Page_Normal", 1);
        f336143e = fVar2;
        f fVar3 = new f("Page_RedPacket", 2);
        f336144f = fVar3;
        f fVar4 = new f("Pag_Coupon", 3);
        f336145g = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f336146h = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f336146h.clone();
    }
}
