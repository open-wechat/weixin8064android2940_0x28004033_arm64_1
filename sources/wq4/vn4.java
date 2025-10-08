package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class vn4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412669d;

    /* renamed from: e, reason: collision with root package name */
    public String f412670e;

    /* renamed from: f, reason: collision with root package name */
    public String f412671f;

    /* renamed from: g, reason: collision with root package name */
    public String f412672g;

    /* renamed from: h, reason: collision with root package name */
    public String f412673h;

    /* renamed from: i, reason: collision with root package name */
    public String f412674i;

    /* renamed from: m, reason: collision with root package name */
    public int f412675m;

    /* renamed from: n, reason: collision with root package name */
    public int f412676n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f412677o;

    /* renamed from: p, reason: collision with root package name */
    public int f412678p;

    /* renamed from: q, reason: collision with root package name */
    public String f412679q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vn4)) {
            return false;
        }
        vn4 vn4Var = (vn4) fVar;
        return oy0.f.a(this.BaseRequest, vn4Var.BaseRequest) && oy0.f.a(this.f412669d, vn4Var.f412669d) && oy0.f.a(this.f412670e, vn4Var.f412670e) && oy0.f.a(this.f412671f, vn4Var.f412671f) && oy0.f.a(this.f412672g, vn4Var.f412672g) && oy0.f.a(this.f412673h, vn4Var.f412673h) && oy0.f.a(this.f412674i, vn4Var.f412674i) && oy0.f.a(Integer.valueOf(this.f412675m), Integer.valueOf(vn4Var.f412675m)) && oy0.f.a(Integer.valueOf(this.f412676n), Integer.valueOf(vn4Var.f412676n)) && oy0.f.a(Boolean.valueOf(this.f412677o), Boolean.valueOf(vn4Var.f412677o)) && oy0.f.a(Integer.valueOf(this.f412678p), Integer.valueOf(vn4Var.f412678p)) && oy0.f.a(this.f412679q, vn4Var.f412679q);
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
            String str = this.f412669d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412670e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f412671f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f412672g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f412673h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f412674i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f412675m);
            aVar.e(9, this.f412676n);
            aVar.a(10, this.f412677o);
            aVar.e(11, this.f412678p);
            String str7 = this.f412679q;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str8 = this.f412669d;
            if (str8 != null) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f412670e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f412671f;
            if (str10 != null) {
                i17 += gl5.a.j(4, str10);
            }
            String str11 = this.f412672g;
            if (str11 != null) {
                i17 += gl5.a.j(5, str11);
            }
            String str12 = this.f412673h;
            if (str12 != null) {
                i17 += gl5.a.j(6, str12);
            }
            String str13 = this.f412674i;
            if (str13 != null) {
                i17 += gl5.a.j(7, str13);
            }
            int iE = i17 + gl5.a.e(8, this.f412675m) + gl5.a.e(9, this.f412676n) + gl5.a.a(10, this.f412677o) + gl5.a.e(11, this.f412678p);
            String str14 = this.f412679q;
            return str14 != null ? iE + gl5.a.j(12, str14) : iE;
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
        vn4 vn4Var = (vn4) objArr[1];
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
                    vn4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vn4Var.f412669d = aVar3.k(iIntValue);
                return 0;
            case 3:
                vn4Var.f412670e = aVar3.k(iIntValue);
                return 0;
            case 4:
                vn4Var.f412671f = aVar3.k(iIntValue);
                return 0;
            case 5:
                vn4Var.f412672g = aVar3.k(iIntValue);
                return 0;
            case 6:
                vn4Var.f412673h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vn4Var.f412674i = aVar3.k(iIntValue);
                return 0;
            case 8:
                vn4Var.f412675m = aVar3.g(iIntValue);
                return 0;
            case 9:
                vn4Var.f412676n = aVar3.g(iIntValue);
                return 0;
            case 10:
                vn4Var.f412677o = aVar3.c(iIntValue);
                return 0;
            case 11:
                vn4Var.f412678p = aVar3.g(iIntValue);
                return 0;
            case 12:
                vn4Var.f412679q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
