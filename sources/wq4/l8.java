package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class l8 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f403830d;

    /* renamed from: e, reason: collision with root package name */
    public int f403831e;

    /* renamed from: f, reason: collision with root package name */
    public int f403832f;

    /* renamed from: g, reason: collision with root package name */
    public int f403833g;

    /* renamed from: h, reason: collision with root package name */
    public int f403834h;

    /* renamed from: i, reason: collision with root package name */
    public int f403835i;

    /* renamed from: m, reason: collision with root package name */
    public int f403836m;

    /* renamed from: n, reason: collision with root package name */
    public String f403837n;

    /* renamed from: o, reason: collision with root package name */
    public long f403838o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l8)) {
            return false;
        }
        l8 l8Var = (l8) fVar;
        return oy0.f.a(this.BaseRequest, l8Var.BaseRequest) && oy0.f.a(this.f403830d, l8Var.f403830d) && oy0.f.a(Integer.valueOf(this.f403831e), Integer.valueOf(l8Var.f403831e)) && oy0.f.a(Integer.valueOf(this.f403832f), Integer.valueOf(l8Var.f403832f)) && oy0.f.a(Integer.valueOf(this.f403833g), Integer.valueOf(l8Var.f403833g)) && oy0.f.a(Integer.valueOf(this.f403834h), Integer.valueOf(l8Var.f403834h)) && oy0.f.a(Integer.valueOf(this.f403835i), Integer.valueOf(l8Var.f403835i)) && oy0.f.a(Integer.valueOf(this.f403836m), Integer.valueOf(l8Var.f403836m)) && oy0.f.a(this.f403837n, l8Var.f403837n) && oy0.f.a(Long.valueOf(this.f403838o), Long.valueOf(l8Var.f403838o));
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
            String str = this.f403830d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(4, this.f403831e);
            aVar.e(6, this.f403832f);
            aVar.e(7, this.f403833g);
            aVar.e(8, this.f403834h);
            aVar.e(9, this.f403835i);
            aVar.e(10, this.f403836m);
            String str2 = this.f403837n;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            aVar.h(12, this.f403838o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f403830d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f403831e) + gl5.a.e(6, this.f403832f) + gl5.a.e(7, this.f403833g) + gl5.a.e(8, this.f403834h) + gl5.a.e(9, this.f403835i) + gl5.a.e(10, this.f403836m);
            String str4 = this.f403837n;
            if (str4 != null) {
                iE += gl5.a.j(11, str4);
            }
            return iE + gl5.a.h(12, this.f403838o);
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
        l8 l8Var = (l8) objArr[1];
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
                    l8Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                l8Var.f403830d = aVar3.k(iIntValue);
                return 0;
            case 3:
            case 5:
            default:
                return -1;
            case 4:
                l8Var.f403831e = aVar3.g(iIntValue);
                return 0;
            case 6:
                l8Var.f403832f = aVar3.g(iIntValue);
                return 0;
            case 7:
                l8Var.f403833g = aVar3.g(iIntValue);
                return 0;
            case 8:
                l8Var.f403834h = aVar3.g(iIntValue);
                return 0;
            case 9:
                l8Var.f403835i = aVar3.g(iIntValue);
                return 0;
            case 10:
                l8Var.f403836m = aVar3.g(iIntValue);
                return 0;
            case 11:
                l8Var.f403837n = aVar3.k(iIntValue);
                return 0;
            case 12:
                l8Var.f403838o = aVar3.i(iIntValue);
                return 0;
        }
    }
}
