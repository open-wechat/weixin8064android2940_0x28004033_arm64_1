package kq0;

/* loaded from: classes6.dex */
public final class d extends Enum {

    /* renamed from: e */
    public static final c f293553e;

    /* renamed from: f */
    public static final d f293554f;

    /* renamed from: g */
    public static final d f293555g;

    /* renamed from: h */
    public static final /* synthetic */ d[] f293556h;

    /* renamed from: d */
    public final int f293557d;

    static {
        d dVar = new d("NONE", 0, 0);
        f293554f = dVar;
        d dVar2 = new d("FIRST", 1, 1);
        f293555g = dVar2;
        d[] dVarArr = {dVar, dVar2, new d("SECOND", 2, 2)};
        f293556h = dVarArr;
        wh5.b.a(dVarArr);
        f293553e = new c(null);
    }

    public d(String str, int i16, int i17) {
        super(str, i16);
        this.f293557d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f293556h.clone();
    }
}
