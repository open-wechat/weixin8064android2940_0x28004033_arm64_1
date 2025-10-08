package xg3;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class b1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f423404d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f423405e;

    /* renamed from: f, reason: collision with root package name */
    public String f423406f;

    /* renamed from: g, reason: collision with root package name */
    public String f423407g;

    /* renamed from: h, reason: collision with root package name */
    public int f423408h;

    /* renamed from: i, reason: collision with root package name */
    public int f423409i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) fVar;
        return oy0.f.a(this.BaseResponse, b1Var.BaseResponse) && oy0.f.a(this.f423404d, b1Var.f423404d) && oy0.f.a(Boolean.valueOf(this.f423405e), Boolean.valueOf(b1Var.f423405e)) && oy0.f.a(this.f423406f, b1Var.f423406f) && oy0.f.a(this.f423407g, b1Var.f423407g) && oy0.f.a(Integer.valueOf(this.f423408h), Integer.valueOf(b1Var.f423408h)) && oy0.f.a(Integer.valueOf(this.f423409i), Integer.valueOf(b1Var.f423409i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f423404d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f423405e);
            String str2 = this.f423406f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f423407g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f423408h);
            aVar.e(7, this.f423409i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f423404d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iA = i17 + gl5.a.a(3, this.f423405e);
            String str5 = this.f423406f;
            if (str5 != null) {
                iA += gl5.a.j(4, str5);
            }
            String str6 = this.f423407g;
            if (str6 != null) {
                iA += gl5.a.j(5, str6);
            }
            return iA + gl5.a.e(6, this.f423408h) + gl5.a.e(7, this.f423409i);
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
        b1 b1Var = (b1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    b1Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                b1Var.f423404d = aVar3.k(iIntValue);
                return 0;
            case 3:
                b1Var.f423405e = aVar3.c(iIntValue);
                return 0;
            case 4:
                b1Var.f423406f = aVar3.k(iIntValue);
                return 0;
            case 5:
                b1Var.f423407g = aVar3.k(iIntValue);
                return 0;
            case 6:
                b1Var.f423408h = aVar3.g(iIntValue);
                return 0;
            case 7:
                b1Var.f423409i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
