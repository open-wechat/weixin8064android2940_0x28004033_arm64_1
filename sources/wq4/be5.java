package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class be5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395508d;

    /* renamed from: e, reason: collision with root package name */
    public String f395509e;

    /* renamed from: f, reason: collision with root package name */
    public int f395510f;

    /* renamed from: g, reason: collision with root package name */
    public String f395511g;

    /* renamed from: h, reason: collision with root package name */
    public int f395512h;

    /* renamed from: i, reason: collision with root package name */
    public String f395513i;

    /* renamed from: m, reason: collision with root package name */
    public String f395514m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof be5)) {
            return false;
        }
        be5 be5Var = (be5) fVar;
        return oy0.f.a(this.BaseRequest, be5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f395508d), Integer.valueOf(be5Var.f395508d)) && oy0.f.a(this.f395509e, be5Var.f395509e) && oy0.f.a(Integer.valueOf(this.f395510f), Integer.valueOf(be5Var.f395510f)) && oy0.f.a(this.f395511g, be5Var.f395511g) && oy0.f.a(Integer.valueOf(this.f395512h), Integer.valueOf(be5Var.f395512h)) && oy0.f.a(this.f395513i, be5Var.f395513i) && oy0.f.a(this.f395514m, be5Var.f395514m);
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
            aVar.e(2, this.f395508d);
            String str = this.f395509e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f395510f);
            String str2 = this.f395511g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f395512h);
            String str3 = this.f395513i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f395514m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395508d);
            String str5 = this.f395509e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f395510f);
            String str6 = this.f395511g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            int iE2 = iE + gl5.a.e(6, this.f395512h);
            String str7 = this.f395513i;
            if (str7 != null) {
                iE2 += gl5.a.j(7, str7);
            }
            String str8 = this.f395514m;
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
        be5 be5Var = (be5) objArr[1];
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
                    be5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                be5Var.f395508d = aVar3.g(iIntValue);
                return 0;
            case 3:
                be5Var.f395509e = aVar3.k(iIntValue);
                return 0;
            case 4:
                be5Var.f395510f = aVar3.g(iIntValue);
                return 0;
            case 5:
                be5Var.f395511g = aVar3.k(iIntValue);
                return 0;
            case 6:
                be5Var.f395512h = aVar3.g(iIntValue);
                return 0;
            case 7:
                be5Var.f395513i = aVar3.k(iIntValue);
                return 0;
            case 8:
                be5Var.f395514m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
