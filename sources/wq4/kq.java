package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kq extends df5 {

    /* renamed from: d */
    public int f403344d;

    /* renamed from: e */
    public int f403345e;

    /* renamed from: f */
    public String f403346f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kq)) {
            return false;
        }
        kq kqVar = (kq) fVar;
        return oy0.f.a(this.BaseRequest, kqVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f403344d), Integer.valueOf(kqVar.f403344d)) && oy0.f.a(Integer.valueOf(this.f403345e), Integer.valueOf(kqVar.f403345e)) && oy0.f.a(this.f403346f, kqVar.f403346f);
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
            aVar.e(2, this.f403344d);
            aVar.e(3, this.f403345e);
            String str = this.f403346f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403344d) + gl5.a.e(3, this.f403345e);
            String str2 = this.f403346f;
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
        kq kqVar = (kq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                kqVar.f403344d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                kqVar.f403345e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            kqVar.f403346f = aVar3.k(iIntValue);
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
            kqVar.BaseRequest = jdVar3;
        }
        return 0;
    }
}
