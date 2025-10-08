package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a82 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public FinderContact f394520d;

    /* renamed from: e */
    public int f394521e;

    /* renamed from: f */
    public long f394522f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a82)) {
            return false;
        }
        a82 a82Var = (a82) fVar;
        return oy0.f.a(this.f394520d, a82Var.f394520d) && oy0.f.a(Integer.valueOf(this.f394521e), Integer.valueOf(a82Var.f394521e)) && oy0.f.a(Long.valueOf(this.f394522f), Long.valueOf(a82Var.f394522f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            FinderContact finderContact = this.f394520d;
            if (finderContact != null) {
                aVar.i(1, finderContact.computeSize());
                this.f394520d.writeFields(aVar);
            }
            aVar.e(2, this.f394521e);
            aVar.h(3, this.f394522f);
            return 0;
        }
        if (i16 == 1) {
            FinderContact finderContact2 = this.f394520d;
            return (finderContact2 != null ? 0 + gl5.a.i(1, finderContact2.computeSize()) : 0) + gl5.a.e(2, this.f394521e) + gl5.a.h(3, this.f394522f);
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
        a82 a82Var = (a82) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                a82Var.f394521e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            a82Var.f394522f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            FinderContact finderContact3 = new FinderContact();
            if (bArr != null && bArr.length > 0) {
                finderContact3.parseFrom(bArr);
            }
            a82Var.f394520d = finderContact3;
        }
        return 0;
    }
}
