package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class s50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244165d;

    /* renamed from: e, reason: collision with root package name */
    public String f244166e;

    /* renamed from: f, reason: collision with root package name */
    public long f244167f;

    /* renamed from: g, reason: collision with root package name */
    public String f244168g;

    /* renamed from: i, reason: collision with root package name */
    public String f244170i;

    /* renamed from: m, reason: collision with root package name */
    public String f244171m;

    /* renamed from: n, reason: collision with root package name */
    public int f244172n;

    /* renamed from: o, reason: collision with root package name */
    public String f244173o;

    /* renamed from: p, reason: collision with root package name */
    public int f244174p;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f244169h = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f244175q = new boolean[12];

    static {
        new s50();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s50 parseFrom(byte[] bArr) {
        return (s50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s50)) {
            return false;
        }
        s50 s50Var = (s50) fVar;
        return oy0.f.a(Long.valueOf(this.f244165d), Long.valueOf(s50Var.f244165d)) && oy0.f.a(this.f244166e, s50Var.f244166e) && oy0.f.a(Long.valueOf(this.f244167f), Long.valueOf(s50Var.f244167f)) && oy0.f.a(this.f244168g, s50Var.f244168g) && oy0.f.a(this.f244169h, s50Var.f244169h) && oy0.f.a(this.f244170i, s50Var.f244170i) && oy0.f.a(this.f244171m, s50Var.f244171m) && oy0.f.a(Integer.valueOf(this.f244172n), Integer.valueOf(s50Var.f244172n)) && oy0.f.a(this.f244173o, s50Var.f244173o) && oy0.f.a(Integer.valueOf(this.f244174p), Integer.valueOf(s50Var.f244174p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244169h;
        boolean[] zArr = this.f244175q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244165d);
            }
            String str = this.f244166e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.h(3, this.f244167f);
            }
            String str2 = this.f244168g;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            aVar.g(6, 1, linkedList);
            String str3 = this.f244170i;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            String str4 = this.f244171m;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            if (zArr[9]) {
                aVar.e(9, this.f244172n);
            }
            String str5 = this.f244173o;
            if (str5 != null && zArr[10]) {
                aVar.j(10, str5);
            }
            if (zArr[11]) {
                aVar.e(11, this.f244174p);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f244165d) : 0;
            String str6 = this.f244166e;
            if (str6 != null && zArr[2]) {
                iH += gl5.a.j(2, str6);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f244167f);
            }
            String str7 = this.f244168g;
            if (str7 != null && zArr[5]) {
                iH += gl5.a.j(5, str7);
            }
            int iG = iH + gl5.a.g(6, 1, linkedList);
            String str8 = this.f244170i;
            if (str8 != null && zArr[7]) {
                iG += gl5.a.j(7, str8);
            }
            String str9 = this.f244171m;
            if (str9 != null && zArr[8]) {
                iG += gl5.a.j(8, str9);
            }
            if (zArr[9]) {
                iG += gl5.a.e(9, this.f244172n);
            }
            String str10 = this.f244173o;
            if (str10 != null && zArr[10]) {
                iG += gl5.a.j(10, str10);
            }
            return zArr[11] ? iG + gl5.a.e(11, this.f244174p) : iG;
        }
        if (i16 == 2) {
            linkedList.clear();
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
                this.f244165d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244166e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244167f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
            default:
                return -1;
            case 5:
                this.f244168g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                linkedList.add(aVar3.k(iIntValue));
                zArr[6] = true;
                return 0;
            case 7:
                this.f244170i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244171m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244172n = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f244173o = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f244174p = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
        }
    }
}
