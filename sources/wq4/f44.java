package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f44 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398756d;

    /* renamed from: e, reason: collision with root package name */
    public String f398757e;

    /* renamed from: f, reason: collision with root package name */
    public String f398758f;

    /* renamed from: g, reason: collision with root package name */
    public String f398759g;

    /* renamed from: h, reason: collision with root package name */
    public String f398760h;

    /* renamed from: i, reason: collision with root package name */
    public int f398761i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f44)) {
            return false;
        }
        f44 f44Var = (f44) fVar;
        return oy0.f.a(this.BaseResponse, f44Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f398756d), Integer.valueOf(f44Var.f398756d)) && oy0.f.a(this.f398757e, f44Var.f398757e) && oy0.f.a(this.f398758f, f44Var.f398758f) && oy0.f.a(this.f398759g, f44Var.f398759g) && oy0.f.a(this.f398760h, f44Var.f398760h) && oy0.f.a(Integer.valueOf(this.f398761i), Integer.valueOf(f44Var.f398761i));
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
            aVar.e(2, this.f398756d);
            String str = this.f398757e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f398758f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f398759g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f398760h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f398761i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398756d);
            String str5 = this.f398757e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f398758f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f398759g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f398760h;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            return i17 + gl5.a.e(7, this.f398761i);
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
        f44 f44Var = (f44) objArr[1];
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
                    f44Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                f44Var.f398756d = aVar3.g(iIntValue);
                return 0;
            case 3:
                f44Var.f398757e = aVar3.k(iIntValue);
                return 0;
            case 4:
                f44Var.f398758f = aVar3.k(iIntValue);
                return 0;
            case 5:
                f44Var.f398759g = aVar3.k(iIntValue);
                return 0;
            case 6:
                f44Var.f398760h = aVar3.k(iIntValue);
                return 0;
            case 7:
                f44Var.f398761i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
