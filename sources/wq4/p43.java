package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p43 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f407061d;

    /* renamed from: e, reason: collision with root package name */
    public String f407062e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f407063f;

    /* renamed from: g, reason: collision with root package name */
    public long f407064g;

    /* renamed from: h, reason: collision with root package name */
    public String f407065h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f407066i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public y50 f407067m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p43)) {
            return false;
        }
        p43 p43Var = (p43) fVar;
        return oy0.f.a(this.BaseResponse, p43Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f407061d), Long.valueOf(p43Var.f407061d)) && oy0.f.a(this.f407062e, p43Var.f407062e) && oy0.f.a(Boolean.valueOf(this.f407063f), Boolean.valueOf(p43Var.f407063f)) && oy0.f.a(Long.valueOf(this.f407064g), Long.valueOf(p43Var.f407064g)) && oy0.f.a(this.f407065h, p43Var.f407065h) && oy0.f.a(this.f407066i, p43Var.f407066i) && oy0.f.a(this.f407067m, p43Var.f407067m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407066i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.h(2, this.f407061d);
            String str = this.f407062e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f407063f);
            aVar.h(5, this.f407064g);
            String str2 = this.f407065h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList);
            y50 y50Var = this.f407067m;
            if (y50Var != null) {
                aVar.i(8, y50Var.computeSize());
                this.f407067m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f407061d);
            String str3 = this.f407062e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iA = i17 + gl5.a.a(4, this.f407063f) + gl5.a.h(5, this.f407064g);
            String str4 = this.f407065h;
            if (str4 != null) {
                iA += gl5.a.j(6, str4);
            }
            int iG = iA + gl5.a.g(7, 8, linkedList);
            y50 y50Var2 = this.f407067m;
            return y50Var2 != null ? iG + gl5.a.i(8, y50Var2.computeSize()) : iG;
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
        p43 p43Var = (p43) objArr[1];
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
                    p43Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                p43Var.f407061d = aVar3.i(iIntValue);
                return 0;
            case 3:
                p43Var.f407062e = aVar3.k(iIntValue);
                return 0;
            case 4:
                p43Var.f407063f = aVar3.c(iIntValue);
                return 0;
            case 5:
                p43Var.f407064g = aVar3.i(iIntValue);
                return 0;
            case 6:
                p43Var.f407065h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fr frVar = new fr();
                    if (bArr3 != null && bArr3.length > 0) {
                        frVar.parseFrom(bArr3);
                    }
                    p43Var.f407066i.add(frVar);
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    y50 y50Var3 = new y50();
                    if (bArr4 != null && bArr4.length > 0) {
                        y50Var3.parseFrom(bArr4);
                    }
                    p43Var.f407067m = y50Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
