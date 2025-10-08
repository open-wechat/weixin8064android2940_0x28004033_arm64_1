package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jp extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f402606d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public hp f402607e;

    /* renamed from: f, reason: collision with root package name */
    public int f402608f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jp)) {
            return false;
        }
        jp jpVar = (jp) fVar;
        return oy0.f.a(this.BaseRequest, jpVar.BaseRequest) && oy0.f.a(this.f402606d, jpVar.f402606d) && oy0.f.a(this.f402607e, jpVar.f402607e) && oy0.f.a(Integer.valueOf(this.f402608f), Integer.valueOf(jpVar.f402608f));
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
            aVar.g(2, 2, this.f402606d);
            hp hpVar = this.f402607e;
            if (hpVar != null) {
                aVar.i(3, hpVar.computeSize());
                this.f402607e.writeFields(aVar);
            }
            aVar.e(4, this.f402608f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 2, this.f402606d);
            hp hpVar2 = this.f402607e;
            if (hpVar2 != null) {
                i17 += gl5.a.i(3, hpVar2.computeSize());
            }
            return i17 + gl5.a.e(4, this.f402608f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f402606d.clear();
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
        jp jpVar = (jp) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                jpVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            jpVar.f402606d.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            jpVar.f402608f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            hp hpVar3 = new hp();
            if (bArr3 != null && bArr3.length > 0) {
                hpVar3.parseFrom(bArr3);
            }
            jpVar.f402607e = hpVar3;
        }
        return 0;
    }
}
