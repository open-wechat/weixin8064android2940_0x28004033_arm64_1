package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class mk0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404956d;

    /* renamed from: e, reason: collision with root package name */
    public long f404957e;

    /* renamed from: f, reason: collision with root package name */
    public String f404958f;

    /* renamed from: g, reason: collision with root package name */
    public String f404959g;

    /* renamed from: h, reason: collision with root package name */
    public String f404960h;

    /* renamed from: i, reason: collision with root package name */
    public int f404961i;

    /* renamed from: m, reason: collision with root package name */
    public int f404962m;

    /* renamed from: n, reason: collision with root package name */
    public int f404963n;

    /* renamed from: o, reason: collision with root package name */
    public float f404964o;

    /* renamed from: p, reason: collision with root package name */
    public int f404965p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404966q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404967r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mk0)) {
            return false;
        }
        mk0 mk0Var = (mk0) fVar;
        return oy0.f.a(this.BaseRequest, mk0Var.BaseRequest) && oy0.f.a(this.f404956d, mk0Var.f404956d) && oy0.f.a(Long.valueOf(this.f404957e), Long.valueOf(mk0Var.f404957e)) && oy0.f.a(this.f404958f, mk0Var.f404958f) && oy0.f.a(this.f404959g, mk0Var.f404959g) && oy0.f.a(this.f404960h, mk0Var.f404960h) && oy0.f.a(Integer.valueOf(this.f404961i), Integer.valueOf(mk0Var.f404961i)) && oy0.f.a(Integer.valueOf(this.f404962m), Integer.valueOf(mk0Var.f404962m)) && oy0.f.a(Integer.valueOf(this.f404963n), Integer.valueOf(mk0Var.f404963n)) && oy0.f.a(Float.valueOf(this.f404964o), Float.valueOf(mk0Var.f404964o)) && oy0.f.a(Integer.valueOf(this.f404965p), Integer.valueOf(mk0Var.f404965p)) && oy0.f.a(this.f404966q, mk0Var.f404966q) && oy0.f.a(this.f404967r, mk0Var.f404967r);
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
            String str = this.f404956d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f404957e);
            String str2 = this.f404958f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f404959g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f404960h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f404961i);
            aVar.e(8, this.f404962m);
            aVar.e(9, this.f404963n);
            aVar.d(10, this.f404964o);
            aVar.e(11, this.f404965p);
            com.tencent.mm.protobuf.g gVar = this.f404966q;
            if (gVar != null) {
                aVar.b(12, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f404967r;
            if (gVar2 == null) {
                return 0;
            }
            aVar.b(13, gVar2);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f404956d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iH = i17 + gl5.a.h(3, this.f404957e);
            String str6 = this.f404958f;
            if (str6 != null) {
                iH += gl5.a.j(4, str6);
            }
            String str7 = this.f404959g;
            if (str7 != null) {
                iH += gl5.a.j(5, str7);
            }
            String str8 = this.f404960h;
            if (str8 != null) {
                iH += gl5.a.j(6, str8);
            }
            int iE = iH + gl5.a.e(7, this.f404961i) + gl5.a.e(8, this.f404962m) + gl5.a.e(9, this.f404963n) + gl5.a.d(10, this.f404964o) + gl5.a.e(11, this.f404965p);
            com.tencent.mm.protobuf.g gVar3 = this.f404966q;
            if (gVar3 != null) {
                iE += gl5.a.b(12, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f404967r;
            return gVar4 != null ? iE + gl5.a.b(13, gVar4) : iE;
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
        mk0 mk0Var = (mk0) objArr[1];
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
                    mk0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                mk0Var.f404956d = aVar3.k(iIntValue);
                return 0;
            case 3:
                mk0Var.f404957e = aVar3.i(iIntValue);
                return 0;
            case 4:
                mk0Var.f404958f = aVar3.k(iIntValue);
                return 0;
            case 5:
                mk0Var.f404959g = aVar3.k(iIntValue);
                return 0;
            case 6:
                mk0Var.f404960h = aVar3.k(iIntValue);
                return 0;
            case 7:
                mk0Var.f404961i = aVar3.g(iIntValue);
                return 0;
            case 8:
                mk0Var.f404962m = aVar3.g(iIntValue);
                return 0;
            case 9:
                mk0Var.f404963n = aVar3.g(iIntValue);
                return 0;
            case 10:
                mk0Var.f404964o = aVar3.f(iIntValue);
                return 0;
            case 11:
                mk0Var.f404965p = aVar3.g(iIntValue);
                return 0;
            case 12:
                mk0Var.f404966q = aVar3.d(iIntValue);
                return 0;
            case 13:
                mk0Var.f404967r = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
