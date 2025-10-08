package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vr3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412758d;

    /* renamed from: e, reason: collision with root package name */
    public String f412759e;

    /* renamed from: f, reason: collision with root package name */
    public String f412760f;

    /* renamed from: g, reason: collision with root package name */
    public String f412761g;

    /* renamed from: h, reason: collision with root package name */
    public String f412762h;

    /* renamed from: i, reason: collision with root package name */
    public String f412763i;

    /* renamed from: m, reason: collision with root package name */
    public String f412764m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412765n;

    /* renamed from: o, reason: collision with root package name */
    public String f412766o;

    /* renamed from: p, reason: collision with root package name */
    public int f412767p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vr3)) {
            return false;
        }
        vr3 vr3Var = (vr3) fVar;
        return oy0.f.a(this.BaseRequest, vr3Var.BaseRequest) && oy0.f.a(this.f412758d, vr3Var.f412758d) && oy0.f.a(this.f412759e, vr3Var.f412759e) && oy0.f.a(this.f412760f, vr3Var.f412760f) && oy0.f.a(this.f412761g, vr3Var.f412761g) && oy0.f.a(this.f412762h, vr3Var.f412762h) && oy0.f.a(this.f412763i, vr3Var.f412763i) && oy0.f.a(this.f412764m, vr3Var.f412764m) && oy0.f.a(this.f412765n, vr3Var.f412765n) && oy0.f.a(this.f412766o, vr3Var.f412766o) && oy0.f.a(Integer.valueOf(this.f412767p), Integer.valueOf(vr3Var.f412767p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f412758d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412759e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f412760f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f412761g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f412762h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f412763i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f412764m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f412765n;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            String str8 = this.f412766o;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            aVar.e(12, this.f412767p);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str9 = this.f412758d;
            if (str9 != null) {
                i17 += gl5.a.j(2, str9);
            }
            String str10 = this.f412759e;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            String str11 = this.f412760f;
            if (str11 != null) {
                i17 += gl5.a.j(4, str11);
            }
            String str12 = this.f412761g;
            if (str12 != null) {
                i17 += gl5.a.j(5, str12);
            }
            String str13 = this.f412762h;
            if (str13 != null) {
                i17 += gl5.a.j(6, str13);
            }
            String str14 = this.f412763i;
            if (str14 != null) {
                i17 += gl5.a.j(7, str14);
            }
            String str15 = this.f412764m;
            if (str15 != null) {
                i17 += gl5.a.j(8, str15);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f412765n;
            if (gVar2 != null) {
                i17 += gl5.a.b(9, gVar2);
            }
            String str16 = this.f412766o;
            if (str16 != null) {
                i17 += gl5.a.j(10, str16);
            }
            return i17 + gl5.a.e(12, this.f412767p);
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
        vr3 vr3Var = (vr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    vr3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vr3Var.f412758d = aVar3.k(iIntValue);
                return 0;
            case 3:
                vr3Var.f412759e = aVar3.k(iIntValue);
                return 0;
            case 4:
                vr3Var.f412760f = aVar3.k(iIntValue);
                return 0;
            case 5:
                vr3Var.f412761g = aVar3.k(iIntValue);
                return 0;
            case 6:
                vr3Var.f412762h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vr3Var.f412763i = aVar3.k(iIntValue);
                return 0;
            case 8:
                vr3Var.f412764m = aVar3.k(iIntValue);
                return 0;
            case 9:
                vr3Var.f412765n = aVar3.d(iIntValue);
                return 0;
            case 10:
                vr3Var.f412766o = aVar3.k(iIntValue);
                return 0;
            case 11:
            default:
                return -1;
            case 12:
                vr3Var.f412767p = aVar3.g(iIntValue);
                return 0;
        }
    }
}
