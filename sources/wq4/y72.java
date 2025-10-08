package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y72 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public FinderContact f414971d;

    /* renamed from: e */
    public String f414972e;

    /* renamed from: f */
    public int f414973f;

    /* renamed from: g */
    public long f414974g;

    /* renamed from: h */
    public lq2 f414975h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y72)) {
            return false;
        }
        y72 y72Var = (y72) fVar;
        return oy0.f.a(this.f414971d, y72Var.f414971d) && oy0.f.a(this.f414972e, y72Var.f414972e) && oy0.f.a(Integer.valueOf(this.f414973f), Integer.valueOf(y72Var.f414973f)) && oy0.f.a(Long.valueOf(this.f414974g), Long.valueOf(y72Var.f414974g)) && oy0.f.a(this.f414975h, y72Var.f414975h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            FinderContact finderContact = this.f414971d;
            if (finderContact != null) {
                aVar.i(1, finderContact.computeSize());
                this.f414971d.writeFields(aVar);
            }
            String str = this.f414972e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414973f);
            aVar.h(4, this.f414974g);
            lq2 lq2Var = this.f414975h;
            if (lq2Var != null) {
                aVar.i(5, lq2Var.computeSize());
                this.f414975h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            FinderContact finderContact2 = this.f414971d;
            int i17 = finderContact2 != null ? 0 + gl5.a.i(1, finderContact2.computeSize()) : 0;
            String str2 = this.f414972e;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f414973f) + gl5.a.h(4, this.f414974g);
            lq2 lq2Var2 = this.f414975h;
            return lq2Var2 != null ? iE + gl5.a.i(5, lq2Var2.computeSize()) : iE;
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
        y72 y72Var = (y72) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                FinderContact finderContact3 = new FinderContact();
                if (bArr != null && bArr.length > 0) {
                    finderContact3.parseFrom(bArr);
                }
                y72Var.f414971d = finderContact3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            y72Var.f414972e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            y72Var.f414973f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            y72Var.f414974g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            lq2 lq2Var3 = new lq2();
            if (bArr2 != null && bArr2.length > 0) {
                lq2Var3.parseFrom(bArr2);
            }
            y72Var.f414975h = lq2Var3;
        }
        return 0;
    }
}
