package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ff5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399023d;

    /* renamed from: e, reason: collision with root package name */
    public String f399024e;

    /* renamed from: f, reason: collision with root package name */
    public String f399025f;

    /* renamed from: g, reason: collision with root package name */
    public String f399026g;

    /* renamed from: h, reason: collision with root package name */
    public String f399027h;

    /* renamed from: i, reason: collision with root package name */
    public String f399028i;

    /* renamed from: m, reason: collision with root package name */
    public String f399029m;

    /* renamed from: n, reason: collision with root package name */
    public n6 f399030n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ff5)) {
            return false;
        }
        ff5 ff5Var = (ff5) fVar;
        return oy0.f.a(this.BaseResponse, ff5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399023d), Integer.valueOf(ff5Var.f399023d)) && oy0.f.a(this.f399024e, ff5Var.f399024e) && oy0.f.a(this.f399025f, ff5Var.f399025f) && oy0.f.a(this.f399026g, ff5Var.f399026g) && oy0.f.a(this.f399027h, ff5Var.f399027h) && oy0.f.a(this.f399028i, ff5Var.f399028i) && oy0.f.a(this.f399029m, ff5Var.f399029m) && oy0.f.a(this.f399030n, ff5Var.f399030n);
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
            aVar.e(2, this.f399023d);
            String str = this.f399024e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399025f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f399026g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f399027h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f399028i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f399029m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            n6 n6Var = this.f399030n;
            if (n6Var != null) {
                aVar.i(9, n6Var.computeSize());
                this.f399030n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399023d);
            String str7 = this.f399024e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f399025f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f399026g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f399027h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            String str11 = this.f399028i;
            if (str11 != null) {
                i17 += gl5.a.j(7, str11);
            }
            String str12 = this.f399029m;
            if (str12 != null) {
                i17 += gl5.a.j(8, str12);
            }
            n6 n6Var2 = this.f399030n;
            return n6Var2 != null ? i17 + gl5.a.i(9, n6Var2.computeSize()) : i17;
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
        ff5 ff5Var = (ff5) objArr[1];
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
                    ff5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ff5Var.f399023d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ff5Var.f399024e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ff5Var.f399025f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ff5Var.f399026g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ff5Var.f399027h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ff5Var.f399028i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ff5Var.f399029m = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    n6 n6Var3 = new n6();
                    if (bArr2 != null && bArr2.length > 0) {
                        n6Var3.parseFrom(bArr2);
                    }
                    ff5Var.f399030n = n6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
