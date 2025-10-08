package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class j63 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402115d;

    /* renamed from: e, reason: collision with root package name */
    public String f402116e;

    /* renamed from: f, reason: collision with root package name */
    public String f402117f;

    /* renamed from: g, reason: collision with root package name */
    public int f402118g;

    /* renamed from: h, reason: collision with root package name */
    public String f402119h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j63)) {
            return false;
        }
        j63 j63Var = (j63) fVar;
        return oy0.f.a(this.BaseResponse, j63Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402115d), Integer.valueOf(j63Var.f402115d)) && oy0.f.a(this.f402116e, j63Var.f402116e) && oy0.f.a(this.f402117f, j63Var.f402117f) && oy0.f.a(Integer.valueOf(this.f402118g), Integer.valueOf(j63Var.f402118g)) && oy0.f.a(this.f402119h, j63Var.f402119h);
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
            aVar.e(2, this.f402115d);
            String str = this.f402116e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402117f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f402118g);
            String str3 = this.f402119h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402115d);
            String str4 = this.f402116e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f402117f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            int iE = i17 + gl5.a.e(5, this.f402118g);
            String str6 = this.f402119h;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
        j63 j63Var = (j63) objArr[1];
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
                    j63Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                j63Var.f402115d = aVar3.g(iIntValue);
                return 0;
            case 3:
                j63Var.f402116e = aVar3.k(iIntValue);
                return 0;
            case 4:
                j63Var.f402117f = aVar3.k(iIntValue);
                return 0;
            case 5:
                j63Var.f402118g = aVar3.g(iIntValue);
                return 0;
            case 6:
                j63Var.f402119h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
