package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cf extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396352d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f396353e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cf)) {
            return false;
        }
        cf cfVar = (cf) fVar;
        return oy0.f.a(this.BaseRequest, cfVar.BaseRequest) && oy0.f.a(this.f396352d, cfVar.f396352d) && oy0.f.a(this.f396353e, cfVar.f396353e);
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
            String str = this.f396352d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f396353e);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f396352d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.g(3, 1, this.f396353e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f396353e.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        cf cfVar = (cf) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                cfVar.f396352d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            cfVar.f396353e.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr2 != null && bArr2.length > 0) {
                jdVar3.parseFrom(bArr2);
            }
            cfVar.BaseRequest = jdVar3;
        }
        return 0;
    }
}
