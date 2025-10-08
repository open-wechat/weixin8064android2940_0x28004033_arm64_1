package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class by4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395980d;

    /* renamed from: e, reason: collision with root package name */
    public int f395981e;

    /* renamed from: f, reason: collision with root package name */
    public String f395982f;

    /* renamed from: g, reason: collision with root package name */
    public String f395983g;

    /* renamed from: h, reason: collision with root package name */
    public String f395984h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof by4)) {
            return false;
        }
        by4 by4Var = (by4) fVar;
        return oy0.f.a(this.BaseRequest, by4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f395980d), Integer.valueOf(by4Var.f395980d)) && oy0.f.a(Integer.valueOf(this.f395981e), Integer.valueOf(by4Var.f395981e)) && oy0.f.a(this.f395982f, by4Var.f395982f) && oy0.f.a(this.f395983g, by4Var.f395983g) && oy0.f.a(this.f395984h, by4Var.f395984h);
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
            aVar.e(2, this.f395980d);
            aVar.e(3, this.f395981e);
            String str = this.f395982f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f395983g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f395984h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395980d) + gl5.a.e(3, this.f395981e);
            String str4 = this.f395982f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f395983g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            String str6 = this.f395984h;
            return str6 != null ? i17 + gl5.a.j(6, str6) : i17;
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
        by4 by4Var = (by4) objArr[1];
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
                    by4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                by4Var.f395980d = aVar3.g(iIntValue);
                return 0;
            case 3:
                by4Var.f395981e = aVar3.g(iIntValue);
                return 0;
            case 4:
                by4Var.f395982f = aVar3.k(iIntValue);
                return 0;
            case 5:
                by4Var.f395983g = aVar3.k(iIntValue);
                return 0;
            case 6:
                by4Var.f395984h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
