package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class px extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public xz6 f407727d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f407728e;

    /* renamed from: f, reason: collision with root package name */
    public String f407729f;

    /* renamed from: g, reason: collision with root package name */
    public String f407730g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f407731h;

    /* renamed from: i, reason: collision with root package name */
    public String f407732i;

    /* renamed from: m, reason: collision with root package name */
    public String f407733m;

    /* renamed from: n, reason: collision with root package name */
    public String f407734n;

    /* renamed from: o, reason: collision with root package name */
    public String f407735o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof px)) {
            return false;
        }
        px pxVar = (px) fVar;
        return oy0.f.a(this.BaseResponse, pxVar.BaseResponse) && oy0.f.a(this.f407727d, pxVar.f407727d) && oy0.f.a(Boolean.valueOf(this.f407728e), Boolean.valueOf(pxVar.f407728e)) && oy0.f.a(this.f407729f, pxVar.f407729f) && oy0.f.a(this.f407730g, pxVar.f407730g) && oy0.f.a(Boolean.valueOf(this.f407731h), Boolean.valueOf(pxVar.f407731h)) && oy0.f.a(this.f407732i, pxVar.f407732i) && oy0.f.a(this.f407733m, pxVar.f407733m) && oy0.f.a(this.f407734n, pxVar.f407734n) && oy0.f.a(this.f407735o, pxVar.f407735o);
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
            xz6 xz6Var = this.f407727d;
            if (xz6Var != null) {
                aVar.i(2, xz6Var.computeSize());
                this.f407727d.writeFields(aVar);
            }
            aVar.a(3, this.f407728e);
            String str = this.f407729f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f407730g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.a(6, this.f407731h);
            String str3 = this.f407732i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f407733m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f407734n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f407735o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            xz6 xz6Var2 = this.f407727d;
            if (xz6Var2 != null) {
                i17 += gl5.a.i(2, xz6Var2.computeSize());
            }
            int iA = i17 + gl5.a.a(3, this.f407728e);
            String str7 = this.f407729f;
            if (str7 != null) {
                iA += gl5.a.j(4, str7);
            }
            String str8 = this.f407730g;
            if (str8 != null) {
                iA += gl5.a.j(5, str8);
            }
            int iA2 = iA + gl5.a.a(6, this.f407731h);
            String str9 = this.f407732i;
            if (str9 != null) {
                iA2 += gl5.a.j(7, str9);
            }
            String str10 = this.f407733m;
            if (str10 != null) {
                iA2 += gl5.a.j(8, str10);
            }
            String str11 = this.f407734n;
            if (str11 != null) {
                iA2 += gl5.a.j(9, str11);
            }
            String str12 = this.f407735o;
            return str12 != null ? iA2 + gl5.a.j(10, str12) : iA2;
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
        px pxVar = (px) objArr[1];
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
                    pxVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    xz6 xz6Var3 = new xz6();
                    if (bArr2 != null && bArr2.length > 0) {
                        xz6Var3.parseFrom(bArr2);
                    }
                    pxVar.f407727d = xz6Var3;
                }
                return 0;
            case 3:
                pxVar.f407728e = aVar3.c(iIntValue);
                return 0;
            case 4:
                pxVar.f407729f = aVar3.k(iIntValue);
                return 0;
            case 5:
                pxVar.f407730g = aVar3.k(iIntValue);
                return 0;
            case 6:
                pxVar.f407731h = aVar3.c(iIntValue);
                return 0;
            case 7:
                pxVar.f407732i = aVar3.k(iIntValue);
                return 0;
            case 8:
                pxVar.f407733m = aVar3.k(iIntValue);
                return 0;
            case 9:
                pxVar.f407734n = aVar3.k(iIntValue);
                return 0;
            case 10:
                pxVar.f407735o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
