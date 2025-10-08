package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rv5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409349d;

    /* renamed from: e, reason: collision with root package name */
    public int f409350e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f409351f;

    /* renamed from: g, reason: collision with root package name */
    public String f409352g;

    /* renamed from: h, reason: collision with root package name */
    public int f409353h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rv5)) {
            return false;
        }
        rv5 rv5Var = (rv5) fVar;
        return oy0.f.a(this.BaseResponse, rv5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409349d), Integer.valueOf(rv5Var.f409349d)) && oy0.f.a(Integer.valueOf(this.f409350e), Integer.valueOf(rv5Var.f409350e)) && oy0.f.a(this.f409351f, rv5Var.f409351f) && oy0.f.a(this.f409352g, rv5Var.f409352g) && oy0.f.a(Integer.valueOf(this.f409353h), Integer.valueOf(rv5Var.f409353h));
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
            aVar.e(2, this.f409349d);
            aVar.e(3, this.f409350e);
            nh5 nh5Var = this.f409351f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f409351f.writeFields(aVar);
            }
            String str = this.f409352g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f409353h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409349d) + gl5.a.e(3, this.f409350e);
            nh5 nh5Var2 = this.f409351f;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(4, nh5Var2.computeSize());
            }
            String str2 = this.f409352g;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            return i17 + gl5.a.e(6, this.f409353h);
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
        rv5 rv5Var = (rv5) objArr[1];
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
                    rv5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                rv5Var.f409349d = aVar3.g(iIntValue);
                return 0;
            case 3:
                rv5Var.f409350e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    rv5Var.f409351f = nh5Var3;
                }
                return 0;
            case 5:
                rv5Var.f409352g = aVar3.k(iIntValue);
                return 0;
            case 6:
                rv5Var.f409353h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
