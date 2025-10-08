package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class gd3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f399828d = false;

    /* renamed from: e, reason: collision with root package name */
    public String f399829e;

    /* renamed from: f, reason: collision with root package name */
    public String f399830f;

    /* renamed from: g, reason: collision with root package name */
    public String f399831g;

    /* renamed from: h, reason: collision with root package name */
    public String f399832h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gd3)) {
            return false;
        }
        gd3 gd3Var = (gd3) fVar;
        return oy0.f.a(this.BaseResponse, gd3Var.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f399828d), Boolean.valueOf(gd3Var.f399828d)) && oy0.f.a(this.f399829e, gd3Var.f399829e) && oy0.f.a(this.f399830f, gd3Var.f399830f) && oy0.f.a(this.f399831g, gd3Var.f399831g) && oy0.f.a(this.f399832h, gd3Var.f399832h);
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
            aVar.a(2, this.f399828d);
            String str = this.f399829e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399830f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f399831g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f399832h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.a(2, this.f399828d);
            String str5 = this.f399829e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f399830f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f399831g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f399832h;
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
        gd3 gd3Var = (gd3) objArr[1];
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
                    gd3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                gd3Var.f399828d = aVar3.c(iIntValue);
                return 0;
            case 3:
                gd3Var.f399829e = aVar3.k(iIntValue);
                return 0;
            case 4:
                gd3Var.f399830f = aVar3.k(iIntValue);
                return 0;
            case 5:
                gd3Var.f399831g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gd3Var.f399832h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
