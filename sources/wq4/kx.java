package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kx extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f403526d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f403527e;

    /* renamed from: f, reason: collision with root package name */
    public int f403528f;

    /* renamed from: g, reason: collision with root package name */
    public String f403529g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kx)) {
            return false;
        }
        kx kxVar = (kx) fVar;
        return oy0.f.a(this.BaseResponse, kxVar.BaseResponse) && oy0.f.a(this.f403526d, kxVar.f403526d) && oy0.f.a(this.f403527e, kxVar.f403527e) && oy0.f.a(Integer.valueOf(this.f403528f), Integer.valueOf(kxVar.f403528f)) && oy0.f.a(this.f403529g, kxVar.f403529g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403526d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f403527e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f403528f);
            String str2 = this.f403529g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str3 = this.f403527e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f403528f);
            String str4 = this.f403529g;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        kx kxVar = (kx) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                kxVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                kxVar.f403527e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                kxVar.f403528f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            kxVar.f403529g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            lx lxVar = new lx();
            if (bArr3 != null && bArr3.length > 0) {
                lxVar.parseFrom(bArr3);
            }
            kxVar.f403526d.add(lxVar);
        }
        return 0;
    }
}
