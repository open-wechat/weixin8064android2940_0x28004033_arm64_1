package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f402867d;

    /* renamed from: e */
    public String f402868e;

    /* renamed from: f */
    public String f402869f;

    /* renamed from: g */
    public ro4 f402870g;

    /* renamed from: h */
    public String f402871h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) fVar;
        return oy0.f.a(this.f402867d, k4Var.f402867d) && oy0.f.a(this.f402868e, k4Var.f402868e) && oy0.f.a(this.f402869f, k4Var.f402869f) && oy0.f.a(this.f402870g, k4Var.f402870g) && oy0.f.a(this.f402871h, k4Var.f402871h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402867d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402868e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402869f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            ro4 ro4Var = this.f402870g;
            if (ro4Var != null) {
                aVar.i(4, ro4Var.computeSize());
                this.f402870g.writeFields(aVar);
            }
            String str4 = this.f402871h;
            if (str4 != null) {
                aVar.j(100, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f402867d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f402868e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f402869f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            ro4 ro4Var2 = this.f402870g;
            if (ro4Var2 != null) {
                iJ += gl5.a.i(4, ro4Var2.computeSize());
            }
            String str8 = this.f402871h;
            return str8 != null ? iJ + gl5.a.j(100, str8) : iJ;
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
        k4 k4Var = (k4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            k4Var.f402867d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            k4Var.f402868e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            k4Var.f402869f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 100) {
                return -1;
            }
            k4Var.f402871h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ro4 ro4Var3 = new ro4();
            if (bArr != null && bArr.length > 0) {
                ro4Var3.parseFrom(bArr);
            }
            k4Var.f402870g = ro4Var3;
        }
        return 0;
    }
}
