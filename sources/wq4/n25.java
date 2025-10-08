package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class n25 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405328d;

    /* renamed from: e, reason: collision with root package name */
    public String f405329e;

    /* renamed from: f, reason: collision with root package name */
    public int f405330f;

    /* renamed from: g, reason: collision with root package name */
    public long f405331g;

    /* renamed from: h, reason: collision with root package name */
    public int f405332h;

    /* renamed from: i, reason: collision with root package name */
    public String f405333i;

    /* renamed from: m, reason: collision with root package name */
    public int f405334m;

    /* renamed from: n, reason: collision with root package name */
    public int f405335n;

    /* renamed from: o, reason: collision with root package name */
    public int f405336o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n25)) {
            return false;
        }
        n25 n25Var = (n25) fVar;
        return oy0.f.a(this.BaseRequest, n25Var.BaseRequest) && oy0.f.a(this.f405328d, n25Var.f405328d) && oy0.f.a(this.f405329e, n25Var.f405329e) && oy0.f.a(Integer.valueOf(this.f405330f), Integer.valueOf(n25Var.f405330f)) && oy0.f.a(Long.valueOf(this.f405331g), Long.valueOf(n25Var.f405331g)) && oy0.f.a(Integer.valueOf(this.f405332h), Integer.valueOf(n25Var.f405332h)) && oy0.f.a(this.f405333i, n25Var.f405333i) && oy0.f.a(Integer.valueOf(this.f405334m), Integer.valueOf(n25Var.f405334m)) && oy0.f.a(Integer.valueOf(this.f405335n), Integer.valueOf(n25Var.f405335n)) && oy0.f.a(Integer.valueOf(this.f405336o), Integer.valueOf(n25Var.f405336o));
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
            String str = this.f405328d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f405329e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f405330f);
            aVar.h(5, this.f405331g);
            aVar.e(6, this.f405332h);
            String str3 = this.f405333i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f405334m);
            aVar.e(9, this.f405335n);
            aVar.e(10, this.f405336o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f405328d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f405329e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f405330f) + gl5.a.h(5, this.f405331g) + gl5.a.e(6, this.f405332h);
            String str6 = this.f405333i;
            if (str6 != null) {
                iE += gl5.a.j(7, str6);
            }
            return iE + gl5.a.e(8, this.f405334m) + gl5.a.e(9, this.f405335n) + gl5.a.e(10, this.f405336o);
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
        n25 n25Var = (n25) objArr[1];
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
                    n25Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                n25Var.f405328d = aVar3.k(iIntValue);
                return 0;
            case 3:
                n25Var.f405329e = aVar3.k(iIntValue);
                return 0;
            case 4:
                n25Var.f405330f = aVar3.g(iIntValue);
                return 0;
            case 5:
                n25Var.f405331g = aVar3.i(iIntValue);
                return 0;
            case 6:
                n25Var.f405332h = aVar3.g(iIntValue);
                return 0;
            case 7:
                n25Var.f405333i = aVar3.k(iIntValue);
                return 0;
            case 8:
                n25Var.f405334m = aVar3.g(iIntValue);
                return 0;
            case 9:
                n25Var.f405335n = aVar3.g(iIntValue);
                return 0;
            case 10:
                n25Var.f405336o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
