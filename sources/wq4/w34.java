package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w34 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413126d;

    /* renamed from: e, reason: collision with root package name */
    public String f413127e;

    /* renamed from: f, reason: collision with root package name */
    public String f413128f;

    /* renamed from: g, reason: collision with root package name */
    public String f413129g;

    /* renamed from: h, reason: collision with root package name */
    public int f413130h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w34)) {
            return false;
        }
        w34 w34Var = (w34) fVar;
        return oy0.f.a(this.BaseResponse, w34Var.BaseResponse) && oy0.f.a(this.f413126d, w34Var.f413126d) && oy0.f.a(this.f413127e, w34Var.f413127e) && oy0.f.a(this.f413128f, w34Var.f413128f) && oy0.f.a(this.f413129g, w34Var.f413129g) && oy0.f.a(Integer.valueOf(this.f413130h), Integer.valueOf(w34Var.f413130h));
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
            String str = this.f413126d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413127e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413128f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f413129g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f413130h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f413126d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f413127e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f413128f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f413129g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            return i17 + gl5.a.e(6, this.f413130h);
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
        w34 w34Var = (w34) objArr[1];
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
                    w34Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                w34Var.f413126d = aVar3.k(iIntValue);
                return 0;
            case 3:
                w34Var.f413127e = aVar3.k(iIntValue);
                return 0;
            case 4:
                w34Var.f413128f = aVar3.k(iIntValue);
                return 0;
            case 5:
                w34Var.f413129g = aVar3.k(iIntValue);
                return 0;
            case 6:
                w34Var.f413130h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
