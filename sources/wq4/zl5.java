package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zl5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public h05 f416171d;

    /* renamed from: e */
    public String f416172e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zl5)) {
            return false;
        }
        zl5 zl5Var = (zl5) fVar;
        return oy0.f.a(this.f416171d, zl5Var.f416171d) && oy0.f.a(this.f416172e, zl5Var.f416172e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h05 h05Var = this.f416171d;
            if (h05Var != null) {
                aVar.i(1, h05Var.computeSize());
                this.f416171d.writeFields(aVar);
            }
            String str = this.f416172e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            h05 h05Var2 = this.f416171d;
            int i17 = h05Var2 != null ? 0 + gl5.a.i(1, h05Var2.computeSize()) : 0;
            String str2 = this.f416172e;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        zl5 zl5Var = (zl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            zl5Var.f416172e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            h05 h05Var3 = new h05();
            if (bArr != null && bArr.length > 0) {
                h05Var3.parseFrom(bArr);
            }
            zl5Var.f416171d = h05Var3;
        }
        return 0;
    }
}
