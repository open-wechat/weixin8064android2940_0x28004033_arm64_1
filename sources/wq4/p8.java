package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class p8 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407172d;

    /* renamed from: e, reason: collision with root package name */
    public int f407173e;

    /* renamed from: f, reason: collision with root package name */
    public String f407174f;

    /* renamed from: g, reason: collision with root package name */
    public int f407175g;

    /* renamed from: h, reason: collision with root package name */
    public int f407176h;

    /* renamed from: i, reason: collision with root package name */
    public int f407177i;

    /* renamed from: m, reason: collision with root package name */
    public int f407178m;

    /* renamed from: n, reason: collision with root package name */
    public int f407179n;

    /* renamed from: o, reason: collision with root package name */
    public int f407180o;

    /* renamed from: p, reason: collision with root package name */
    public int f407181p;

    /* renamed from: q, reason: collision with root package name */
    public String f407182q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p8)) {
            return false;
        }
        p8 p8Var = (p8) fVar;
        return oy0.f.a(this.BaseRequest, p8Var.BaseRequest) && oy0.f.a(this.f407172d, p8Var.f407172d) && oy0.f.a(Integer.valueOf(this.f407173e), Integer.valueOf(p8Var.f407173e)) && oy0.f.a(this.f407174f, p8Var.f407174f) && oy0.f.a(Integer.valueOf(this.f407175g), Integer.valueOf(p8Var.f407175g)) && oy0.f.a(Integer.valueOf(this.f407176h), Integer.valueOf(p8Var.f407176h)) && oy0.f.a(Integer.valueOf(this.f407177i), Integer.valueOf(p8Var.f407177i)) && oy0.f.a(Integer.valueOf(this.f407178m), Integer.valueOf(p8Var.f407178m)) && oy0.f.a(Integer.valueOf(this.f407179n), Integer.valueOf(p8Var.f407179n)) && oy0.f.a(Integer.valueOf(this.f407180o), Integer.valueOf(p8Var.f407180o)) && oy0.f.a(Integer.valueOf(this.f407181p), Integer.valueOf(p8Var.f407181p)) && oy0.f.a(this.f407182q, p8Var.f407182q);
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
            String str = this.f407172d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(5, this.f407173e);
            String str2 = this.f407174f;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f407175g);
            aVar.e(8, this.f407176h);
            aVar.e(9, this.f407177i);
            aVar.e(10, this.f407178m);
            aVar.e(11, this.f407179n);
            aVar.e(12, this.f407180o);
            aVar.e(13, this.f407181p);
            String str3 = this.f407182q;
            if (str3 != null) {
                aVar.j(14, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f407172d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(5, this.f407173e);
            String str5 = this.f407174f;
            if (str5 != null) {
                iE += gl5.a.j(6, str5);
            }
            int iE2 = iE + gl5.a.e(7, this.f407175g) + gl5.a.e(8, this.f407176h) + gl5.a.e(9, this.f407177i) + gl5.a.e(10, this.f407178m) + gl5.a.e(11, this.f407179n) + gl5.a.e(12, this.f407180o) + gl5.a.e(13, this.f407181p);
            String str6 = this.f407182q;
            return str6 != null ? iE2 + gl5.a.j(14, str6) : iE2;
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
        p8 p8Var = (p8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                p8Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            p8Var.f407172d = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 5:
                p8Var.f407173e = aVar3.g(iIntValue);
                return 0;
            case 6:
                p8Var.f407174f = aVar3.k(iIntValue);
                return 0;
            case 7:
                p8Var.f407175g = aVar3.g(iIntValue);
                return 0;
            case 8:
                p8Var.f407176h = aVar3.g(iIntValue);
                return 0;
            case 9:
                p8Var.f407177i = aVar3.g(iIntValue);
                return 0;
            case 10:
                p8Var.f407178m = aVar3.g(iIntValue);
                return 0;
            case 11:
                p8Var.f407179n = aVar3.g(iIntValue);
                return 0;
            case 12:
                p8Var.f407180o = aVar3.g(iIntValue);
                return 0;
            case 13:
                p8Var.f407181p = aVar3.g(iIntValue);
                return 0;
            case 14:
                p8Var.f407182q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
