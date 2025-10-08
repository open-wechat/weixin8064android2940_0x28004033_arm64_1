package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240178d;

    /* renamed from: f, reason: collision with root package name */
    public py f240180f;

    /* renamed from: g, reason: collision with root package name */
    public ey f240181g;

    /* renamed from: h, reason: collision with root package name */
    public int f240182h;

    /* renamed from: i, reason: collision with root package name */
    public int f240183i;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f240179e = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f240184m = new boolean[7];

    static {
        new g1();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) fVar;
        return oy0.f.a(this.f240178d, g1Var.f240178d) && oy0.f.a(this.f240179e, g1Var.f240179e) && oy0.f.a(this.f240180f, g1Var.f240180f) && oy0.f.a(this.f240181g, g1Var.f240181g) && oy0.f.a(Integer.valueOf(this.f240182h), Integer.valueOf(g1Var.f240182h)) && oy0.f.a(Integer.valueOf(this.f240183i), Integer.valueOf(g1Var.f240183i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240179e;
        int iJ = 0;
        boolean[] zArr = this.f240184m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240178d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            py pyVar = this.f240180f;
            if (pyVar != null && zArr[3]) {
                aVar.i(3, pyVar.computeSize());
                this.f240180f.writeFields(aVar);
            }
            ey eyVar = this.f240181g;
            if (eyVar != null && zArr[4]) {
                aVar.i(4, eyVar.computeSize());
                this.f240181g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240182h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240183i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f240178d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            py pyVar2 = this.f240180f;
            if (pyVar2 != null && zArr[3]) {
                iG += gl5.a.i(3, pyVar2.computeSize());
            }
            ey eyVar2 = this.f240181g;
            if (eyVar2 != null && zArr[4]) {
                iG += gl5.a.i(4, eyVar2.computeSize());
            }
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f240182h);
            }
            return zArr[6] ? iG + gl5.a.e(6, this.f240183i) : iG;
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
                this.f240178d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    zw zwVar = new zw();
                    if (bArr != null && bArr.length > 0) {
                        zwVar.parseFrom(bArr);
                    }
                    linkedList.add(zwVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    py pyVar3 = new py();
                    if (bArr2 != null && bArr2.length > 0) {
                        pyVar3.parseFrom(bArr2);
                    }
                    this.f240180f = pyVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ey eyVar3 = new ey();
                    if (bArr3 != null && bArr3.length > 0) {
                        eyVar3.parseFrom(bArr3);
                    }
                    this.f240181g = eyVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f240182h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240183i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (g1) super.parseFrom(bArr);
    }
}
