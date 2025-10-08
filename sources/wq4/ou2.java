package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ou2 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public sm3 f406807e;

    /* renamed from: d, reason: collision with root package name */
    public int f406806d = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f406808f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f406809g = -1;

    /* renamed from: h, reason: collision with root package name */
    public boolean f406810h = false;

    /* renamed from: i, reason: collision with root package name */
    public int f406811i = -1;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ou2)) {
            return false;
        }
        ou2 ou2Var = (ou2) fVar;
        return oy0.f.a(Integer.valueOf(this.f406806d), Integer.valueOf(ou2Var.f406806d)) && oy0.f.a(this.f406807e, ou2Var.f406807e) && oy0.f.a(Integer.valueOf(this.f406808f), Integer.valueOf(ou2Var.f406808f)) && oy0.f.a(Integer.valueOf(this.f406809g), Integer.valueOf(ou2Var.f406809g)) && oy0.f.a(Boolean.valueOf(this.f406810h), Boolean.valueOf(ou2Var.f406810h)) && oy0.f.a(Integer.valueOf(this.f406811i), Integer.valueOf(ou2Var.f406811i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406806d);
            sm3 sm3Var = this.f406807e;
            if (sm3Var != null) {
                aVar.i(2, sm3Var.computeSize());
                this.f406807e.writeFields(aVar);
            }
            aVar.e(3, this.f406808f);
            aVar.e(4, this.f406809g);
            aVar.a(5, this.f406810h);
            aVar.e(6, this.f406811i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406806d) + 0;
            sm3 sm3Var2 = this.f406807e;
            if (sm3Var2 != null) {
                iE += gl5.a.i(2, sm3Var2.computeSize());
            }
            return iE + gl5.a.e(3, this.f406808f) + gl5.a.e(4, this.f406809g) + gl5.a.a(5, this.f406810h) + gl5.a.e(6, this.f406811i);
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
        ou2 ou2Var = (ou2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ou2Var.f406806d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sm3 sm3Var3 = new sm3();
                    if (bArr != null && bArr.length > 0) {
                        sm3Var3.parseFrom(bArr);
                    }
                    ou2Var.f406807e = sm3Var3;
                }
                return 0;
            case 3:
                ou2Var.f406808f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ou2Var.f406809g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ou2Var.f406810h = aVar3.c(iIntValue);
                return 0;
            case 6:
                ou2Var.f406811i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
