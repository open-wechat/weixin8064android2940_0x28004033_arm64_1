package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class sp extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f410057d;

    /* renamed from: e, reason: collision with root package name */
    public String f410058e;

    /* renamed from: f, reason: collision with root package name */
    public nt3 f410059f;

    /* renamed from: g, reason: collision with root package name */
    public String f410060g;

    /* renamed from: h, reason: collision with root package name */
    public String f410061h;

    /* renamed from: i, reason: collision with root package name */
    public String f410062i;

    /* renamed from: m, reason: collision with root package name */
    public String f410063m;

    /* renamed from: n, reason: collision with root package name */
    public String f410064n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sp)) {
            return false;
        }
        sp spVar = (sp) fVar;
        return oy0.f.a(this.BaseResponse, spVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f410057d), Integer.valueOf(spVar.f410057d)) && oy0.f.a(this.f410058e, spVar.f410058e) && oy0.f.a(this.f410059f, spVar.f410059f) && oy0.f.a(this.f410060g, spVar.f410060g) && oy0.f.a(this.f410061h, spVar.f410061h) && oy0.f.a(this.f410062i, spVar.f410062i) && oy0.f.a(this.f410063m, spVar.f410063m) && oy0.f.a(this.f410064n, spVar.f410064n);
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
            aVar.e(2, this.f410057d);
            String str = this.f410058e;
            if (str != null) {
                aVar.j(3, str);
            }
            nt3 nt3Var = this.f410059f;
            if (nt3Var != null) {
                aVar.i(4, nt3Var.computeSize());
                this.f410059f.writeFields(aVar);
            }
            String str2 = this.f410060g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f410061h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f410062i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f410063m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f410064n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410057d);
            String str7 = this.f410058e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            nt3 nt3Var2 = this.f410059f;
            if (nt3Var2 != null) {
                i17 += gl5.a.i(4, nt3Var2.computeSize());
            }
            String str8 = this.f410060g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            String str9 = this.f410061h;
            if (str9 != null) {
                i17 += gl5.a.j(6, str9);
            }
            String str10 = this.f410062i;
            if (str10 != null) {
                i17 += gl5.a.j(7, str10);
            }
            String str11 = this.f410063m;
            if (str11 != null) {
                i17 += gl5.a.j(8, str11);
            }
            String str12 = this.f410064n;
            return str12 != null ? i17 + gl5.a.j(9, str12) : i17;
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
        sp spVar = (sp) objArr[1];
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
                    spVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                spVar.f410057d = aVar3.g(iIntValue);
                return 0;
            case 3:
                spVar.f410058e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nt3 nt3Var3 = new nt3();
                    if (bArr2 != null && bArr2.length > 0) {
                        nt3Var3.parseFrom(bArr2);
                    }
                    spVar.f410059f = nt3Var3;
                }
                return 0;
            case 5:
                spVar.f410060g = aVar3.k(iIntValue);
                return 0;
            case 6:
                spVar.f410061h = aVar3.k(iIntValue);
                return 0;
            case 7:
                spVar.f410062i = aVar3.k(iIntValue);
                return 0;
            case 8:
                spVar.f410063m = aVar3.k(iIntValue);
                return 0;
            case 9:
                spVar.f410064n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
