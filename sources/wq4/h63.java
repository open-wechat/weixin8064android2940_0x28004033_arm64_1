package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h63 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400562d;

    /* renamed from: e, reason: collision with root package name */
    public String f400563e;

    /* renamed from: f, reason: collision with root package name */
    public int f400564f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f400565g;

    /* renamed from: h, reason: collision with root package name */
    public int f400566h;

    /* renamed from: i, reason: collision with root package name */
    public a86 f400567i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h63)) {
            return false;
        }
        h63 h63Var = (h63) fVar;
        return oy0.f.a(this.BaseResponse, h63Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400562d), Integer.valueOf(h63Var.f400562d)) && oy0.f.a(this.f400563e, h63Var.f400563e) && oy0.f.a(Integer.valueOf(this.f400564f), Integer.valueOf(h63Var.f400564f)) && oy0.f.a(Boolean.valueOf(this.f400565g), Boolean.valueOf(h63Var.f400565g)) && oy0.f.a(Integer.valueOf(this.f400566h), Integer.valueOf(h63Var.f400566h)) && oy0.f.a(this.f400567i, h63Var.f400567i);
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
            aVar.e(2, this.f400562d);
            String str = this.f400563e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f400564f);
            aVar.a(5, this.f400565g);
            aVar.e(6, this.f400566h);
            a86 a86Var = this.f400567i;
            if (a86Var != null) {
                aVar.i(7, a86Var.computeSize());
                this.f400567i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400562d);
            String str2 = this.f400563e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iE = i17 + gl5.a.e(4, this.f400564f) + gl5.a.a(5, this.f400565g) + gl5.a.e(6, this.f400566h);
            a86 a86Var2 = this.f400567i;
            return a86Var2 != null ? iE + gl5.a.i(7, a86Var2.computeSize()) : iE;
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
        h63 h63Var = (h63) objArr[1];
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
                    h63Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                h63Var.f400562d = aVar3.g(iIntValue);
                return 0;
            case 3:
                h63Var.f400563e = aVar3.k(iIntValue);
                return 0;
            case 4:
                h63Var.f400564f = aVar3.g(iIntValue);
                return 0;
            case 5:
                h63Var.f400565g = aVar3.c(iIntValue);
                return 0;
            case 6:
                h63Var.f400566h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    a86 a86Var3 = new a86();
                    if (bArr2 != null && bArr2.length > 0) {
                        a86Var3.parseFrom(bArr2);
                    }
                    h63Var.f400567i = a86Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
