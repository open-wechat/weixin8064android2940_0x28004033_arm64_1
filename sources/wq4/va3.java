package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class va3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public c8 f412376d;

    /* renamed from: e, reason: collision with root package name */
    public j1 f412377e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f412378f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof va3)) {
            return false;
        }
        va3 va3Var = (va3) fVar;
        return oy0.f.a(this.BaseResponse, va3Var.BaseResponse) && oy0.f.a(this.f412376d, va3Var.f412376d) && oy0.f.a(this.f412377e, va3Var.f412377e) && oy0.f.a(this.f412378f, va3Var.f412378f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412378f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            c8 c8Var = this.f412376d;
            if (c8Var != null) {
                aVar.i(2, c8Var.computeSize());
                this.f412376d.writeFields(aVar);
            }
            j1 j1Var = this.f412377e;
            if (j1Var != null) {
                aVar.i(3, j1Var.computeSize());
                this.f412377e.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            c8 c8Var2 = this.f412376d;
            if (c8Var2 != null) {
                i17 += gl5.a.i(2, c8Var2.computeSize());
            }
            j1 j1Var2 = this.f412377e;
            if (j1Var2 != null) {
                i17 += gl5.a.i(3, j1Var2.computeSize());
            }
            return i17 + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        va3 va3Var = (va3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                va3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                c8 c8Var3 = new c8();
                if (bArr3 != null && bArr3.length > 0) {
                    c8Var3.parseFrom(bArr3);
                }
                va3Var.f412376d = c8Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                j1 j1Var3 = new j1();
                if (bArr4 != null && bArr4.length > 0) {
                    j1Var3.parseFrom(bArr4);
                }
                va3Var.f412377e = j1Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
            hz6 hz6Var = new hz6();
            if (bArr5 != null && bArr5.length > 0) {
                hz6Var.parseFrom(bArr5);
            }
            va3Var.f412378f.add(hz6Var);
        }
        return 0;
    }
}
