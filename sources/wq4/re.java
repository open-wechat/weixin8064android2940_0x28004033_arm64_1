package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class re extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f408981d;

    /* renamed from: e, reason: collision with root package name */
    public String f408982e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f408983f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof re)) {
            return false;
        }
        re reVar = (re) fVar;
        return oy0.f.a(this.BaseRequest, reVar.BaseRequest) && oy0.f.a(this.f408981d, reVar.f408981d) && oy0.f.a(this.f408982e, reVar.f408982e) && oy0.f.a(this.f408983f, reVar.f408983f);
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
            String str = this.f408981d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f408982e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, this.f408983f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f408981d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f408982e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.g(4, 8, this.f408983f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408983f.clear();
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
        re reVar = (re) objArr[1];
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
                reVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            reVar.f408981d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            reVar.f408982e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            uq4 uq4Var = new uq4();
            if (bArr3 != null && bArr3.length > 0) {
                uq4Var.parseFrom(bArr3);
            }
            reVar.f408983f.add(uq4Var);
        }
        return 0;
    }
}
