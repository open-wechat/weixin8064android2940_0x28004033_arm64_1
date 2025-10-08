package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class x25 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413952d;

    /* renamed from: e, reason: collision with root package name */
    public long f413953e;

    /* renamed from: f, reason: collision with root package name */
    public int f413954f;

    /* renamed from: g, reason: collision with root package name */
    public int f413955g;

    /* renamed from: h, reason: collision with root package name */
    public int f413956h;

    /* renamed from: i, reason: collision with root package name */
    public int f413957i;

    /* renamed from: m, reason: collision with root package name */
    public int f413958m;

    /* renamed from: n, reason: collision with root package name */
    public String f413959n;

    /* renamed from: o, reason: collision with root package name */
    public int f413960o;

    /* renamed from: p, reason: collision with root package name */
    public String f413961p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x25)) {
            return false;
        }
        x25 x25Var = (x25) fVar;
        return oy0.f.a(this.BaseResponse, x25Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413952d), Integer.valueOf(x25Var.f413952d)) && oy0.f.a(Long.valueOf(this.f413953e), Long.valueOf(x25Var.f413953e)) && oy0.f.a(Integer.valueOf(this.f413954f), Integer.valueOf(x25Var.f413954f)) && oy0.f.a(Integer.valueOf(this.f413955g), Integer.valueOf(x25Var.f413955g)) && oy0.f.a(Integer.valueOf(this.f413956h), Integer.valueOf(x25Var.f413956h)) && oy0.f.a(Integer.valueOf(this.f413957i), Integer.valueOf(x25Var.f413957i)) && oy0.f.a(Integer.valueOf(this.f413958m), Integer.valueOf(x25Var.f413958m)) && oy0.f.a(this.f413959n, x25Var.f413959n) && oy0.f.a(Integer.valueOf(this.f413960o), Integer.valueOf(x25Var.f413960o)) && oy0.f.a(this.f413961p, x25Var.f413961p);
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
            aVar.e(3, this.f413952d);
            aVar.h(4, this.f413953e);
            aVar.e(5, this.f413954f);
            aVar.e(6, this.f413955g);
            aVar.e(7, this.f413956h);
            aVar.e(8, this.f413957i);
            aVar.e(9, this.f413958m);
            String str = this.f413959n;
            if (str != null) {
                aVar.j(10, str);
            }
            aVar.e(11, this.f413960o);
            String str2 = this.f413961p;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(3, this.f413952d) + gl5.a.h(4, this.f413953e) + gl5.a.e(5, this.f413954f) + gl5.a.e(6, this.f413955g) + gl5.a.e(7, this.f413956h) + gl5.a.e(8, this.f413957i) + gl5.a.e(9, this.f413958m);
            String str3 = this.f413959n;
            if (str3 != null) {
                i17 += gl5.a.j(10, str3);
            }
            int iE = i17 + gl5.a.e(11, this.f413960o);
            String str4 = this.f413961p;
            return str4 != null ? iE + gl5.a.j(12, str4) : iE;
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
        x25 x25Var = (x25) objArr[1];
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
                    x25Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
            default:
                return -1;
            case 3:
                x25Var.f413952d = aVar3.g(iIntValue);
                return 0;
            case 4:
                x25Var.f413953e = aVar3.i(iIntValue);
                return 0;
            case 5:
                x25Var.f413954f = aVar3.g(iIntValue);
                return 0;
            case 6:
                x25Var.f413955g = aVar3.g(iIntValue);
                return 0;
            case 7:
                x25Var.f413956h = aVar3.g(iIntValue);
                return 0;
            case 8:
                x25Var.f413957i = aVar3.g(iIntValue);
                return 0;
            case 9:
                x25Var.f413958m = aVar3.g(iIntValue);
                return 0;
            case 10:
                x25Var.f413959n = aVar3.k(iIntValue);
                return 0;
            case 11:
                x25Var.f413960o = aVar3.g(iIntValue);
                return 0;
            case 12:
                x25Var.f413961p = aVar3.k(iIntValue);
                return 0;
        }
    }
}
