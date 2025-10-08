package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class r9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243943d;

    /* renamed from: e, reason: collision with root package name */
    public String f243944e;

    /* renamed from: f, reason: collision with root package name */
    public String f243945f;

    /* renamed from: g, reason: collision with root package name */
    public String f243946g;

    /* renamed from: h, reason: collision with root package name */
    public int f243947h;

    /* renamed from: i, reason: collision with root package name */
    public int f243948i;

    /* renamed from: m, reason: collision with root package name */
    public int f243949m;

    /* renamed from: n, reason: collision with root package name */
    public int f243950n;

    /* renamed from: o, reason: collision with root package name */
    public long f243951o;

    /* renamed from: p, reason: collision with root package name */
    public int f243952p;

    /* renamed from: q, reason: collision with root package name */
    public int f243953q;

    /* renamed from: r, reason: collision with root package name */
    public f9 f243954r;

    /* renamed from: s, reason: collision with root package name */
    public int f243955s;

    /* renamed from: t, reason: collision with root package name */
    public int f243956t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean[] f243957u = new boolean[15];

    static {
        new r9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r9 parseFrom(byte[] bArr) {
        return (r9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r9)) {
            return false;
        }
        r9 r9Var = (r9) fVar;
        return oy0.f.a(Long.valueOf(this.f243943d), Long.valueOf(r9Var.f243943d)) && oy0.f.a(this.f243944e, r9Var.f243944e) && oy0.f.a(this.f243945f, r9Var.f243945f) && oy0.f.a(this.f243946g, r9Var.f243946g) && oy0.f.a(Integer.valueOf(this.f243947h), Integer.valueOf(r9Var.f243947h)) && oy0.f.a(Integer.valueOf(this.f243948i), Integer.valueOf(r9Var.f243948i)) && oy0.f.a(Integer.valueOf(this.f243949m), Integer.valueOf(r9Var.f243949m)) && oy0.f.a(Integer.valueOf(this.f243950n), Integer.valueOf(r9Var.f243950n)) && oy0.f.a(Long.valueOf(this.f243951o), Long.valueOf(r9Var.f243951o)) && oy0.f.a(Integer.valueOf(this.f243952p), Integer.valueOf(r9Var.f243952p)) && oy0.f.a(Integer.valueOf(this.f243953q), Integer.valueOf(r9Var.f243953q)) && oy0.f.a(this.f243954r, r9Var.f243954r) && oy0.f.a(Integer.valueOf(this.f243955s), Integer.valueOf(r9Var.f243955s)) && oy0.f.a(Integer.valueOf(this.f243956t), Integer.valueOf(r9Var.f243956t));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243957u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243943d);
            }
            String str = this.f243944e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f243945f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f243946g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243947h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243948i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243949m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f243950n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f243951o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f243952p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f243953q);
            }
            f9 f9Var = this.f243954r;
            if (f9Var != null && zArr[12]) {
                aVar.i(12, f9Var.computeSize());
                this.f243954r.writeFields(aVar);
            }
            if (zArr[13]) {
                aVar.e(13, this.f243955s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f243956t);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243943d) : 0;
            String str4 = this.f243944e;
            if (str4 != null && zArr[2]) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.f243945f;
            if (str5 != null && zArr[3]) {
                iH += gl5.a.j(3, str5);
            }
            String str6 = this.f243946g;
            if (str6 != null && zArr[4]) {
                iH += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f243947h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f243948i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f243949m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f243950n);
            }
            if (zArr[9]) {
                iH += gl5.a.h(9, this.f243951o);
            }
            if (zArr[10]) {
                iH += gl5.a.e(10, this.f243952p);
            }
            if (zArr[11]) {
                iH += gl5.a.e(11, this.f243953q);
            }
            f9 f9Var2 = this.f243954r;
            if (f9Var2 != null && zArr[12]) {
                iH += gl5.a.i(12, f9Var2.computeSize());
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f243955s);
            }
            return zArr[14] ? iH + gl5.a.e(14, this.f243956t) : iH;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f243943d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243944e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243945f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243946g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243947h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243948i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243949m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243950n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243951o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243952p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243953q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f9 f9Var3 = new f9();
                    if (bArr != null && bArr.length > 0) {
                        f9Var3.parseFrom(bArr);
                    }
                    this.f243954r = f9Var3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f243955s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243956t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            default:
                return -1;
        }
    }
}
