package p42;

/* loaded from: classes9.dex */
public final class f extends Enum {

    /* renamed from: d */
    public static final f f324247d;

    /* renamed from: e */
    public static final f f324248e;

    /* renamed from: f */
    public static final f f324249f;

    /* renamed from: g */
    public static final f f324250g;

    /* renamed from: h */
    public static final /* synthetic */ f[] f324251h;

    static {
        f fVar = new f("Success", 0);
        f324247d = fVar;
        f fVar2 = new f("Fail", 1);
        f324248e = fVar2;
        f fVar3 = new f("Invalid", 2);
        f324249f = fVar3;
        f fVar4 = new f("Reuse", 3);
        f324250g = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f324251h = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
        super(str, i16);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f324251h.clone();
    }
}
