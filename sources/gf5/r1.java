package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c2 f243854d;

    /* renamed from: e, reason: collision with root package name */
    public String f243855e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243856f;

    /* renamed from: g, reason: collision with root package name */
    public String f243857g;

    /* renamed from: h, reason: collision with root package name */
    public String f243858h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243859i;

    /* renamed from: m, reason: collision with root package name */
    public z1 f243860m;

    /* renamed from: n, reason: collision with root package name */
    public n2 f243861n;

    /* renamed from: o, reason: collision with root package name */
    public u1 f243862o;

    /* renamed from: p, reason: collision with root package name */
    public int f243863p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f243864q = new boolean[11];

    static {
        new r1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 parseFrom(byte[] bArr) {
        return (r1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) fVar;
        return oy0.f.a(this.f243854d, r1Var.f243854d) && oy0.f.a(this.f243855e, r1Var.f243855e) && oy0.f.a(this.f243856f, r1Var.f243856f) && oy0.f.a(this.f243857g, r1Var.f243857g) && oy0.f.a(this.f243858h, r1Var.f243858h) && oy0.f.a(this.f243859i, r1Var.f243859i) && oy0.f.a(this.f243860m, r1Var.f243860m) && oy0.f.a(this.f243861n, r1Var.f243861n) && oy0.f.a(this.f243862o, r1Var.f243862o) && oy0.f.a(Integer.valueOf(this.f243863p), Integer.valueOf(r1Var.f243863p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f243864q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c2 c2Var = this.f243854d;
            if (c2Var != null && zArr[1]) {
                aVar.i(1, c2Var.computeSize());
                this.f243854d.writeFields(aVar);
            }
            String str = this.f243855e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f243856f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            String str2 = this.f243857g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f243858h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243859i;
            if (gVar2 != null && zArr[6]) {
                aVar.b(6, gVar2);
            }
            z1 z1Var = this.f243860m;
            if (z1Var != null && zArr[7]) {
                aVar.i(7, z1Var.computeSize());
                this.f243860m.writeFields(aVar);
            }
            n2 n2Var = this.f243861n;
            if (n2Var != null && zArr[8]) {
                aVar.i(8, n2Var.computeSize());
                this.f243861n.writeFields(aVar);
            }
            u1 u1Var = this.f243862o;
            if (u1Var != null && zArr[9]) {
                aVar.i(9, u1Var.computeSize());
                this.f243862o.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.e(10, this.f243863p);
            }
            return 0;
        }
        if (i16 == 1) {
            c2 c2Var2 = this.f243854d;
            if (c2Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, c2Var2.computeSize());
            }
            String str4 = this.f243855e;
            if (str4 != null && zArr[2]) {
                i17 += gl5.a.j(2, str4);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f243856f;
            if (gVar3 != null && zArr[3]) {
                i17 += gl5.a.b(3, gVar3);
            }
            String str5 = this.f243857g;
            if (str5 != null && zArr[4]) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f243858h;
            if (str6 != null && zArr[5]) {
                i17 += gl5.a.j(5, str6);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f243859i;
            if (gVar4 != null && zArr[6]) {
                i17 += gl5.a.b(6, gVar4);
            }
            z1 z1Var2 = this.f243860m;
            if (z1Var2 != null && zArr[7]) {
                i17 += gl5.a.i(7, z1Var2.computeSize());
            }
            n2 n2Var2 = this.f243861n;
            if (n2Var2 != null && zArr[8]) {
                i17 += gl5.a.i(8, n2Var2.computeSize());
            }
            u1 u1Var2 = this.f243862o;
            if (u1Var2 != null && zArr[9]) {
                i17 += gl5.a.i(9, u1Var2.computeSize());
            }
            return zArr[10] ? i17 + gl5.a.e(10, this.f243863p) : i17;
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    c2 c2Var3 = new c2();
                    if (bArr != null && bArr.length > 0) {
                        c2Var3.parseFrom(bArr);
                    }
                    this.f243854d = c2Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f243855e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243856f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243857g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243858h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243859i = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    z1 z1Var3 = new z1();
                    if (bArr2 != null && bArr2.length > 0) {
                        z1Var3.parseFrom(bArr2);
                    }
                    this.f243860m = z1Var3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    n2 n2Var3 = new n2();
                    if (bArr3 != null && bArr3.length > 0) {
                        n2Var3.parseFrom(bArr3);
                    }
                    this.f243861n = n2Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    u1 u1Var3 = new u1();
                    if (bArr4 != null && bArr4.length > 0) {
                        u1Var3.parseFrom(bArr4);
                    }
                    this.f243862o = u1Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f243863p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
