package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g53 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f399629d;

    /* renamed from: e, reason: collision with root package name */
    public int f399630e;

    /* renamed from: f, reason: collision with root package name */
    public String f399631f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g53)) {
            return false;
        }
        g53 g53Var = (g53) fVar;
        return oy0.f.a(this.BaseRequest, g53Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f399629d), Long.valueOf(g53Var.f399629d)) && oy0.f.a(Integer.valueOf(this.f399630e), Integer.valueOf(g53Var.f399630e)) && oy0.f.a(this.f399631f, g53Var.f399631f);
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
            aVar.h(2, this.f399629d);
            aVar.e(3, this.f399630e);
            String str = this.f399631f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f399629d) + gl5.a.e(3, this.f399630e);
            String str2 = this.f399631f;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        g53 g53Var = (g53) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                g53Var.f399629d = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                g53Var.f399630e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            g53Var.f399631f = aVar3.k(iIntValue);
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
            g53Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
