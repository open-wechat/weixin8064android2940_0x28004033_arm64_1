package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class eq1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f398395d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398396e;

    /* renamed from: f, reason: collision with root package name */
    public int f398397f;

    /* renamed from: g, reason: collision with root package name */
    public iq1 f398398g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eq1)) {
            return false;
        }
        eq1 eq1Var = (eq1) fVar;
        return oy0.f.a(this.BaseResponse, eq1Var.BaseResponse) && oy0.f.a(this.f398395d, eq1Var.f398395d) && oy0.f.a(this.f398396e, eq1Var.f398396e) && oy0.f.a(Integer.valueOf(this.f398397f), Integer.valueOf(eq1Var.f398397f)) && oy0.f.a(this.f398398g, eq1Var.f398398g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398395d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f398396e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f398397f);
            iq1 iq1Var = this.f398398g;
            if (iq1Var != null) {
                aVar.i(5, iq1Var.computeSize());
                this.f398398g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f398396e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            int iE = i17 + gl5.a.e(4, this.f398397f);
            iq1 iq1Var2 = this.f398398g;
            return iq1Var2 != null ? iE + gl5.a.i(5, iq1Var2.computeSize()) : iE;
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
        eq1 eq1Var = (eq1) objArr[1];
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
                eq1Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                sq1 sq1Var = new sq1();
                if (bArr3 != null && bArr3.length > 0) {
                    sq1Var.parseFrom(bArr3);
                }
                eq1Var.f398395d.add(sq1Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            eq1Var.f398396e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            eq1Var.f398397f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            iq1 iq1Var3 = new iq1();
            if (bArr4 != null && bArr4.length > 0) {
                iq1Var3.parseFrom(bArr4);
            }
            eq1Var.f398398g = iq1Var3;
        }
        return 0;
    }
}
