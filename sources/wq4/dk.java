package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class dk extends com.tencent.mm.protobuf.f {

    /* renamed from: e */
    public int f397389e;

    /* renamed from: g */
    public int f397391g;

    /* renamed from: h */
    public int f397392h;

    /* renamed from: m */
    public int f397394m;

    /* renamed from: n */
    public int f397395n;

    /* renamed from: d */
    public final LinkedList f397388d = new LinkedList();

    /* renamed from: f */
    public final LinkedList f397390f = new LinkedList();

    /* renamed from: i */
    public final LinkedList f397393i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dk)) {
            return false;
        }
        dk dkVar = (dk) fVar;
        return oy0.f.a(this.f397388d, dkVar.f397388d) && oy0.f.a(Integer.valueOf(this.f397389e), Integer.valueOf(dkVar.f397389e)) && oy0.f.a(this.f397390f, dkVar.f397390f) && oy0.f.a(Integer.valueOf(this.f397391g), Integer.valueOf(dkVar.f397391g)) && oy0.f.a(Integer.valueOf(this.f397392h), Integer.valueOf(dkVar.f397392h)) && oy0.f.a(this.f397393i, dkVar.f397393i) && oy0.f.a(Integer.valueOf(this.f397394m), Integer.valueOf(dkVar.f397394m)) && oy0.f.a(Integer.valueOf(this.f397395n), Integer.valueOf(dkVar.f397395n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397393i;
        LinkedList linkedList2 = this.f397390f;
        LinkedList linkedList3 = this.f397388d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList3);
            aVar.e(2, this.f397389e);
            aVar.g(3, 8, linkedList2);
            aVar.e(4, this.f397391g);
            aVar.e(5, this.f397392h);
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f397394m);
            aVar.e(8, this.f397395n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList3) + 0 + gl5.a.e(2, this.f397389e) + gl5.a.g(3, 8, linkedList2) + gl5.a.e(4, this.f397391g) + gl5.a.e(5, this.f397392h) + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f397394m) + gl5.a.e(8, this.f397395n);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        dk dkVar = (dk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ss ssVar = new ss();
                    if (bArr2 != null && bArr2.length > 0) {
                        ssVar.parseFrom(bArr2);
                    }
                    dkVar.f397388d.add(ssVar);
                }
                return 0;
            case 2:
                dkVar.f397389e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    rs rsVar = new rs();
                    if (bArr3 != null && bArr3.length > 0) {
                        rsVar.parseFrom(bArr3);
                    }
                    dkVar.f397390f.add(rsVar);
                }
                return 0;
            case 4:
                dkVar.f397391g = aVar3.g(iIntValue);
                return 0;
            case 5:
                dkVar.f397392h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    dl dlVar = new dl();
                    if (bArr4 != null && bArr4.length > 0) {
                        dlVar.parseFrom(bArr4);
                    }
                    dkVar.f397393i.add(dlVar);
                }
                return 0;
            case 7:
                dkVar.f397394m = aVar3.g(iIntValue);
                return 0;
            case 8:
                dkVar.f397395n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
