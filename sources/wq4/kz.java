package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class kz extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403613d;

    /* renamed from: e, reason: collision with root package name */
    public String f403614e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f403615f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f403616g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f403617h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f403618i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f403619m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kz)) {
            return false;
        }
        kz kzVar = (kz) fVar;
        return oy0.f.a(this.BaseRequest, kzVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f403613d), Integer.valueOf(kzVar.f403613d)) && oy0.f.a(this.f403614e, kzVar.f403614e) && oy0.f.a(this.f403615f, kzVar.f403615f) && oy0.f.a(this.f403616g, kzVar.f403616g) && oy0.f.a(this.f403617h, kzVar.f403617h) && oy0.f.a(this.f403618i, kzVar.f403618i) && oy0.f.a(this.f403619m, kzVar.f403619m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403619m;
        LinkedList linkedList2 = this.f403618i;
        LinkedList linkedList3 = this.f403617h;
        LinkedList linkedList4 = this.f403616g;
        LinkedList linkedList5 = this.f403615f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f403613d);
            String str = this.f403614e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList5);
            aVar.g(5, 8, linkedList4);
            aVar.g(6, 8, linkedList3);
            aVar.g(7, 8, linkedList2);
            aVar.g(8, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403613d);
            String str2 = this.f403614e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.g(4, 8, linkedList5) + gl5.a.g(5, 8, linkedList4) + gl5.a.g(6, 8, linkedList3) + gl5.a.g(7, 8, linkedList2) + gl5.a.g(8, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList5.clear();
            linkedList4.clear();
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
        kz kzVar = (kz) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    kzVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                kzVar.f403613d = aVar3.g(iIntValue);
                return 0;
            case 3:
                kzVar.f403614e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    lr5 lr5Var = new lr5();
                    if (bArr3 != null && bArr3.length > 0) {
                        lr5Var.parseFrom(bArr3);
                    }
                    kzVar.f403615f.add(lr5Var);
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    nr5 nr5Var = new nr5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nr5Var.parseFrom(bArr4);
                    }
                    kzVar.f403616g.add(nr5Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    kr5 kr5Var = new kr5();
                    if (bArr5 != null && bArr5.length > 0) {
                        kr5Var.parseFrom(bArr5);
                    }
                    kzVar.f403617h.add(kr5Var);
                }
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    jr5 jr5Var = new jr5();
                    if (bArr6 != null && bArr6.length > 0) {
                        jr5Var.parseFrom(bArr6);
                    }
                    kzVar.f403618i.add(jr5Var);
                }
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    mr5 mr5Var = new mr5();
                    if (bArr7 != null && bArr7.length > 0) {
                        mr5Var.parseFrom(bArr7);
                    }
                    kzVar.f403619m.add(mr5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
