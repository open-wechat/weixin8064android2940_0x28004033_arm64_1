package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class or4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public rr4 f406751d;

    /* renamed from: e, reason: collision with root package name */
    public String f406752e;

    /* renamed from: f, reason: collision with root package name */
    public String f406753f;

    /* renamed from: g, reason: collision with root package name */
    public String f406754g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f406755h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f406756i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof or4)) {
            return false;
        }
        or4 or4Var = (or4) fVar;
        return oy0.f.a(this.BaseResponse, or4Var.BaseResponse) && oy0.f.a(this.f406751d, or4Var.f406751d) && oy0.f.a(this.f406752e, or4Var.f406752e) && oy0.f.a(this.f406753f, or4Var.f406753f) && oy0.f.a(this.f406754g, or4Var.f406754g) && oy0.f.a(this.f406755h, or4Var.f406755h) && oy0.f.a(Integer.valueOf(this.f406756i), Integer.valueOf(or4Var.f406756i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406755h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            rr4 rr4Var = this.f406751d;
            if (rr4Var != null) {
                aVar.i(2, rr4Var.computeSize());
                this.f406751d.writeFields(aVar);
            }
            String str = this.f406752e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f406753f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f406754g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f406756i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            rr4 rr4Var2 = this.f406751d;
            if (rr4Var2 != null) {
                i17 += gl5.a.i(2, rr4Var2.computeSize());
            }
            String str4 = this.f406752e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f406753f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f406754g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            return i17 + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f406756i);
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
        or4 or4Var = (or4) objArr[1];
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
                    or4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rr4 rr4Var3 = new rr4();
                    if (bArr3 != null && bArr3.length > 0) {
                        rr4Var3.parseFrom(bArr3);
                    }
                    or4Var.f406751d = rr4Var3;
                }
                return 0;
            case 3:
                or4Var.f406752e = aVar3.k(iIntValue);
                return 0;
            case 4:
                or4Var.f406753f = aVar3.k(iIntValue);
                return 0;
            case 5:
                or4Var.f406754g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    or4 or4Var2 = new or4();
                    if (bArr4 != null && bArr4.length > 0) {
                        or4Var2.parseFrom(bArr4);
                    }
                    or4Var.f406755h.add(or4Var2);
                }
                return 0;
            case 7:
                or4Var.f406756i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
