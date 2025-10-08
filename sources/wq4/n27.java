package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n27 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405340d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405341e;

    /* renamed from: f, reason: collision with root package name */
    public String f405342f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n27)) {
            return false;
        }
        n27 n27Var = (n27) fVar;
        return oy0.f.a(this.BaseRequest, n27Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f405340d), Integer.valueOf(n27Var.f405340d)) && oy0.f.a(this.f405341e, n27Var.f405341e) && oy0.f.a(this.f405342f, n27Var.f405342f);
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
            aVar.e(2, this.f405340d);
            com.tencent.mm.protobuf.g gVar = this.f405341e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            String str = this.f405342f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405340d);
            com.tencent.mm.protobuf.g gVar2 = this.f405341e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            String str2 = this.f405342f;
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
        n27 n27Var = (n27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                n27Var.f405340d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                n27Var.f405341e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            n27Var.f405342f = aVar3.k(iIntValue);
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
            n27Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
