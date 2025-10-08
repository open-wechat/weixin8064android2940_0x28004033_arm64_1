package bm0;

/* loaded from: classes7.dex */
public final class f extends Enum {

    /* renamed from: d */
    public static final f f16979d;

    /* renamed from: e */
    public static final f f16980e;

    /* renamed from: f */
    public static final f f16981f;

    /* renamed from: g */
    public static final /* synthetic */ f[] f16982g;

    static {
        f fVar = new f("Created", 0);
        f16979d = fVar;
        f fVar2 = new f("InUsed", 1);
        f16980e = fVar2;
        f fVar3 = new f("Destroyed", 2);
        f16981f = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        f16982g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
        super(str, i16);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f16982g.clone();
    }
}
