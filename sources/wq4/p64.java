package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p64 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407148d;

    /* renamed from: e, reason: collision with root package name */
    public int f407149e;

    /* renamed from: f, reason: collision with root package name */
    public int f407150f;

    /* renamed from: g, reason: collision with root package name */
    public int f407151g;

    /* renamed from: h, reason: collision with root package name */
    public String f407152h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f407153i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p64)) {
            return false;
        }
        p64 p64Var = (p64) fVar;
        return oy0.f.a(this.BaseResponse, p64Var.BaseResponse) && oy0.f.a(this.f407148d, p64Var.f407148d) && oy0.f.a(Integer.valueOf(this.f407149e), Integer.valueOf(p64Var.f407149e)) && oy0.f.a(Integer.valueOf(this.f407150f), Integer.valueOf(p64Var.f407150f)) && oy0.f.a(Integer.valueOf(this.f407151g), Integer.valueOf(p64Var.f407151g)) && oy0.f.a(this.f407152h, p64Var.f407152h) && oy0.f.a(this.f407153i, p64Var.f407153i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407153i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f407148d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f407149e);
            aVar.e(4, this.f407150f);
            aVar.e(5, this.f407151g);
            String str2 = this.f407152h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f407148d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f407149e) + gl5.a.e(4, this.f407150f) + gl5.a.e(5, this.f407151g);
            String str4 = this.f407152h;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            return iE + gl5.a.g(7, 8, linkedList);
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
        p64 p64Var = (p64) objArr[1];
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
                    p64Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                p64Var.f407148d = aVar3.k(iIntValue);
                return 0;
            case 3:
                p64Var.f407149e = aVar3.g(iIntValue);
                return 0;
            case 4:
                p64Var.f407150f = aVar3.g(iIntValue);
                return 0;
            case 5:
                p64Var.f407151g = aVar3.g(iIntValue);
                return 0;
            case 6:
                p64Var.f407152h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    n64 n64Var = new n64();
                    if (bArr3 != null && bArr3.length > 0) {
                        n64Var.parseFrom(bArr3);
                    }
                    p64Var.f407153i.add(n64Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
