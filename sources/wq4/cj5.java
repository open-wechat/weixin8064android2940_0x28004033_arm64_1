package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cj5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public cd f396457d;

    /* renamed from: e, reason: collision with root package name */
    public String f396458e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f396459f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f396460g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cj5)) {
            return false;
        }
        cj5 cj5Var = (cj5) fVar;
        return oy0.f.a(this.BaseRequest, cj5Var.BaseRequest) && oy0.f.a(this.f396457d, cj5Var.f396457d) && oy0.f.a(this.f396458e, cj5Var.f396458e) && oy0.f.a(this.f396459f, cj5Var.f396459f) && oy0.f.a(Integer.valueOf(this.f396460g), Integer.valueOf(cj5Var.f396460g));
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
            cd cdVar = this.f396457d;
            if (cdVar != null) {
                aVar.i(2, cdVar.computeSize());
                this.f396457d.writeFields(aVar);
            }
            String str = this.f396458e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 1, this.f396459f);
            aVar.e(5, this.f396460g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            cd cdVar2 = this.f396457d;
            if (cdVar2 != null) {
                i17 += gl5.a.i(2, cdVar2.computeSize());
            }
            String str2 = this.f396458e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.g(4, 1, this.f396459f) + gl5.a.e(5, this.f396460g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f396459f.clear();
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
        cj5 cj5Var = (cj5) objArr[1];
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
                cj5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                cj5Var.f396458e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                cj5Var.f396459f.add(aVar3.k(iIntValue));
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            cj5Var.f396460g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            cd cdVar3 = new cd();
            if (bArr3 != null && bArr3.length > 0) {
                cdVar3.parseFrom(bArr3);
            }
            cj5Var.f396457d = cdVar3;
        }
        return 0;
    }
}
