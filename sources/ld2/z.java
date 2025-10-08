package ld2;

/* loaded from: classes.dex */
public final class z extends Enum {

    /* renamed from: d */
    public static final z f297854d;

    /* renamed from: e */
    public static final z f297855e;

    /* renamed from: f */
    public static final /* synthetic */ z[] f297856f;

    static {
        z zVar = new z("REPLACE", 0);
        f297854d = zVar;
        z zVar2 = new z("TO_TOP", 1);
        f297855e = zVar2;
        z[] zVarArr = {zVar, zVar2, new z("TO_BOTTOM", 2), new z("TO_LEFT", 3), new z("TO_RIGHT", 4)};
        f297856f = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16) {
        super(str, i16);
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f297856f.clone();
    }
}
