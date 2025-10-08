package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zg4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f416003d;

    /* renamed from: e, reason: collision with root package name */
    public String f416004e;

    /* renamed from: f, reason: collision with root package name */
    public String f416005f;

    /* renamed from: g, reason: collision with root package name */
    public String f416006g;

    /* renamed from: h, reason: collision with root package name */
    public String f416007h;

    /* renamed from: i, reason: collision with root package name */
    public long f416008i;

    /* renamed from: m, reason: collision with root package name */
    public String f416009m;

    /* renamed from: n, reason: collision with root package name */
    public yq4.n0 f416010n;

    /* renamed from: o, reason: collision with root package name */
    public uh4 f416011o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zg4)) {
            return false;
        }
        zg4 zg4Var = (zg4) fVar;
        return oy0.f.a(this.BaseResponse, zg4Var.BaseResponse) && oy0.f.a(this.f416003d, zg4Var.f416003d) && oy0.f.a(this.f416004e, zg4Var.f416004e) && oy0.f.a(this.f416005f, zg4Var.f416005f) && oy0.f.a(this.f416006g, zg4Var.f416006g) && oy0.f.a(this.f416007h, zg4Var.f416007h) && oy0.f.a(Long.valueOf(this.f416008i), Long.valueOf(zg4Var.f416008i)) && oy0.f.a(this.f416009m, zg4Var.f416009m) && oy0.f.a(this.f416010n, zg4Var.f416010n) && oy0.f.a(this.f416011o, zg4Var.f416011o);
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
            String str = this.f416003d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f416004e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f416005f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f416006g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f416007h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.h(7, this.f416008i);
            String str6 = this.f416009m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            yq4.n0 n0Var = this.f416010n;
            if (n0Var != null) {
                aVar.i(9, n0Var.computeSize());
                this.f416010n.writeFields(aVar);
            }
            uh4 uh4Var = this.f416011o;
            if (uh4Var != null) {
                aVar.i(10, uh4Var.computeSize());
                this.f416011o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str7 = this.f416003d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f416004e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f416005f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f416006g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f416007h;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            int iH = i17 + gl5.a.h(7, this.f416008i);
            String str12 = this.f416009m;
            if (str12 != null) {
                iH += gl5.a.j(8, str12);
            }
            yq4.n0 n0Var2 = this.f416010n;
            if (n0Var2 != null) {
                iH += gl5.a.i(9, n0Var2.computeSize());
            }
            uh4 uh4Var2 = this.f416011o;
            return uh4Var2 != null ? iH + gl5.a.i(10, uh4Var2.computeSize()) : iH;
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
        zg4 zg4Var = (zg4) objArr[1];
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
                    zg4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                zg4Var.f416003d = aVar3.k(iIntValue);
                return 0;
            case 3:
                zg4Var.f416004e = aVar3.k(iIntValue);
                return 0;
            case 4:
                zg4Var.f416005f = aVar3.k(iIntValue);
                return 0;
            case 5:
                zg4Var.f416006g = aVar3.k(iIntValue);
                return 0;
            case 6:
                zg4Var.f416007h = aVar3.k(iIntValue);
                return 0;
            case 7:
                zg4Var.f416008i = aVar3.i(iIntValue);
                return 0;
            case 8:
                zg4Var.f416009m = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    yq4.n0 n0Var3 = new yq4.n0();
                    if (bArr2 != null && bArr2.length > 0) {
                        n0Var3.parseFrom(bArr2);
                    }
                    zg4Var.f416010n = n0Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    uh4 uh4Var3 = new uh4();
                    if (bArr3 != null && bArr3.length > 0) {
                        uh4Var3.parseFrom(bArr3);
                    }
                    zg4Var.f416011o = uh4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
