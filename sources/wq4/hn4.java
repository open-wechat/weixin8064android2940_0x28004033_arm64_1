package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class hn4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400913d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f400914e;

    /* renamed from: f, reason: collision with root package name */
    public String f400915f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f400916g;

    /* renamed from: h, reason: collision with root package name */
    public int f400917h;

    /* renamed from: i, reason: collision with root package name */
    public int f400918i;

    /* renamed from: m, reason: collision with root package name */
    public int f400919m;

    /* renamed from: n, reason: collision with root package name */
    public int f400920n;

    /* renamed from: o, reason: collision with root package name */
    public int f400921o;

    /* renamed from: p, reason: collision with root package name */
    public String f400922p;

    /* renamed from: q, reason: collision with root package name */
    public int f400923q;

    /* renamed from: r, reason: collision with root package name */
    public String f400924r;

    static {
        new hn4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hn4 parseFrom(byte[] bArr) {
        return (hn4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hn4)) {
            return false;
        }
        hn4 hn4Var = (hn4) fVar;
        return oy0.f.a(Integer.valueOf(this.f400913d), Integer.valueOf(hn4Var.f400913d)) && oy0.f.a(this.f400914e, hn4Var.f400914e) && oy0.f.a(this.f400915f, hn4Var.f400915f) && oy0.f.a(this.f400916g, hn4Var.f400916g) && oy0.f.a(Integer.valueOf(this.f400917h), Integer.valueOf(hn4Var.f400917h)) && oy0.f.a(Integer.valueOf(this.f400918i), Integer.valueOf(hn4Var.f400918i)) && oy0.f.a(Integer.valueOf(this.f400919m), Integer.valueOf(hn4Var.f400919m)) && oy0.f.a(Integer.valueOf(this.f400920n), Integer.valueOf(hn4Var.f400920n)) && oy0.f.a(Integer.valueOf(this.f400921o), Integer.valueOf(hn4Var.f400921o)) && oy0.f.a(this.f400922p, hn4Var.f400922p) && oy0.f.a(Integer.valueOf(this.f400923q), Integer.valueOf(hn4Var.f400923q)) && oy0.f.a(this.f400924r, hn4Var.f400924r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hn4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400913d);
            com.tencent.mm.protobuf.g gVar = this.f400914e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            String str = this.f400915f;
            if (str != null) {
                aVar.j(3, str);
            }
            nh5 nh5Var = this.f400916g;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f400916g.writeFields(aVar);
            }
            aVar.e(5, this.f400917h);
            aVar.e(6, this.f400918i);
            aVar.e(7, this.f400919m);
            aVar.e(8, this.f400920n);
            aVar.e(9, this.f400921o);
            String str2 = this.f400922p;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            aVar.e(11, this.f400923q);
            String str3 = this.f400924r;
            if (str3 != null) {
                aVar.j(12, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400913d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f400914e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            String str4 = this.f400915f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            nh5 nh5Var2 = this.f400916g;
            if (nh5Var2 != null) {
                iE += gl5.a.i(4, nh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f400917h) + gl5.a.e(6, this.f400918i) + gl5.a.e(7, this.f400919m) + gl5.a.e(8, this.f400920n) + gl5.a.e(9, this.f400921o);
            String str5 = this.f400922p;
            if (str5 != null) {
                iE2 += gl5.a.j(10, str5);
            }
            int iE3 = iE2 + gl5.a.e(11, this.f400923q);
            String str6 = this.f400924r;
            return str6 != null ? iE3 + gl5.a.j(12, str6) : iE3;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f400913d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f400914e = aVar3.d(iIntValue);
                return 0;
            case 3:
                this.f400915f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    this.f400916g = nh5Var3;
                }
                return 0;
            case 5:
                this.f400917h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f400918i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f400919m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f400920n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f400921o = aVar3.g(iIntValue);
                return 0;
            case 10:
                this.f400922p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f400923q = aVar3.g(iIntValue);
                return 0;
            case 12:
                this.f400924r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
