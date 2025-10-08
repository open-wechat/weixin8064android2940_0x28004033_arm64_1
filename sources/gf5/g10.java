package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240185d;

    /* renamed from: e, reason: collision with root package name */
    public String f240186e;

    /* renamed from: f, reason: collision with root package name */
    public String f240187f;

    /* renamed from: g, reason: collision with root package name */
    public String f240188g;

    /* renamed from: h, reason: collision with root package name */
    public String f240189h;

    /* renamed from: i, reason: collision with root package name */
    public String f240190i;

    /* renamed from: m, reason: collision with root package name */
    public e30 f240191m;

    /* renamed from: n, reason: collision with root package name */
    public f10 f240192n;

    /* renamed from: o, reason: collision with root package name */
    public String f240193o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f240194p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f240195q = new boolean[11];

    static {
        new g10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g10 parseFrom(byte[] bArr) {
        return (g10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g10)) {
            return false;
        }
        g10 g10Var = (g10) fVar;
        return oy0.f.a(this.f240185d, g10Var.f240185d) && oy0.f.a(this.f240186e, g10Var.f240186e) && oy0.f.a(this.f240187f, g10Var.f240187f) && oy0.f.a(this.f240188g, g10Var.f240188g) && oy0.f.a(this.f240189h, g10Var.f240189h) && oy0.f.a(this.f240190i, g10Var.f240190i) && oy0.f.a(this.f240191m, g10Var.f240191m) && oy0.f.a(this.f240192n, g10Var.f240192n) && oy0.f.a(this.f240193o, g10Var.f240193o) && oy0.f.a(this.f240194p, g10Var.f240194p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240194p;
        int iJ = 0;
        boolean[] zArr = this.f240195q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240185d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240186e;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f240187f;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f240188g;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f240189h;
            if (str5 != null && zArr[2]) {
                aVar.j(2, str5);
            }
            String str6 = this.f240190i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            e30 e30Var = this.f240191m;
            if (e30Var != null && zArr[7]) {
                aVar.i(7, e30Var.computeSize());
                this.f240191m.writeFields(aVar);
            }
            f10 f10Var = this.f240192n;
            if (f10Var != null && zArr[8]) {
                aVar.i(8, f10Var.computeSize());
                this.f240192n.writeFields(aVar);
            }
            String str7 = this.f240193o;
            if (str7 != null && zArr[9]) {
                aVar.j(9, str7);
            }
            aVar.g(10, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f240185d;
            if (str8 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str8);
            }
            String str9 = this.f240186e;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f240187f;
            if (str10 != null && zArr[4]) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f240188g;
            if (str11 != null && zArr[5]) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f240189h;
            if (str12 != null && zArr[2]) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f240190i;
            if (str13 != null && zArr[6]) {
                iJ += gl5.a.j(6, str13);
            }
            e30 e30Var2 = this.f240191m;
            if (e30Var2 != null && zArr[7]) {
                iJ += gl5.a.i(7, e30Var2.computeSize());
            }
            f10 f10Var2 = this.f240192n;
            if (f10Var2 != null && zArr[8]) {
                iJ += gl5.a.i(8, f10Var2.computeSize());
            }
            String str14 = this.f240193o;
            if (str14 != null && zArr[9]) {
                iJ += gl5.a.j(9, str14);
            }
            return iJ + gl5.a.g(10, 8, linkedList);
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
                this.f240185d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240189h = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240186e = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240187f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240188g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240190i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e30 e30Var3 = new e30();
                    if (bArr != null && bArr.length > 0) {
                        e30Var3.parseFrom(bArr);
                    }
                    this.f240191m = e30Var3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    f10 f10Var3 = new f10();
                    if (bArr2 != null && bArr2.length > 0) {
                        f10Var3.parseFrom(bArr2);
                    }
                    this.f240192n = f10Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f240193o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    qy qyVar = new qy();
                    if (bArr3 != null && bArr3.length > 0) {
                        qyVar.parseFrom(bArr3);
                    }
                    linkedList.add(qyVar);
                }
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
