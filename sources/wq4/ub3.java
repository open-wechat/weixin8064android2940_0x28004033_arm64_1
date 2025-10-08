package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ub3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411471d;

    /* renamed from: e, reason: collision with root package name */
    public String f411472e;

    /* renamed from: f, reason: collision with root package name */
    public int f411473f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ub3)) {
            return false;
        }
        ub3 ub3Var = (ub3) fVar;
        return oy0.f.a(this.BaseRequest, ub3Var.BaseRequest) && oy0.f.a(this.f411471d, ub3Var.f411471d) && oy0.f.a(this.f411472e, ub3Var.f411472e) && oy0.f.a(Integer.valueOf(this.f411473f), Integer.valueOf(ub3Var.f411473f));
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
            String str = this.f411471d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f411472e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f411473f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f411471d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f411472e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.e(4, this.f411473f);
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
        ub3 ub3Var = (ub3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                ub3Var.f411471d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                ub3Var.f411472e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            ub3Var.f411473f = aVar3.g(iIntValue);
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
            ub3Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
