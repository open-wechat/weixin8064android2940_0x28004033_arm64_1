package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hg4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400780d;

    /* renamed from: e, reason: collision with root package name */
    public i72 f400781e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hg4)) {
            return false;
        }
        hg4 hg4Var = (hg4) fVar;
        return oy0.f.a(this.f400780d, hg4Var.f400780d) && oy0.f.a(this.f400781e, hg4Var.f400781e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400780d;
            if (str != null) {
                aVar.j(1, str);
            }
            i72 i72Var = this.f400781e;
            if (i72Var != null) {
                aVar.i(2, i72Var.computeSize());
                this.f400781e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f400780d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            i72 i72Var2 = this.f400781e;
            return i72Var2 != null ? iJ + gl5.a.i(2, i72Var2.computeSize()) : iJ;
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
        hg4 hg4Var = (hg4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hg4Var.f400780d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            i72 i72Var3 = new i72();
            if (bArr != null && bArr.length > 0) {
                i72Var3.parseFrom(bArr);
            }
            hg4Var.f400781e = i72Var3;
        }
        return 0;
    }
}
