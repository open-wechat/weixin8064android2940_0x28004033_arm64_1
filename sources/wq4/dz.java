package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class dz extends yf5 {

    /* renamed from: d */
    public int f397775d;

    /* renamed from: e */
    public String f397776e;

    /* renamed from: f */
    public String f397777f;

    /* renamed from: g */
    public yu4 f397778g;

    /* renamed from: h */
    public String f397779h;

    /* renamed from: i */
    public boolean f397780i;

    /* renamed from: m */
    public String f397781m;

    /* renamed from: n */
    public String f397782n;

    /* renamed from: o */
    public String f397783o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dz)) {
            return false;
        }
        dz dzVar = (dz) fVar;
        return oy0.f.a(this.BaseResponse, dzVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f397775d), Integer.valueOf(dzVar.f397775d)) && oy0.f.a(this.f397776e, dzVar.f397776e) && oy0.f.a(this.f397777f, dzVar.f397777f) && oy0.f.a(this.f397778g, dzVar.f397778g) && oy0.f.a(this.f397779h, dzVar.f397779h) && oy0.f.a(Boolean.valueOf(this.f397780i), Boolean.valueOf(dzVar.f397780i)) && oy0.f.a(this.f397781m, dzVar.f397781m) && oy0.f.a(this.f397782n, dzVar.f397782n) && oy0.f.a(this.f397783o, dzVar.f397783o);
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
            aVar.e(2, this.f397775d);
            String str = this.f397776e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f397777f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            yu4 yu4Var = this.f397778g;
            if (yu4Var != null) {
                aVar.i(5, yu4Var.computeSize());
                this.f397778g.writeFields(aVar);
            }
            String str3 = this.f397779h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.a(7, this.f397780i);
            String str4 = this.f397781m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f397782n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f397783o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f397775d);
            String str7 = this.f397776e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f397777f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            yu4 yu4Var2 = this.f397778g;
            if (yu4Var2 != null) {
                i17 += gl5.a.i(5, yu4Var2.computeSize());
            }
            String str9 = this.f397779h;
            if (str9 != null) {
                i17 += gl5.a.j(6, str9);
            }
            int iA = i17 + gl5.a.a(7, this.f397780i);
            String str10 = this.f397781m;
            if (str10 != null) {
                iA += gl5.a.j(8, str10);
            }
            String str11 = this.f397782n;
            if (str11 != null) {
                iA += gl5.a.j(9, str11);
            }
            String str12 = this.f397783o;
            return str12 != null ? iA + gl5.a.j(10, str12) : iA;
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
        dz dzVar = (dz) objArr[1];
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
                    dzVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                dzVar.f397775d = aVar3.g(iIntValue);
                return 0;
            case 3:
                dzVar.f397776e = aVar3.k(iIntValue);
                return 0;
            case 4:
                dzVar.f397777f = aVar3.k(iIntValue);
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
                    dzVar.f397778g = yu4Var3;
                }
                return 0;
            case 6:
                dzVar.f397779h = aVar3.k(iIntValue);
                return 0;
            case 7:
                dzVar.f397780i = aVar3.c(iIntValue);
                return 0;
            case 8:
                dzVar.f397781m = aVar3.k(iIntValue);
                return 0;
            case 9:
                dzVar.f397782n = aVar3.k(iIntValue);
                return 0;
            case 10:
                dzVar.f397783o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
