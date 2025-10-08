package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bd3 extends df5 {

    /* renamed from: d */
    public String f395461d;

    /* renamed from: e */
    public int f395462e;

    /* renamed from: f */
    public String f395463f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bd3)) {
            return false;
        }
        bd3 bd3Var = (bd3) fVar;
        return oy0.f.a(this.BaseRequest, bd3Var.BaseRequest) && oy0.f.a(this.f395461d, bd3Var.f395461d) && oy0.f.a(Integer.valueOf(this.f395462e), Integer.valueOf(bd3Var.f395462e)) && oy0.f.a(this.f395463f, bd3Var.f395463f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f395461d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f395462e);
            String str2 = this.f395463f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f395461d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f395462e);
            String str4 = this.f395463f;
            return str4 != null ? iE + gl5.a.j(4, str4) : iE;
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
        bd3 bd3Var = (bd3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                bd3Var.f395461d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                bd3Var.f395462e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            bd3Var.f395463f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            bd3Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
