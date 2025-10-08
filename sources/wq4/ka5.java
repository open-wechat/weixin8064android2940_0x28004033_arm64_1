package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ka5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f403004d;

    /* renamed from: e */
    public String f403005e;

    /* renamed from: f */
    public String f403006f;

    /* renamed from: g */
    public la5 f403007g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ka5)) {
            return false;
        }
        ka5 ka5Var = (ka5) fVar;
        return oy0.f.a(this.f403004d, ka5Var.f403004d) && oy0.f.a(this.f403005e, ka5Var.f403005e) && oy0.f.a(this.f403006f, ka5Var.f403006f) && oy0.f.a(this.f403007g, ka5Var.f403007g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403004d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403005e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403006f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            la5 la5Var = this.f403007g;
            if (la5Var != null) {
                aVar.i(4, la5Var.computeSize());
                this.f403007g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f403004d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f403005e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f403006f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            la5 la5Var2 = this.f403007g;
            return la5Var2 != null ? iJ + gl5.a.i(4, la5Var2.computeSize()) : iJ;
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
        ka5 ka5Var = (ka5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ka5Var.f403004d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ka5Var.f403005e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ka5Var.f403006f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            la5 la5Var3 = new la5();
            if (bArr != null && bArr.length > 0) {
                la5Var3.parseFrom(bArr);
            }
            ka5Var.f403007g = la5Var3;
        }
        return 0;
    }
}
