package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class a00 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f394333d;

    /* renamed from: e, reason: collision with root package name */
    public String f394334e;

    /* renamed from: f, reason: collision with root package name */
    public String f394335f;

    /* renamed from: g, reason: collision with root package name */
    public yu4 f394336g;

    /* renamed from: h, reason: collision with root package name */
    public String f394337h;

    /* renamed from: i, reason: collision with root package name */
    public ra6 f394338i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a00)) {
            return false;
        }
        a00 a00Var = (a00) fVar;
        return oy0.f.a(this.BaseResponse, a00Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f394333d), Integer.valueOf(a00Var.f394333d)) && oy0.f.a(this.f394334e, a00Var.f394334e) && oy0.f.a(this.f394335f, a00Var.f394335f) && oy0.f.a(this.f394336g, a00Var.f394336g) && oy0.f.a(this.f394337h, a00Var.f394337h) && oy0.f.a(this.f394338i, a00Var.f394338i);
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
            aVar.e(2, this.f394333d);
            String str = this.f394334e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f394335f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            yu4 yu4Var = this.f394336g;
            if (yu4Var != null) {
                aVar.i(5, yu4Var.computeSize());
                this.f394336g.writeFields(aVar);
            }
            String str3 = this.f394337h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            ra6 ra6Var = this.f394338i;
            if (ra6Var != null) {
                aVar.i(7, ra6Var.computeSize());
                this.f394338i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f394333d);
            String str4 = this.f394334e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f394335f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            yu4 yu4Var2 = this.f394336g;
            if (yu4Var2 != null) {
                i17 += gl5.a.i(5, yu4Var2.computeSize());
            }
            String str6 = this.f394337h;
            if (str6 != null) {
                i17 += gl5.a.j(6, str6);
            }
            ra6 ra6Var2 = this.f394338i;
            return ra6Var2 != null ? i17 + gl5.a.i(7, ra6Var2.computeSize()) : i17;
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
        a00 a00Var = (a00) objArr[1];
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
                    a00Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                a00Var.f394333d = aVar3.g(iIntValue);
                return 0;
            case 3:
                a00Var.f394334e = aVar3.k(iIntValue);
                return 0;
            case 4:
                a00Var.f394335f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    yu4 yu4Var3 = new yu4();
                    if (bArr2 != null && bArr2.length > 0) {
                        yu4Var3.parseFrom(bArr2);
                    }
                    a00Var.f394336g = yu4Var3;
                }
                return 0;
            case 6:
                a00Var.f394337h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ra6 ra6Var3 = new ra6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ra6Var3.parseFrom(bArr3);
                    }
                    a00Var.f394338i = ra6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
