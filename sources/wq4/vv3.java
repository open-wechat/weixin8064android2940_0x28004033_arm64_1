package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class vv3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f412900d;

    /* renamed from: e, reason: collision with root package name */
    public float f412901e;

    /* renamed from: f, reason: collision with root package name */
    public float f412902f;

    /* renamed from: g, reason: collision with root package name */
    public int f412903g;

    /* renamed from: h, reason: collision with root package name */
    public String f412904h;

    /* renamed from: i, reason: collision with root package name */
    public String f412905i;

    /* renamed from: m, reason: collision with root package name */
    public int f412906m;

    /* renamed from: n, reason: collision with root package name */
    public String f412907n;

    /* renamed from: o, reason: collision with root package name */
    public int f412908o;

    /* renamed from: p, reason: collision with root package name */
    public int f412909p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vv3)) {
            return false;
        }
        vv3 vv3Var = (vv3) fVar;
        return oy0.f.a(this.BaseRequest, vv3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f412900d), Integer.valueOf(vv3Var.f412900d)) && oy0.f.a(Float.valueOf(this.f412901e), Float.valueOf(vv3Var.f412901e)) && oy0.f.a(Float.valueOf(this.f412902f), Float.valueOf(vv3Var.f412902f)) && oy0.f.a(Integer.valueOf(this.f412903g), Integer.valueOf(vv3Var.f412903g)) && oy0.f.a(this.f412904h, vv3Var.f412904h) && oy0.f.a(this.f412905i, vv3Var.f412905i) && oy0.f.a(Integer.valueOf(this.f412906m), Integer.valueOf(vv3Var.f412906m)) && oy0.f.a(this.f412907n, vv3Var.f412907n) && oy0.f.a(Integer.valueOf(this.f412908o), Integer.valueOf(vv3Var.f412908o)) && oy0.f.a(Integer.valueOf(this.f412909p), Integer.valueOf(vv3Var.f412909p));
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
            aVar.e(2, this.f412900d);
            aVar.d(3, this.f412901e);
            aVar.d(4, this.f412902f);
            aVar.e(5, this.f412903g);
            String str = this.f412904h;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f412905i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f412906m);
            String str3 = this.f412907n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f412908o);
            aVar.e(11, this.f412909p);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f412900d) + gl5.a.d(3, this.f412901e) + gl5.a.d(4, this.f412902f) + gl5.a.e(5, this.f412903g);
            String str4 = this.f412904h;
            if (str4 != null) {
                i17 += gl5.a.j(6, str4);
            }
            String str5 = this.f412905i;
            if (str5 != null) {
                i17 += gl5.a.j(7, str5);
            }
            int iE = i17 + gl5.a.e(8, this.f412906m);
            String str6 = this.f412907n;
            if (str6 != null) {
                iE += gl5.a.j(9, str6);
            }
            return iE + gl5.a.e(10, this.f412908o) + gl5.a.e(11, this.f412909p);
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
        vv3 vv3Var = (vv3) objArr[1];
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
                    vv3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vv3Var.f412900d = aVar3.g(iIntValue);
                return 0;
            case 3:
                vv3Var.f412901e = aVar3.f(iIntValue);
                return 0;
            case 4:
                vv3Var.f412902f = aVar3.f(iIntValue);
                return 0;
            case 5:
                vv3Var.f412903g = aVar3.g(iIntValue);
                return 0;
            case 6:
                vv3Var.f412904h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vv3Var.f412905i = aVar3.k(iIntValue);
                return 0;
            case 8:
                vv3Var.f412906m = aVar3.g(iIntValue);
                return 0;
            case 9:
                vv3Var.f412907n = aVar3.k(iIntValue);
                return 0;
            case 10:
                vv3Var.f412908o = aVar3.g(iIntValue);
                return 0;
            case 11:
                vv3Var.f412909p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
