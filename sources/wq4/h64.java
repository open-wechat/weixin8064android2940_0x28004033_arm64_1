package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class h64 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400568d;

    /* renamed from: e, reason: collision with root package name */
    public String f400569e;

    /* renamed from: f, reason: collision with root package name */
    public String f400570f;

    /* renamed from: g, reason: collision with root package name */
    public int f400571g;

    /* renamed from: h, reason: collision with root package name */
    public String f400572h;

    /* renamed from: i, reason: collision with root package name */
    public String f400573i;

    /* renamed from: m, reason: collision with root package name */
    public String f400574m;

    /* renamed from: n, reason: collision with root package name */
    public int f400575n;

    /* renamed from: o, reason: collision with root package name */
    public int f400576o;

    /* renamed from: p, reason: collision with root package name */
    public int f400577p;

    /* renamed from: q, reason: collision with root package name */
    public int f400578q;

    /* renamed from: r, reason: collision with root package name */
    public long f400579r;

    /* renamed from: s, reason: collision with root package name */
    public int f400580s;

    /* renamed from: t, reason: collision with root package name */
    public int f400581t;

    /* renamed from: u, reason: collision with root package name */
    public int f400582u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h64)) {
            return false;
        }
        h64 h64Var = (h64) fVar;
        return oy0.f.a(this.BaseRequest, h64Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f400568d), Integer.valueOf(h64Var.f400568d)) && oy0.f.a(this.f400569e, h64Var.f400569e) && oy0.f.a(this.f400570f, h64Var.f400570f) && oy0.f.a(Integer.valueOf(this.f400571g), Integer.valueOf(h64Var.f400571g)) && oy0.f.a(this.f400572h, h64Var.f400572h) && oy0.f.a(this.f400573i, h64Var.f400573i) && oy0.f.a(this.f400574m, h64Var.f400574m) && oy0.f.a(Integer.valueOf(this.f400575n), Integer.valueOf(h64Var.f400575n)) && oy0.f.a(Integer.valueOf(this.f400576o), Integer.valueOf(h64Var.f400576o)) && oy0.f.a(Integer.valueOf(this.f400577p), Integer.valueOf(h64Var.f400577p)) && oy0.f.a(Integer.valueOf(this.f400578q), Integer.valueOf(h64Var.f400578q)) && oy0.f.a(Long.valueOf(this.f400579r), Long.valueOf(h64Var.f400579r)) && oy0.f.a(Integer.valueOf(this.f400580s), Integer.valueOf(h64Var.f400580s)) && oy0.f.a(Integer.valueOf(this.f400581t), Integer.valueOf(h64Var.f400581t)) && oy0.f.a(Integer.valueOf(this.f400582u), Integer.valueOf(h64Var.f400582u));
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
            aVar.e(2, this.f400568d);
            String str = this.f400569e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f400570f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f400571g);
            String str3 = this.f400572h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f400573i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f400574m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f400575n);
            aVar.e(10, this.f400576o);
            aVar.e(11, this.f400577p);
            aVar.e(12, this.f400578q);
            aVar.h(13, this.f400579r);
            aVar.e(14, this.f400580s);
            aVar.e(15, this.f400581t);
            aVar.e(16, this.f400582u);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f400568d);
            String str6 = this.f400569e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f400570f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            int iE = i17 + gl5.a.e(5, this.f400571g);
            String str8 = this.f400572h;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            String str9 = this.f400573i;
            if (str9 != null) {
                iE += gl5.a.j(7, str9);
            }
            String str10 = this.f400574m;
            if (str10 != null) {
                iE += gl5.a.j(8, str10);
            }
            return iE + gl5.a.e(9, this.f400575n) + gl5.a.e(10, this.f400576o) + gl5.a.e(11, this.f400577p) + gl5.a.e(12, this.f400578q) + gl5.a.h(13, this.f400579r) + gl5.a.e(14, this.f400580s) + gl5.a.e(15, this.f400581t) + gl5.a.e(16, this.f400582u);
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
        h64 h64Var = (h64) objArr[1];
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
                    h64Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                h64Var.f400568d = aVar3.g(iIntValue);
                return 0;
            case 3:
                h64Var.f400569e = aVar3.k(iIntValue);
                return 0;
            case 4:
                h64Var.f400570f = aVar3.k(iIntValue);
                return 0;
            case 5:
                h64Var.f400571g = aVar3.g(iIntValue);
                return 0;
            case 6:
                h64Var.f400572h = aVar3.k(iIntValue);
                return 0;
            case 7:
                h64Var.f400573i = aVar3.k(iIntValue);
                return 0;
            case 8:
                h64Var.f400574m = aVar3.k(iIntValue);
                return 0;
            case 9:
                h64Var.f400575n = aVar3.g(iIntValue);
                return 0;
            case 10:
                h64Var.f400576o = aVar3.g(iIntValue);
                return 0;
            case 11:
                h64Var.f400577p = aVar3.g(iIntValue);
                return 0;
            case 12:
                h64Var.f400578q = aVar3.g(iIntValue);
                return 0;
            case 13:
                h64Var.f400579r = aVar3.i(iIntValue);
                return 0;
            case 14:
                h64Var.f400580s = aVar3.g(iIntValue);
                return 0;
            case 15:
                h64Var.f400581t = aVar3.g(iIntValue);
                return 0;
            case 16:
                h64Var.f400582u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
