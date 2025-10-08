package wq4;

/* loaded from: classes7.dex */
public class if5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f401542d;

    /* renamed from: e */
    public String f401543e;

    /* renamed from: f */
    public long f401544f;

    /* renamed from: g */
    public int f401545g;

    /* renamed from: h */
    public int f401546h;

    /* renamed from: i */
    public int f401547i;

    /* renamed from: m */
    public int f401548m;

    /* renamed from: n */
    public int f401549n;

    /* renamed from: o */
    public int f401550o;

    /* renamed from: p */
    public float f401551p;

    /* renamed from: q */
    public float f401552q;

    /* renamed from: r */
    public float f401553r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof if5)) {
            return false;
        }
        if5 if5Var = (if5) fVar;
        return oy0.f.a(this.f401542d, if5Var.f401542d) && oy0.f.a(this.f401543e, if5Var.f401543e) && oy0.f.a(Long.valueOf(this.f401544f), Long.valueOf(if5Var.f401544f)) && oy0.f.a(Integer.valueOf(this.f401545g), Integer.valueOf(if5Var.f401545g)) && oy0.f.a(Integer.valueOf(this.f401546h), Integer.valueOf(if5Var.f401546h)) && oy0.f.a(Integer.valueOf(this.f401547i), Integer.valueOf(if5Var.f401547i)) && oy0.f.a(Integer.valueOf(this.f401548m), Integer.valueOf(if5Var.f401548m)) && oy0.f.a(Integer.valueOf(this.f401549n), Integer.valueOf(if5Var.f401549n)) && oy0.f.a(Integer.valueOf(this.f401550o), Integer.valueOf(if5Var.f401550o)) && oy0.f.a(Float.valueOf(this.f401551p), Float.valueOf(if5Var.f401551p)) && oy0.f.a(Float.valueOf(this.f401552q), Float.valueOf(if5Var.f401552q)) && oy0.f.a(Float.valueOf(this.f401553r), Float.valueOf(if5Var.f401553r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401542d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401543e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f401544f);
            aVar.e(4, this.f401545g);
            aVar.e(5, this.f401546h);
            aVar.e(6, this.f401547i);
            aVar.e(7, this.f401548m);
            aVar.e(8, this.f401549n);
            aVar.e(9, this.f401550o);
            aVar.d(10, this.f401551p);
            aVar.d(11, this.f401552q);
            aVar.d(12, this.f401553r);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f401542d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f401543e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.h(3, this.f401544f) + gl5.a.e(4, this.f401545g) + gl5.a.e(5, this.f401546h) + gl5.a.e(6, this.f401547i) + gl5.a.e(7, this.f401548m) + gl5.a.e(8, this.f401549n) + gl5.a.e(9, this.f401550o) + gl5.a.d(10, this.f401551p) + gl5.a.d(11, this.f401552q) + gl5.a.d(12, this.f401553r);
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
        if5 if5Var = (if5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                if5Var.f401542d = aVar3.k(iIntValue);
                return 0;
            case 2:
                if5Var.f401543e = aVar3.k(iIntValue);
                return 0;
            case 3:
                if5Var.f401544f = aVar3.i(iIntValue);
                return 0;
            case 4:
                if5Var.f401545g = aVar3.g(iIntValue);
                return 0;
            case 5:
                if5Var.f401546h = aVar3.g(iIntValue);
                return 0;
            case 6:
                if5Var.f401547i = aVar3.g(iIntValue);
                return 0;
            case 7:
                if5Var.f401548m = aVar3.g(iIntValue);
                return 0;
            case 8:
                if5Var.f401549n = aVar3.g(iIntValue);
                return 0;
            case 9:
                if5Var.f401550o = aVar3.g(iIntValue);
                return 0;
            case 10:
                if5Var.f401551p = aVar3.f(iIntValue);
                return 0;
            case 11:
                if5Var.f401552q = aVar3.f(iIntValue);
                return 0;
            case 12:
                if5Var.f401553r = aVar3.f(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
