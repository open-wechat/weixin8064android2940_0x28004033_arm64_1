package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ur3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public fr3 f411896d;

    /* renamed from: g, reason: collision with root package name */
    public String f411899g;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f411897e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f411898f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f411900h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ur3)) {
            return false;
        }
        ur3 ur3Var = (ur3) fVar;
        return oy0.f.a(this.BaseResponse, ur3Var.BaseResponse) && oy0.f.a(this.f411896d, ur3Var.f411896d) && oy0.f.a(this.f411897e, ur3Var.f411897e) && oy0.f.a(this.f411898f, ur3Var.f411898f) && oy0.f.a(this.f411899g, ur3Var.f411899g) && oy0.f.a(this.f411900h, ur3Var.f411900h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411900h;
        LinkedList linkedList2 = this.f411898f;
        LinkedList linkedList3 = this.f411897e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            fr3 fr3Var = this.f411896d;
            if (fr3Var != null) {
                aVar.i(2, fr3Var.computeSize());
                this.f411896d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList3);
            aVar.g(4, 1, linkedList2);
            String str = this.f411899g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            fr3 fr3Var2 = this.f411896d;
            if (fr3Var2 != null) {
                i17 += gl5.a.i(2, fr3Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList3) + gl5.a.g(4, 1, linkedList2);
            String str2 = this.f411899g;
            if (str2 != null) {
                iG += gl5.a.j(5, str2);
            }
            return iG + gl5.a.g(6, 8, linkedList);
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
        ur3 ur3Var = (ur3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ur3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fr3 fr3Var3 = new fr3();
                    if (bArr3 != null && bArr3.length > 0) {
                        fr3Var3.parseFrom(bArr3);
                    }
                    ur3Var.f411896d = fr3Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    ik6 ik6Var = new ik6();
                    if (bArr4 != null && bArr4.length > 0) {
                        ik6Var.parseFrom(bArr4);
                    }
                    ur3Var.f411897e.add(ik6Var);
                }
                return 0;
            case 4:
                ur3Var.f411898f.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                ur3Var.f411899g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    zr3 zr3Var = new zr3();
                    if (bArr5 != null && bArr5.length > 0) {
                        zr3Var.parseFrom(bArr5);
                    }
                    ur3Var.f411900h.add(zr3Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
