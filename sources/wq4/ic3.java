package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ic3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401478d;

    /* renamed from: e, reason: collision with root package name */
    public String f401479e;

    /* renamed from: f, reason: collision with root package name */
    public String f401480f;

    /* renamed from: g, reason: collision with root package name */
    public String f401481g;

    /* renamed from: h, reason: collision with root package name */
    public String f401482h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ic3)) {
            return false;
        }
        ic3 ic3Var = (ic3) fVar;
        return oy0.f.a(this.BaseResponse, ic3Var.BaseResponse) && oy0.f.a(this.f401478d, ic3Var.f401478d) && oy0.f.a(this.f401479e, ic3Var.f401479e) && oy0.f.a(this.f401480f, ic3Var.f401480f) && oy0.f.a(this.f401481g, ic3Var.f401481g) && oy0.f.a(this.f401482h, ic3Var.f401482h);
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
            String str = this.f401478d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401479e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f401480f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401481g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f401482h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str6 = this.f401478d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f401479e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f401480f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f401481g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f401482h;
            return str10 != null ? i17 + gl5.a.j(6, str10) : i17;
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
        ic3 ic3Var = (ic3) objArr[1];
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
                    ic3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ic3Var.f401478d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ic3Var.f401479e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ic3Var.f401480f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ic3Var.f401481g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ic3Var.f401482h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
