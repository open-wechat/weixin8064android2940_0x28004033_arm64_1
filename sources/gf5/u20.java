package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class u20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244841d;

    /* renamed from: e, reason: collision with root package name */
    public int f244842e;

    /* renamed from: f, reason: collision with root package name */
    public String f244843f;

    /* renamed from: g, reason: collision with root package name */
    public String f244844g;

    /* renamed from: m, reason: collision with root package name */
    public String f244847m;

    /* renamed from: n, reason: collision with root package name */
    public v20 f244848n;

    /* renamed from: o, reason: collision with root package name */
    public String f244849o;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f244845h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f244846i = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f244850p = new boolean[10];

    static {
        new u20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u20 parseFrom(byte[] bArr) {
        return (u20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u20)) {
            return false;
        }
        u20 u20Var = (u20) fVar;
        return oy0.f.a(this.f244841d, u20Var.f244841d) && oy0.f.a(Integer.valueOf(this.f244842e), Integer.valueOf(u20Var.f244842e)) && oy0.f.a(this.f244843f, u20Var.f244843f) && oy0.f.a(this.f244844g, u20Var.f244844g) && oy0.f.a(this.f244845h, u20Var.f244845h) && oy0.f.a(this.f244846i, u20Var.f244846i) && oy0.f.a(this.f244847m, u20Var.f244847m) && oy0.f.a(this.f244848n, u20Var.f244848n) && oy0.f.a(this.f244849o, u20Var.f244849o);
    }

    public String getTitle() {
        return this.f244850p[3] ? this.f244843f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244846i;
        LinkedList linkedList2 = this.f244845h;
        int iJ = 0;
        boolean[] zArr = this.f244850p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244841d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244842e);
            }
            String str2 = this.f244843f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f244844g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            aVar.g(5, 8, linkedList2);
            aVar.g(6, 8, linkedList);
            String str4 = this.f244847m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            v20 v20Var = this.f244848n;
            if (v20Var != null && zArr[8]) {
                aVar.i(8, v20Var.computeSize());
                this.f244848n.writeFields(aVar);
            }
            String str5 = this.f244849o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f244841d;
            if (str6 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f244842e);
            }
            String str7 = this.f244843f;
            if (str7 != null && zArr[3]) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f244844g;
            if (str8 != null && zArr[4]) {
                iJ += gl5.a.j(4, str8);
            }
            int iG = iJ + gl5.a.g(5, 8, linkedList2) + gl5.a.g(6, 8, linkedList);
            String str9 = this.f244847m;
            if (str9 != null && zArr[7]) {
                iG += gl5.a.j(7, str9);
            }
            v20 v20Var2 = this.f244848n;
            if (v20Var2 != null && zArr[8]) {
                iG += gl5.a.i(8, v20Var2.computeSize());
            }
            String str10 = this.f244849o;
            return (str10 == null || !zArr[9]) ? iG : iG + gl5.a.j(9, str10);
        }
        if (i16 == 2) {
            linkedList2.clear();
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
                this.f244841d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244842e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244843f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244844g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e30 e30Var = new e30();
                    if (bArr != null && bArr.length > 0) {
                        e30Var.parseFrom(bArr);
                    }
                    linkedList2.add(e30Var);
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    xx xxVar = new xx();
                    if (bArr2 != null && bArr2.length > 0) {
                        xxVar.parseFrom(bArr2);
                    }
                    linkedList.add(xxVar);
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f244847m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    v20 v20Var3 = new v20();
                    if (bArr3 != null && bArr3.length > 0) {
                        v20Var3.parseFrom(bArr3);
                    }
                    this.f244848n = v20Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f244849o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
