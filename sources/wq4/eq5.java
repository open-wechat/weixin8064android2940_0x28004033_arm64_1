package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class eq5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398402d;

    /* renamed from: e, reason: collision with root package name */
    public String f398403e;

    /* renamed from: f, reason: collision with root package name */
    public String f398404f;

    /* renamed from: g, reason: collision with root package name */
    public int f398405g;

    /* renamed from: h, reason: collision with root package name */
    public String f398406h;

    /* renamed from: i, reason: collision with root package name */
    public int f398407i;

    /* renamed from: m, reason: collision with root package name */
    public String f398408m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eq5)) {
            return false;
        }
        eq5 eq5Var = (eq5) fVar;
        return oy0.f.a(this.BaseRequest, eq5Var.BaseRequest) && oy0.f.a(this.f398402d, eq5Var.f398402d) && oy0.f.a(this.f398403e, eq5Var.f398403e) && oy0.f.a(this.f398404f, eq5Var.f398404f) && oy0.f.a(Integer.valueOf(this.f398405g), Integer.valueOf(eq5Var.f398405g)) && oy0.f.a(this.f398406h, eq5Var.f398406h) && oy0.f.a(Integer.valueOf(this.f398407i), Integer.valueOf(eq5Var.f398407i)) && oy0.f.a(this.f398408m, eq5Var.f398408m);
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
            com.tencent.mm.protobuf.g gVar = this.f398402d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            String str = this.f398403e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f398404f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f398405g);
            String str3 = this.f398406h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f398407i);
            String str4 = this.f398408m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f398402d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            String str5 = this.f398403e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f398404f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            int iE = i17 + gl5.a.e(5, this.f398405g);
            String str7 = this.f398406h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            int iE2 = iE + gl5.a.e(7, this.f398407i);
            String str8 = this.f398408m;
            return str8 != null ? iE2 + gl5.a.j(8, str8) : iE2;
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
        eq5 eq5Var = (eq5) objArr[1];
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
                    eq5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                eq5Var.f398402d = aVar3.d(iIntValue);
                return 0;
            case 3:
                eq5Var.f398403e = aVar3.k(iIntValue);
                return 0;
            case 4:
                eq5Var.f398404f = aVar3.k(iIntValue);
                return 0;
            case 5:
                eq5Var.f398405g = aVar3.g(iIntValue);
                return 0;
            case 6:
                eq5Var.f398406h = aVar3.k(iIntValue);
                return 0;
            case 7:
                eq5Var.f398407i = aVar3.g(iIntValue);
                return 0;
            case 8:
                eq5Var.f398408m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
