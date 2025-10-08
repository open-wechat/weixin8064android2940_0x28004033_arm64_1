package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ig4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f401571d;

    /* renamed from: e, reason: collision with root package name */
    public String f401572e;

    /* renamed from: f, reason: collision with root package name */
    public String f401573f;

    /* renamed from: g, reason: collision with root package name */
    public String f401574g;

    /* renamed from: h, reason: collision with root package name */
    public String f401575h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ig4)) {
            return false;
        }
        ig4 ig4Var = (ig4) fVar;
        return oy0.f.a(this.BaseResponse, ig4Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f401571d), Long.valueOf(ig4Var.f401571d)) && oy0.f.a(this.f401572e, ig4Var.f401572e) && oy0.f.a(this.f401573f, ig4Var.f401573f) && oy0.f.a(this.f401574g, ig4Var.f401574g) && oy0.f.a(this.f401575h, ig4Var.f401575h);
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
            aVar.h(2, this.f401571d);
            String str = this.f401572e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f401573f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f401574g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f401575h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f401571d);
            String str5 = this.f401572e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f401573f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f401574g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f401575h;
            return str8 != null ? i17 + gl5.a.j(6, str8) : i17;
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
        ig4 ig4Var = (ig4) objArr[1];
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
                    ig4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ig4Var.f401571d = aVar3.i(iIntValue);
                return 0;
            case 3:
                ig4Var.f401572e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ig4Var.f401573f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ig4Var.f401574g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ig4Var.f401575h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
