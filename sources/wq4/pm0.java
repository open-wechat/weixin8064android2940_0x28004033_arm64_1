package wq4;

/* loaded from: classes13.dex */
public class pm0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f407457d;

    /* renamed from: e */
    public boolean f407458e;

    /* renamed from: f */
    public boolean f407459f;

    /* renamed from: g */
    public boolean f407460g;

    /* renamed from: h */
    public boolean f407461h;

    /* renamed from: i */
    public boolean f407462i;

    /* renamed from: m */
    public boolean f407463m;

    /* renamed from: n */
    public boolean f407464n;

    /* renamed from: o */
    public boolean f407465o;

    /* renamed from: p */
    public boolean f407466p;

    /* renamed from: q */
    public boolean f407467q;

    /* renamed from: r */
    public boolean f407468r;

    /* renamed from: s */
    public boolean f407469s;

    /* renamed from: t */
    public boolean f407470t;

    /* renamed from: u */
    public boolean f407471u;

    /* renamed from: v */
    public boolean f407472v;

    /* renamed from: w */
    public boolean f407473w;

    /* renamed from: x */
    public boolean f407474x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pm0)) {
            return false;
        }
        pm0 pm0Var = (pm0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f407457d), Boolean.valueOf(pm0Var.f407457d)) && oy0.f.a(Boolean.valueOf(this.f407458e), Boolean.valueOf(pm0Var.f407458e)) && oy0.f.a(Boolean.valueOf(this.f407459f), Boolean.valueOf(pm0Var.f407459f)) && oy0.f.a(Boolean.valueOf(this.f407460g), Boolean.valueOf(pm0Var.f407460g)) && oy0.f.a(Boolean.valueOf(this.f407461h), Boolean.valueOf(pm0Var.f407461h)) && oy0.f.a(Boolean.valueOf(this.f407462i), Boolean.valueOf(pm0Var.f407462i)) && oy0.f.a(Boolean.valueOf(this.f407463m), Boolean.valueOf(pm0Var.f407463m)) && oy0.f.a(Boolean.valueOf(this.f407464n), Boolean.valueOf(pm0Var.f407464n)) && oy0.f.a(Boolean.valueOf(this.f407465o), Boolean.valueOf(pm0Var.f407465o)) && oy0.f.a(Boolean.valueOf(this.f407466p), Boolean.valueOf(pm0Var.f407466p)) && oy0.f.a(Boolean.valueOf(this.f407467q), Boolean.valueOf(pm0Var.f407467q)) && oy0.f.a(Boolean.valueOf(this.f407468r), Boolean.valueOf(pm0Var.f407468r)) && oy0.f.a(Boolean.valueOf(this.f407469s), Boolean.valueOf(pm0Var.f407469s)) && oy0.f.a(Boolean.valueOf(this.f407470t), Boolean.valueOf(pm0Var.f407470t)) && oy0.f.a(Boolean.valueOf(this.f407471u), Boolean.valueOf(pm0Var.f407471u)) && oy0.f.a(Boolean.valueOf(this.f407472v), Boolean.valueOf(pm0Var.f407472v)) && oy0.f.a(Boolean.valueOf(this.f407473w), Boolean.valueOf(pm0Var.f407473w)) && oy0.f.a(Boolean.valueOf(this.f407474x), Boolean.valueOf(pm0Var.f407474x));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f407457d);
            aVar.a(2, this.f407458e);
            aVar.a(3, this.f407459f);
            aVar.a(4, this.f407460g);
            aVar.a(5, this.f407461h);
            aVar.a(6, this.f407462i);
            aVar.a(7, this.f407463m);
            aVar.a(8, this.f407464n);
            aVar.a(9, this.f407465o);
            aVar.a(10, this.f407466p);
            aVar.a(11, this.f407467q);
            aVar.a(12, this.f407468r);
            aVar.a(13, this.f407469s);
            aVar.a(14, this.f407470t);
            aVar.a(15, this.f407471u);
            aVar.a(16, this.f407472v);
            aVar.a(17, this.f407473w);
            aVar.a(18, this.f407474x);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f407457d) + 0 + gl5.a.a(2, this.f407458e) + gl5.a.a(3, this.f407459f) + gl5.a.a(4, this.f407460g) + gl5.a.a(5, this.f407461h) + gl5.a.a(6, this.f407462i) + gl5.a.a(7, this.f407463m) + gl5.a.a(8, this.f407464n) + gl5.a.a(9, this.f407465o) + gl5.a.a(10, this.f407466p) + gl5.a.a(11, this.f407467q) + gl5.a.a(12, this.f407468r) + gl5.a.a(13, this.f407469s) + gl5.a.a(14, this.f407470t) + gl5.a.a(15, this.f407471u) + gl5.a.a(16, this.f407472v) + gl5.a.a(17, this.f407473w) + gl5.a.a(18, this.f407474x);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        pm0 pm0Var = (pm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pm0Var.f407457d = aVar3.c(iIntValue);
                return 0;
            case 2:
                pm0Var.f407458e = aVar3.c(iIntValue);
                return 0;
            case 3:
                pm0Var.f407459f = aVar3.c(iIntValue);
                return 0;
            case 4:
                pm0Var.f407460g = aVar3.c(iIntValue);
                return 0;
            case 5:
                pm0Var.f407461h = aVar3.c(iIntValue);
                return 0;
            case 6:
                pm0Var.f407462i = aVar3.c(iIntValue);
                return 0;
            case 7:
                pm0Var.f407463m = aVar3.c(iIntValue);
                return 0;
            case 8:
                pm0Var.f407464n = aVar3.c(iIntValue);
                return 0;
            case 9:
                pm0Var.f407465o = aVar3.c(iIntValue);
                return 0;
            case 10:
                pm0Var.f407466p = aVar3.c(iIntValue);
                return 0;
            case 11:
                pm0Var.f407467q = aVar3.c(iIntValue);
                return 0;
            case 12:
                pm0Var.f407468r = aVar3.c(iIntValue);
                return 0;
            case 13:
                pm0Var.f407469s = aVar3.c(iIntValue);
                return 0;
            case 14:
                pm0Var.f407470t = aVar3.c(iIntValue);
                return 0;
            case 15:
                pm0Var.f407471u = aVar3.c(iIntValue);
                return 0;
            case 16:
                pm0Var.f407472v = aVar3.c(iIntValue);
                return 0;
            case 17:
                pm0Var.f407473w = aVar3.c(iIntValue);
                return 0;
            case 18:
                pm0Var.f407474x = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
