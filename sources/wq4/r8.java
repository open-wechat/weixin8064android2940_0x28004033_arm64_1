package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class r8 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f408837d;

    /* renamed from: e, reason: collision with root package name */
    public String f408838e;

    /* renamed from: f, reason: collision with root package name */
    public long f408839f;

    /* renamed from: g, reason: collision with root package name */
    public int f408840g;

    /* renamed from: h, reason: collision with root package name */
    public int f408841h;

    /* renamed from: i, reason: collision with root package name */
    public String f408842i;

    /* renamed from: m, reason: collision with root package name */
    public int f408843m;

    /* renamed from: n, reason: collision with root package name */
    public int f408844n;

    /* renamed from: o, reason: collision with root package name */
    public int f408845o;

    /* renamed from: p, reason: collision with root package name */
    public int f408846p;

    /* renamed from: q, reason: collision with root package name */
    public String f408847q;

    /* renamed from: r, reason: collision with root package name */
    public long f408848r;

    /* renamed from: s, reason: collision with root package name */
    public int f408849s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r8)) {
            return false;
        }
        r8 r8Var = (r8) fVar;
        return oy0.f.a(this.BaseRequest, r8Var.BaseRequest) && oy0.f.a(this.f408837d, r8Var.f408837d) && oy0.f.a(this.f408838e, r8Var.f408838e) && oy0.f.a(Long.valueOf(this.f408839f), Long.valueOf(r8Var.f408839f)) && oy0.f.a(Integer.valueOf(this.f408840g), Integer.valueOf(r8Var.f408840g)) && oy0.f.a(Integer.valueOf(this.f408841h), Integer.valueOf(r8Var.f408841h)) && oy0.f.a(this.f408842i, r8Var.f408842i) && oy0.f.a(Integer.valueOf(this.f408843m), Integer.valueOf(r8Var.f408843m)) && oy0.f.a(Integer.valueOf(this.f408844n), Integer.valueOf(r8Var.f408844n)) && oy0.f.a(Integer.valueOf(this.f408845o), Integer.valueOf(r8Var.f408845o)) && oy0.f.a(Integer.valueOf(this.f408846p), Integer.valueOf(r8Var.f408846p)) && oy0.f.a(this.f408847q, r8Var.f408847q) && oy0.f.a(Long.valueOf(this.f408848r), Long.valueOf(r8Var.f408848r)) && oy0.f.a(Integer.valueOf(this.f408849s), Integer.valueOf(r8Var.f408849s));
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
            String str = this.f408837d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f408838e;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f408839f);
            aVar.e(6, this.f408840g);
            aVar.e(7, this.f408841h);
            String str3 = this.f408842i;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f408843m);
            aVar.e(10, this.f408844n);
            aVar.e(11, this.f408845o);
            aVar.e(12, this.f408846p);
            String str4 = this.f408847q;
            if (str4 != null) {
                aVar.j(13, str4);
            }
            aVar.h(14, this.f408848r);
            aVar.e(15, this.f408849s);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str5 = this.f408837d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f408838e;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            int iH = i17 + gl5.a.h(5, this.f408839f) + gl5.a.e(6, this.f408840g) + gl5.a.e(7, this.f408841h);
            String str7 = this.f408842i;
            if (str7 != null) {
                iH += gl5.a.j(8, str7);
            }
            int iE = iH + gl5.a.e(9, this.f408843m) + gl5.a.e(10, this.f408844n) + gl5.a.e(11, this.f408845o) + gl5.a.e(12, this.f408846p);
            String str8 = this.f408847q;
            if (str8 != null) {
                iE += gl5.a.j(13, str8);
            }
            return iE + gl5.a.h(14, this.f408848r) + gl5.a.e(15, this.f408849s);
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
        r8 r8Var = (r8) objArr[1];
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
                    r8Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                r8Var.f408837d = aVar3.k(iIntValue);
                return 0;
            case 3:
            default:
                return -1;
            case 4:
                r8Var.f408838e = aVar3.k(iIntValue);
                return 0;
            case 5:
                r8Var.f408839f = aVar3.i(iIntValue);
                return 0;
            case 6:
                r8Var.f408840g = aVar3.g(iIntValue);
                return 0;
            case 7:
                r8Var.f408841h = aVar3.g(iIntValue);
                return 0;
            case 8:
                r8Var.f408842i = aVar3.k(iIntValue);
                return 0;
            case 9:
                r8Var.f408843m = aVar3.g(iIntValue);
                return 0;
            case 10:
                r8Var.f408844n = aVar3.g(iIntValue);
                return 0;
            case 11:
                r8Var.f408845o = aVar3.g(iIntValue);
                return 0;
            case 12:
                r8Var.f408846p = aVar3.g(iIntValue);
                return 0;
            case 13:
                r8Var.f408847q = aVar3.k(iIntValue);
                return 0;
            case 14:
                r8Var.f408848r = aVar3.i(iIntValue);
                return 0;
            case 15:
                r8Var.f408849s = aVar3.g(iIntValue);
                return 0;
        }
    }
}
