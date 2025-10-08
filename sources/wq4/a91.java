package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a91 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public FinderContact f394547d;

    /* renamed from: e */
    public String f394548e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a91)) {
            return false;
        }
        a91 a91Var = (a91) fVar;
        return oy0.f.a(this.f394547d, a91Var.f394547d) && oy0.f.a(this.f394548e, a91Var.f394548e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            FinderContact finderContact = this.f394547d;
            if (finderContact != null) {
                aVar.i(1, finderContact.computeSize());
                this.f394547d.writeFields(aVar);
            }
            String str = this.f394548e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            FinderContact finderContact2 = this.f394547d;
            int i17 = finderContact2 != null ? 0 + gl5.a.i(1, finderContact2.computeSize()) : 0;
            String str2 = this.f394548e;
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
        a91 a91Var = (a91) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            a91Var.f394548e = aVar3.k(iIntValue);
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
            a91Var.f394547d = finderContact3;
        }
        return 0;
    }
}
