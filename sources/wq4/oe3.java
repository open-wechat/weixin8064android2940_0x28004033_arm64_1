package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class oe3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406512d;

    /* renamed from: e, reason: collision with root package name */
    public String f406513e;

    /* renamed from: f, reason: collision with root package name */
    public String f406514f;

    /* renamed from: g, reason: collision with root package name */
    public String f406515g;

    /* renamed from: h, reason: collision with root package name */
    public String f406516h;

    /* renamed from: i, reason: collision with root package name */
    public int f406517i;

    /* renamed from: m, reason: collision with root package name */
    public int f406518m;

    /* renamed from: n, reason: collision with root package name */
    public int f406519n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oe3)) {
            return false;
        }
        oe3 oe3Var = (oe3) fVar;
        return oy0.f.a(this.BaseRequest, oe3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f406512d), Integer.valueOf(oe3Var.f406512d)) && oy0.f.a(this.f406513e, oe3Var.f406513e) && oy0.f.a(this.f406514f, oe3Var.f406514f) && oy0.f.a(this.f406515g, oe3Var.f406515g) && oy0.f.a(this.f406516h, oe3Var.f406516h) && oy0.f.a(Integer.valueOf(this.f406517i), Integer.valueOf(oe3Var.f406517i)) && oy0.f.a(Integer.valueOf(this.f406518m), Integer.valueOf(oe3Var.f406518m)) && oy0.f.a(Integer.valueOf(this.f406519n), Integer.valueOf(oe3Var.f406519n));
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
            aVar.e(2, this.f406512d);
            String str = this.f406513e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f406514f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f406515g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f406516h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f406517i);
            aVar.e(8, this.f406518m);
            aVar.e(9, this.f406519n);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406512d);
            String str5 = this.f406513e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f406514f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f406515g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f406516h;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            return i17 + gl5.a.e(7, this.f406517i) + gl5.a.e(8, this.f406518m) + gl5.a.e(9, this.f406519n);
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
        oe3 oe3Var = (oe3) objArr[1];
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
                    oe3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                oe3Var.f406512d = aVar3.g(iIntValue);
                return 0;
            case 3:
                oe3Var.f406513e = aVar3.k(iIntValue);
                return 0;
            case 4:
                oe3Var.f406514f = aVar3.k(iIntValue);
                return 0;
            case 5:
                oe3Var.f406515g = aVar3.k(iIntValue);
                return 0;
            case 6:
                oe3Var.f406516h = aVar3.k(iIntValue);
                return 0;
            case 7:
                oe3Var.f406517i = aVar3.g(iIntValue);
                return 0;
            case 8:
                oe3Var.f406518m = aVar3.g(iIntValue);
                return 0;
            case 9:
                oe3Var.f406519n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
