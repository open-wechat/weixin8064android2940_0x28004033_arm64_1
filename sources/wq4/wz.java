package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wz extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413850d;

    /* renamed from: e, reason: collision with root package name */
    public String f413851e;

    /* renamed from: f, reason: collision with root package name */
    public String f413852f;

    /* renamed from: g, reason: collision with root package name */
    public int f413853g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f413854h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f413855i;

    /* renamed from: m, reason: collision with root package name */
    public int f413856m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wz)) {
            return false;
        }
        wz wzVar = (wz) fVar;
        return oy0.f.a(this.BaseResponse, wzVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413850d), Integer.valueOf(wzVar.f413850d)) && oy0.f.a(this.f413851e, wzVar.f413851e) && oy0.f.a(this.f413852f, wzVar.f413852f) && oy0.f.a(Integer.valueOf(this.f413853g), Integer.valueOf(wzVar.f413853g)) && oy0.f.a(this.f413854h, wzVar.f413854h) && oy0.f.a(Integer.valueOf(this.f413855i), Integer.valueOf(wzVar.f413855i)) && oy0.f.a(Integer.valueOf(this.f413856m), Integer.valueOf(wzVar.f413856m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413854h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f413850d);
            String str = this.f413851e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f413852f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f413853g);
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f413855i);
            aVar.e(8, this.f413856m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413850d);
            String str3 = this.f413851e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f413852f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.e(5, this.f413853g) + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f413855i) + gl5.a.e(8, this.f413856m);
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
        wz wzVar = (wz) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    wzVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                wzVar.f413850d = aVar3.g(iIntValue);
                return 0;
            case 3:
                wzVar.f413851e = aVar3.k(iIntValue);
                return 0;
            case 4:
                wzVar.f413852f = aVar3.k(iIntValue);
                return 0;
            case 5:
                wzVar.f413853g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    l96 l96Var = new l96();
                    if (bArr3 != null && bArr3.length > 0) {
                        l96Var.parseFrom(bArr3);
                    }
                    wzVar.f413854h.add(l96Var);
                }
                return 0;
            case 7:
                wzVar.f413855i = aVar3.g(iIntValue);
                return 0;
            case 8:
                wzVar.f413856m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
