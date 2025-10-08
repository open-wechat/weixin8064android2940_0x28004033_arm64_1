package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class y83 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414990d;

    /* renamed from: e, reason: collision with root package name */
    public long f414991e;

    /* renamed from: f, reason: collision with root package name */
    public String f414992f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y83)) {
            return false;
        }
        y83 y83Var = (y83) fVar;
        return oy0.f.a(this.BaseRequest, y83Var.BaseRequest) && oy0.f.a(this.f414990d, y83Var.f414990d) && oy0.f.a(Long.valueOf(this.f414991e), Long.valueOf(y83Var.f414991e)) && oy0.f.a(this.f414992f, y83Var.f414992f);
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
            String str = this.f414990d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f414991e);
            String str2 = this.f414992f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f414990d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iH = i17 + gl5.a.h(3, this.f414991e);
            String str4 = this.f414992f;
            return str4 != null ? iH + gl5.a.j(4, str4) : iH;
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
        y83 y83Var = (y83) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                y83Var.f414990d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                y83Var.f414991e = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            y83Var.f414992f = aVar3.k(iIntValue);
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
            y83Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
