package he5;

/* loaded from: classes15.dex */
public final class o0 {
    public int A;
    public int B;
    public int C;

    /* renamed from: a, reason: collision with root package name */
    public final n0 f261017a;

    /* renamed from: b, reason: collision with root package name */
    public final n0 f261018b;

    /* renamed from: c, reason: collision with root package name */
    public final n0 f261019c;

    /* renamed from: d, reason: collision with root package name */
    public final n0 f261020d;

    /* renamed from: e, reason: collision with root package name */
    public final n0 f261021e;

    /* renamed from: f, reason: collision with root package name */
    public final n0 f261022f;

    /* renamed from: g, reason: collision with root package name */
    public final n0 f261023g;

    /* renamed from: h, reason: collision with root package name */
    public final n0 f261024h;

    /* renamed from: i, reason: collision with root package name */
    public final n0 f261025i;

    /* renamed from: j, reason: collision with root package name */
    public final n0 f261026j;

    /* renamed from: k, reason: collision with root package name */
    public final n0 f261027k;

    /* renamed from: l, reason: collision with root package name */
    public final n0 f261028l;

    /* renamed from: m, reason: collision with root package name */
    public final n0 f261029m;

    /* renamed from: n, reason: collision with root package name */
    public final n0 f261030n;

    /* renamed from: o, reason: collision with root package name */
    public final n0 f261031o;

    /* renamed from: p, reason: collision with root package name */
    public final n0 f261032p;

    /* renamed from: q, reason: collision with root package name */
    public final n0 f261033q;

    /* renamed from: r, reason: collision with root package name */
    public final n0 f261034r;

    /* renamed from: s, reason: collision with root package name */
    public final n0 f261035s;

    /* renamed from: t, reason: collision with root package name */
    public final n0 f261036t;

    /* renamed from: u, reason: collision with root package name */
    public final n0[] f261037u;

    /* renamed from: v, reason: collision with root package name */
    public int f261038v;

    /* renamed from: w, reason: collision with root package name */
    public int f261039w;

    /* renamed from: x, reason: collision with root package name */
    public byte[] f261040x;

    /* renamed from: y, reason: collision with root package name */
    public int f261041y;

    /* renamed from: z, reason: collision with root package name */
    public int f261042z;

    public o0() {
        n0 n0Var = new n0(0, true);
        this.f261017a = n0Var;
        n0 n0Var2 = new n0(1, true);
        this.f261018b = n0Var2;
        n0 n0Var3 = new n0(2, true);
        this.f261019c = n0Var3;
        n0 n0Var4 = new n0(3, true);
        this.f261020d = n0Var4;
        n0 n0Var5 = new n0(4, true);
        this.f261021e = n0Var5;
        n0 n0Var6 = new n0(5, true);
        this.f261022f = n0Var6;
        n0 n0Var7 = new n0(6, true);
        this.f261023g = n0Var7;
        n0 n0Var8 = new n0(7, true);
        this.f261024h = n0Var8;
        n0 n0Var9 = new n0(8, true);
        this.f261025i = n0Var9;
        n0 n0Var10 = new n0(4096, true);
        this.f261026j = n0Var10;
        n0 n0Var11 = new n0(4097, true);
        this.f261027k = n0Var11;
        n0 n0Var12 = new n0(4098, true);
        this.f261028l = n0Var12;
        n0 n0Var13 = new n0(4099, true);
        this.f261029m = n0Var13;
        n0 n0Var14 = new n0(8192, false);
        this.f261030n = n0Var14;
        n0 n0Var15 = new n0(8193, true);
        this.f261031o = n0Var15;
        n0 n0Var16 = new n0(8194, false);
        this.f261032p = n0Var16;
        n0 n0Var17 = new n0(8195, false);
        this.f261033q = n0Var17;
        n0 n0Var18 = new n0(8196, false);
        this.f261034r = n0Var18;
        n0 n0Var19 = new n0(8197, false);
        this.f261035s = n0Var19;
        n0 n0Var20 = new n0(8198, true);
        this.f261036t = n0Var20;
        this.f261037u = new n0[]{n0Var, n0Var2, n0Var3, n0Var4, n0Var5, n0Var6, n0Var7, n0Var10, n0Var8, n0Var9, n0Var11, n0Var12, n0Var13, n0Var14, n0Var15, n0Var16, n0Var17, n0Var18, n0Var19, n0Var20};
        this.f261038v = 13;
        this.f261040x = new byte[20];
    }

    public void a() {
        int i16 = this.f261041y;
        n0[] n0VarArr = this.f261037u;
        for (int length = n0VarArr.length - 1; length >= 0; length--) {
            n0 n0Var = n0VarArr[length];
            int i17 = n0Var.f261014g;
            if (i17 != -1) {
                if (i17 > i16) {
                    throw new z("Map is unsorted at " + n0Var);
                }
                n0Var.f261015h = i16 - i17;
                i16 = i17;
            }
        }
        int i18 = this.f261017a.f261015h + this.f261018b.f261015h + this.f261019c.f261015h + this.f261020d.f261015h + this.f261021e.f261015h + this.f261022f.f261015h + this.f261023g.f261015h;
        this.C = i18;
        this.B = this.f261041y - i18;
    }
}
