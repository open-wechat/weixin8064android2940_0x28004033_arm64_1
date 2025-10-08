package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ey extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f239746d;

    /* renamed from: e */
    public int f239747e;

    /* renamed from: f */
    public String f239748f;

    /* renamed from: h */
    public ay f239750h;

    /* renamed from: i */
    public boolean f239751i;

    /* renamed from: m */
    public int f239752m;

    /* renamed from: n */
    public int f239753n;

    /* renamed from: o */
    public String f239754o;

    /* renamed from: p */
    public boolean f239755p;

    /* renamed from: q */
    public fy f239756q;

    /* renamed from: g */
    public final LinkedList f239749g = new LinkedList();

    /* renamed from: r */
    public final boolean[] f239757r = new boolean[12];

    static {
        new ey();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ey parseFrom(byte[] bArr) {
        return (ey) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ey)) {
            return false;
        }
        ey eyVar = (ey) fVar;
        return oy0.f.a(this.f239746d, eyVar.f239746d) && oy0.f.a(Integer.valueOf(this.f239747e), Integer.valueOf(eyVar.f239747e)) && oy0.f.a(this.f239748f, eyVar.f239748f) && oy0.f.a(this.f239749g, eyVar.f239749g) && oy0.f.a(this.f239750h, eyVar.f239750h) && oy0.f.a(Boolean.valueOf(this.f239751i), Boolean.valueOf(eyVar.f239751i)) && oy0.f.a(Integer.valueOf(this.f239752m), Integer.valueOf(eyVar.f239752m)) && oy0.f.a(Integer.valueOf(this.f239753n), Integer.valueOf(eyVar.f239753n)) && oy0.f.a(this.f239754o, eyVar.f239754o) && oy0.f.a(Boolean.valueOf(this.f239755p), Boolean.valueOf(eyVar.f239755p)) && oy0.f.a(this.f239756q, eyVar.f239756q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ey();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239749g;
        boolean[] zArr = this.f239757r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239746d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239747e);
            }
            String str2 = this.f239748f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, linkedList);
            ay ayVar = this.f239750h;
            if (ayVar != null && zArr[5]) {
                aVar.i(5, ayVar.computeSize());
                this.f239750h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.a(6, this.f239751i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239752m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f239753n);
            }
            String str3 = this.f239754o;
            if (str3 != null && zArr[9]) {
                aVar.j(9, str3);
            }
            if (zArr[10]) {
                aVar.a(10, this.f239755p);
            }
            fy fyVar = this.f239756q;
            if (fyVar == null || !zArr[11]) {
                return 0;
            }
            aVar.i(11, fyVar.computeSize());
            this.f239756q.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f239746d;
            int iJ = (str4 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str4);
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f239747e);
            }
            String str5 = this.f239748f;
            if (str5 != null && zArr[3]) {
                iJ += gl5.a.j(3, str5);
            }
            int iG = iJ + gl5.a.g(4, 8, linkedList);
            ay ayVar2 = this.f239750h;
            if (ayVar2 != null && zArr[5]) {
                iG += gl5.a.i(5, ayVar2.computeSize());
            }
            if (zArr[6]) {
                iG += gl5.a.a(6, this.f239751i);
            }
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f239752m);
            }
            if (zArr[8]) {
                iG += gl5.a.e(8, this.f239753n);
            }
            String str6 = this.f239754o;
            if (str6 != null && zArr[9]) {
                iG += gl5.a.j(9, str6);
            }
            if (zArr[10]) {
                iG += gl5.a.a(10, this.f239755p);
            }
            fy fyVar2 = this.f239756q;
            return (fyVar2 == null || !zArr[11]) ? iG : iG + gl5.a.i(11, fyVar2.computeSize());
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
                this.f239746d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239747e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239748f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ay ayVar3 = new ay();
                    if (bArr != null && bArr.length > 0) {
                        ayVar3.parseFrom(bArr);
                    }
                    linkedList.add(ayVar3);
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ay ayVar4 = new ay();
                    if (bArr2 != null && bArr2.length > 0) {
                        ayVar4.parseFrom(bArr2);
                    }
                    this.f239750h = ayVar4;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f239751i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239752m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239753n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239754o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239755p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    fy fyVar3 = new fy();
                    if (bArr3 != null && bArr3.length > 0) {
                        fyVar3.parseFrom(bArr3);
                    }
                    this.f239756q = fyVar3;
                }
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
