package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g50 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399626d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399627e;

    /* renamed from: f, reason: collision with root package name */
    public String f399628f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g50)) {
            return false;
        }
        g50 g50Var = (g50) fVar;
        return oy0.f.a(this.BaseRequest, g50Var.BaseRequest) && oy0.f.a(this.f399626d, g50Var.f399626d) && oy0.f.a(this.f399627e, g50Var.f399627e) && oy0.f.a(this.f399628f, g50Var.f399628f);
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
            com.tencent.mm.protobuf.g gVar = this.f399626d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f399627e;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            String str = this.f399628f;
            if (str != null) {
                aVar.j(101, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar3 = this.f399626d;
            if (gVar3 != null) {
                i17 += gl5.a.b(2, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f399627e;
            if (gVar4 != null) {
                i17 += gl5.a.b(3, gVar4);
            }
            String str2 = this.f399628f;
            return str2 != null ? i17 + gl5.a.j(101, str2) : i17;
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
        g50 g50Var = (g50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                g50Var.f399626d = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                g50Var.f399627e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 101) {
                return -1;
            }
            g50Var.f399628f = aVar3.k(iIntValue);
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
            g50Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
