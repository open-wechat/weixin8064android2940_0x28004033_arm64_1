package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c00 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f396018d;

    /* renamed from: e, reason: collision with root package name */
    public String f396019e;

    /* renamed from: f, reason: collision with root package name */
    public String f396020f;

    /* renamed from: g, reason: collision with root package name */
    public String f396021g;

    /* renamed from: h, reason: collision with root package name */
    public String f396022h;

    /* renamed from: i, reason: collision with root package name */
    public String f396023i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c00)) {
            return false;
        }
        c00 c00Var = (c00) fVar;
        return oy0.f.a(this.BaseResponse, c00Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f396018d), Integer.valueOf(c00Var.f396018d)) && oy0.f.a(this.f396019e, c00Var.f396019e) && oy0.f.a(this.f396020f, c00Var.f396020f) && oy0.f.a(this.f396021g, c00Var.f396021g) && oy0.f.a(this.f396022h, c00Var.f396022h) && oy0.f.a(this.f396023i, c00Var.f396023i);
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
            aVar.e(2, this.f396018d);
            String str = this.f396019e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f396020f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f396021g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f396022h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f396023i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f396018d);
            String str6 = this.f396019e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f396020f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f396021g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            String str9 = this.f396022h;
            if (str9 != null) {
                i17 += gl5.a.j(6, str9);
            }
            String str10 = this.f396023i;
            return str10 != null ? i17 + gl5.a.j(7, str10) : i17;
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
        c00 c00Var = (c00) objArr[1];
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
                    c00Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                c00Var.f396018d = aVar3.g(iIntValue);
                return 0;
            case 3:
                c00Var.f396019e = aVar3.k(iIntValue);
                return 0;
            case 4:
                c00Var.f396020f = aVar3.k(iIntValue);
                return 0;
            case 5:
                c00Var.f396021g = aVar3.k(iIntValue);
                return 0;
            case 6:
                c00Var.f396022h = aVar3.k(iIntValue);
                return 0;
            case 7:
                c00Var.f396023i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
