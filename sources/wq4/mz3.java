package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class mz3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f405273d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f405274e;

    /* renamed from: f */
    public boolean f405275f;

    /* renamed from: g */
    public int f405276g;

    /* renamed from: h */
    public ly3 f405277h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mz3)) {
            return false;
        }
        mz3 mz3Var = (mz3) fVar;
        return oy0.f.a(Long.valueOf(this.f405273d), Long.valueOf(mz3Var.f405273d)) && oy0.f.a(this.f405274e, mz3Var.f405274e) && oy0.f.a(Boolean.valueOf(this.f405275f), Boolean.valueOf(mz3Var.f405275f)) && oy0.f.a(Integer.valueOf(this.f405276g), Integer.valueOf(mz3Var.f405276g)) && oy0.f.a(this.f405277h, mz3Var.f405277h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f405273d);
            com.tencent.mm.protobuf.g gVar = this.f405274e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.a(3, this.f405275f);
            aVar.e(4, this.f405276g);
            ly3 ly3Var = this.f405277h;
            if (ly3Var != null) {
                aVar.i(5, ly3Var.computeSize());
                this.f405277h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f405273d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f405274e;
            if (gVar2 != null) {
                iH += gl5.a.b(2, gVar2);
            }
            int iA = iH + gl5.a.a(3, this.f405275f) + gl5.a.e(4, this.f405276g);
            ly3 ly3Var2 = this.f405277h;
            return ly3Var2 != null ? iA + gl5.a.i(5, ly3Var2.computeSize()) : iA;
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
        mz3 mz3Var = (mz3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mz3Var.f405273d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mz3Var.f405274e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            mz3Var.f405275f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            mz3Var.f405276g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ly3 ly3Var3 = new ly3();
            if (bArr != null && bArr.length > 0) {
                ly3Var3.parseFrom(bArr);
            }
            mz3Var.f405277h = ly3Var3;
        }
        return 0;
    }
}
