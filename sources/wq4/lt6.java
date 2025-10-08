package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class lt6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f404401d;

    /* renamed from: e */
    public String f404402e;

    /* renamed from: f */
    public pt6 f404403f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lt6)) {
            return false;
        }
        lt6 lt6Var = (lt6) fVar;
        return oy0.f.a(Integer.valueOf(this.f404401d), Integer.valueOf(lt6Var.f404401d)) && oy0.f.a(this.f404402e, lt6Var.f404402e) && oy0.f.a(this.f404403f, lt6Var.f404403f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404401d);
            String str = this.f404402e;
            if (str != null) {
                aVar.j(2, str);
            }
            pt6 pt6Var = this.f404403f;
            if (pt6Var != null) {
                aVar.i(3, pt6Var.computeSize());
                this.f404403f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404401d) + 0;
            String str2 = this.f404402e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            pt6 pt6Var2 = this.f404403f;
            return pt6Var2 != null ? iE + gl5.a.i(3, pt6Var2.computeSize()) : iE;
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
        lt6 lt6Var = (lt6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lt6Var.f404401d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lt6Var.f404402e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            pt6 pt6Var3 = new pt6();
            if (bArr != null && bArr.length > 0) {
                pt6Var3.parseFrom(bArr);
            }
            lt6Var.f404403f = pt6Var3;
        }
        return 0;
    }
}
