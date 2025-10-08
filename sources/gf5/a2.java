package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c2 f238090d;

    /* renamed from: e, reason: collision with root package name */
    public String f238091e;

    /* renamed from: f, reason: collision with root package name */
    public String f238092f;

    /* renamed from: g, reason: collision with root package name */
    public z1 f238093g;

    /* renamed from: h, reason: collision with root package name */
    public n2 f238094h;

    /* renamed from: i, reason: collision with root package name */
    public u1 f238095i;

    /* renamed from: m, reason: collision with root package name */
    public int f238096m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f238097n = new boolean[8];

    static {
        new a2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a2 parseFrom(byte[] bArr) {
        return (a2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) fVar;
        return oy0.f.a(this.f238090d, a2Var.f238090d) && oy0.f.a(this.f238091e, a2Var.f238091e) && oy0.f.a(this.f238092f, a2Var.f238092f) && oy0.f.a(this.f238093g, a2Var.f238093g) && oy0.f.a(this.f238094h, a2Var.f238094h) && oy0.f.a(this.f238095i, a2Var.f238095i) && oy0.f.a(Integer.valueOf(this.f238096m), Integer.valueOf(a2Var.f238096m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f238097n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c2 c2Var = this.f238090d;
            if (c2Var != null && zArr[1]) {
                aVar.i(1, c2Var.computeSize());
                this.f238090d.writeFields(aVar);
            }
            String str = this.f238091e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f238092f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            z1 z1Var = this.f238093g;
            if (z1Var != null && zArr[4]) {
                aVar.i(4, z1Var.computeSize());
                this.f238093g.writeFields(aVar);
            }
            n2 n2Var = this.f238094h;
            if (n2Var != null && zArr[5]) {
                aVar.i(5, n2Var.computeSize());
                this.f238094h.writeFields(aVar);
            }
            u1 u1Var = this.f238095i;
            if (u1Var != null && zArr[6]) {
                aVar.i(6, u1Var.computeSize());
                this.f238095i.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.e(7, this.f238096m);
            }
            return 0;
        }
        if (i16 == 1) {
            c2 c2Var2 = this.f238090d;
            if (c2Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, c2Var2.computeSize());
            }
            String str3 = this.f238091e;
            if (str3 != null && zArr[2]) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f238092f;
            if (str4 != null && zArr[3]) {
                i17 += gl5.a.j(3, str4);
            }
            z1 z1Var2 = this.f238093g;
            if (z1Var2 != null && zArr[4]) {
                i17 += gl5.a.i(4, z1Var2.computeSize());
            }
            n2 n2Var2 = this.f238094h;
            if (n2Var2 != null && zArr[5]) {
                i17 += gl5.a.i(5, n2Var2.computeSize());
            }
            u1 u1Var2 = this.f238095i;
            if (u1Var2 != null && zArr[6]) {
                i17 += gl5.a.i(6, u1Var2.computeSize());
            }
            return zArr[7] ? i17 + gl5.a.e(7, this.f238096m) : i17;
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
                    this.f238090d = c2Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f238091e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238092f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    z1 z1Var3 = new z1();
                    if (bArr2 != null && bArr2.length > 0) {
                        z1Var3.parseFrom(bArr2);
                    }
                    this.f238093g = z1Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    n2 n2Var3 = new n2();
                    if (bArr3 != null && bArr3.length > 0) {
                        n2Var3.parseFrom(bArr3);
                    }
                    this.f238094h = n2Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    u1 u1Var3 = new u1();
                    if (bArr4 != null && bArr4.length > 0) {
                        u1Var3.parseFrom(bArr4);
                    }
                    this.f238095i = u1Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f238096m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
