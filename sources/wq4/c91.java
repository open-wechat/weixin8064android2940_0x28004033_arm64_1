package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class c91 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public FinderContact f396238d;

    /* renamed from: e, reason: collision with root package name */
    public String f396239e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c91)) {
            return false;
        }
        c91 c91Var = (c91) fVar;
        return oy0.f.a(this.f396238d, c91Var.f396238d) && oy0.f.a(this.f396239e, c91Var.f396239e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            FinderContact finderContact = this.f396238d;
            if (finderContact != null) {
                aVar.i(1, finderContact.computeSize());
                this.f396238d.writeFields(aVar);
            }
            String str = this.f396239e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            FinderContact finderContact2 = this.f396238d;
            int i17 = finderContact2 != null ? 0 + gl5.a.i(1, finderContact2.computeSize()) : 0;
            String str2 = this.f396239e;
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
        c91 c91Var = (c91) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            c91Var.f396239e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            FinderContact finderContact3 = new FinderContact();
            if (bArr != null && bArr.length > 0) {
                finderContact3.parseFrom(bArr);
            }
            c91Var.f396238d = finderContact3;
        }
        return 0;
    }
}
