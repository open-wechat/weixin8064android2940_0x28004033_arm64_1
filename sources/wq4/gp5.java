package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gp5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400136d;

    /* renamed from: e, reason: collision with root package name */
    public int f400137e;

    /* renamed from: f, reason: collision with root package name */
    public String f400138f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f400139g;

    /* renamed from: h, reason: collision with root package name */
    public int f400140h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gp5)) {
            return false;
        }
        gp5 gp5Var = (gp5) fVar;
        return oy0.f.a(this.BaseRequest, gp5Var.BaseRequest) && oy0.f.a(this.f400136d, gp5Var.f400136d) && oy0.f.a(Integer.valueOf(this.f400137e), Integer.valueOf(gp5Var.f400137e)) && oy0.f.a(this.f400138f, gp5Var.f400138f) && oy0.f.a(Boolean.valueOf(this.f400139g), Boolean.valueOf(gp5Var.f400139g)) && oy0.f.a(Integer.valueOf(this.f400140h), Integer.valueOf(gp5Var.f400140h));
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
            String str = this.f400136d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f400137e);
            String str2 = this.f400138f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(5, this.f400139g);
            aVar.e(6, this.f400140h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f400136d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f400137e);
            String str4 = this.f400138f;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            return iE + gl5.a.a(5, this.f400139g) + gl5.a.e(6, this.f400140h);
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
        gp5 gp5Var = (gp5) objArr[1];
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
                    gp5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gp5Var.f400136d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gp5Var.f400137e = aVar3.g(iIntValue);
                return 0;
            case 4:
                gp5Var.f400138f = aVar3.k(iIntValue);
                return 0;
            case 5:
                gp5Var.f400139g = aVar3.c(iIntValue);
                return 0;
            case 6:
                gp5Var.f400140h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
