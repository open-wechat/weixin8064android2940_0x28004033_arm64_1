package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ih5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f401587d;

    /* renamed from: e */
    public g86 f401588e;

    /* renamed from: f */
    public bs4 f401589f;

    /* renamed from: g */
    public float f401590g;

    /* renamed from: h */
    public long f401591h;

    /* renamed from: i */
    public gc0 f401592i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ih5)) {
            return false;
        }
        ih5 ih5Var = (ih5) fVar;
        return oy0.f.a(this.f401587d, ih5Var.f401587d) && oy0.f.a(this.f401588e, ih5Var.f401588e) && oy0.f.a(this.f401589f, ih5Var.f401589f) && oy0.f.a(Float.valueOf(this.f401590g), Float.valueOf(ih5Var.f401590g)) && oy0.f.a(Long.valueOf(this.f401591h), Long.valueOf(ih5Var.f401591h)) && oy0.f.a(this.f401592i, ih5Var.f401592i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401587d;
            if (str != null) {
                aVar.j(1, str);
            }
            g86 g86Var = this.f401588e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f401588e.writeFields(aVar);
            }
            bs4 bs4Var = this.f401589f;
            if (bs4Var != null) {
                aVar.i(3, bs4Var.computeSize());
                this.f401589f.writeFields(aVar);
            }
            aVar.d(4, this.f401590g);
            aVar.h(5, this.f401591h);
            gc0 gc0Var = this.f401592i;
            if (gc0Var != null) {
                aVar.i(8, gc0Var.computeSize());
                this.f401592i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401587d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            g86 g86Var2 = this.f401588e;
            if (g86Var2 != null) {
                iJ += gl5.a.i(2, g86Var2.computeSize());
            }
            bs4 bs4Var2 = this.f401589f;
            if (bs4Var2 != null) {
                iJ += gl5.a.i(3, bs4Var2.computeSize());
            }
            int iD = iJ + gl5.a.d(4, this.f401590g) + gl5.a.h(5, this.f401591h);
            gc0 gc0Var2 = this.f401592i;
            return gc0Var2 != null ? iD + gl5.a.i(8, gc0Var2.computeSize()) : iD;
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
        ih5 ih5Var = (ih5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ih5Var.f401587d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                g86 g86Var3 = new g86();
                if (bArr != null && bArr.length > 0) {
                    g86Var3.parseFrom(bArr);
                }
                ih5Var.f401588e = g86Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                bs4 bs4Var3 = new bs4();
                if (bArr2 != null && bArr2.length > 0) {
                    bs4Var3.parseFrom(bArr2);
                }
                ih5Var.f401589f = bs4Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            ih5Var.f401590g = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            ih5Var.f401591h = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 8) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            gc0 gc0Var3 = new gc0();
            if (bArr3 != null && bArr3.length > 0) {
                gc0Var3.parseFrom(bArr3);
            }
            ih5Var.f401592i = gc0Var3;
        }
        return 0;
    }
}
