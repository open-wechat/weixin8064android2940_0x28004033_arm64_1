package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ts6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411015d;

    /* renamed from: e, reason: collision with root package name */
    public ss6 f411016e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ts6)) {
            return false;
        }
        ts6 ts6Var = (ts6) fVar;
        return oy0.f.a(this.f411015d, ts6Var.f411015d) && oy0.f.a(this.f411016e, ts6Var.f411016e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411015d;
            if (str != null) {
                aVar.j(1, str);
            }
            ss6 ss6Var = this.f411016e;
            if (ss6Var != null) {
                aVar.i(2, ss6Var.computeSize());
                this.f411016e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f411015d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            ss6 ss6Var2 = this.f411016e;
            return ss6Var2 != null ? iJ + gl5.a.i(2, ss6Var2.computeSize()) : iJ;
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
        ts6 ts6Var = (ts6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ts6Var.f411015d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ss6 ss6Var3 = new ss6();
            if (bArr != null && bArr.length > 0) {
                ss6Var3.parseFrom(bArr);
            }
            ts6Var.f411016e = ss6Var3;
        }
        return 0;
    }
}
