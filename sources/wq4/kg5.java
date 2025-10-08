package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class kg5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f403097d;

    /* renamed from: e, reason: collision with root package name */
    public int f403098e;

    /* renamed from: f, reason: collision with root package name */
    public int f403099f;

    /* renamed from: g, reason: collision with root package name */
    public int f403100g;

    /* renamed from: h, reason: collision with root package name */
    public String f403101h;

    /* renamed from: i, reason: collision with root package name */
    public String f403102i;

    /* renamed from: m, reason: collision with root package name */
    public int f403103m;

    /* renamed from: n, reason: collision with root package name */
    public long f403104n;

    /* renamed from: o, reason: collision with root package name */
    public String f403105o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kg5)) {
            return false;
        }
        kg5 kg5Var = (kg5) fVar;
        return oy0.f.a(this.BaseRequest, kg5Var.BaseRequest) && oy0.f.a(this.f403097d, kg5Var.f403097d) && oy0.f.a(Integer.valueOf(this.f403098e), Integer.valueOf(kg5Var.f403098e)) && oy0.f.a(Integer.valueOf(this.f403099f), Integer.valueOf(kg5Var.f403099f)) && oy0.f.a(Integer.valueOf(this.f403100g), Integer.valueOf(kg5Var.f403100g)) && oy0.f.a(this.f403101h, kg5Var.f403101h) && oy0.f.a(this.f403102i, kg5Var.f403102i) && oy0.f.a(Integer.valueOf(this.f403103m), Integer.valueOf(kg5Var.f403103m)) && oy0.f.a(Long.valueOf(this.f403104n), Long.valueOf(kg5Var.f403104n)) && oy0.f.a(this.f403105o, kg5Var.f403105o);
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
            String str = this.f403097d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f403098e);
            aVar.e(4, this.f403099f);
            aVar.e(5, this.f403100g);
            String str2 = this.f403101h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f403102i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f403103m);
            aVar.h(9, this.f403104n);
            String str4 = this.f403105o;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f403097d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f403098e) + gl5.a.e(4, this.f403099f) + gl5.a.e(5, this.f403100g);
            String str6 = this.f403101h;
            if (str6 != null) {
                iE += gl5.a.j(6, str6);
            }
            String str7 = this.f403102i;
            if (str7 != null) {
                iE += gl5.a.j(7, str7);
            }
            int iE2 = iE + gl5.a.e(8, this.f403103m) + gl5.a.h(9, this.f403104n);
            String str8 = this.f403105o;
            return str8 != null ? iE2 + gl5.a.j(10, str8) : iE2;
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
        kg5 kg5Var = (kg5) objArr[1];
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
                    kg5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                kg5Var.f403097d = aVar3.k(iIntValue);
                return 0;
            case 3:
                kg5Var.f403098e = aVar3.g(iIntValue);
                return 0;
            case 4:
                kg5Var.f403099f = aVar3.g(iIntValue);
                return 0;
            case 5:
                kg5Var.f403100g = aVar3.g(iIntValue);
                return 0;
            case 6:
                kg5Var.f403101h = aVar3.k(iIntValue);
                return 0;
            case 7:
                kg5Var.f403102i = aVar3.k(iIntValue);
                return 0;
            case 8:
                kg5Var.f403103m = aVar3.g(iIntValue);
                return 0;
            case 9:
                kg5Var.f403104n = aVar3.i(iIntValue);
                return 0;
            case 10:
                kg5Var.f403105o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
