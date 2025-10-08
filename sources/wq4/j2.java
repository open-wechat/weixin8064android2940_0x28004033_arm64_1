package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402039d;

    /* renamed from: e, reason: collision with root package name */
    public String f402040e;

    /* renamed from: f, reason: collision with root package name */
    public int f402041f;

    /* renamed from: g, reason: collision with root package name */
    public String f402042g;

    /* renamed from: h, reason: collision with root package name */
    public String f402043h;

    /* renamed from: i, reason: collision with root package name */
    public String f402044i;

    /* renamed from: m, reason: collision with root package name */
    public long f402045m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) fVar;
        return oy0.f.a(this.BaseRequest, j2Var.BaseRequest) && oy0.f.a(this.f402039d, j2Var.f402039d) && oy0.f.a(this.f402040e, j2Var.f402040e) && oy0.f.a(Integer.valueOf(this.f402041f), Integer.valueOf(j2Var.f402041f)) && oy0.f.a(this.f402042g, j2Var.f402042g) && oy0.f.a(this.f402043h, j2Var.f402043h) && oy0.f.a(this.f402044i, j2Var.f402044i) && oy0.f.a(Long.valueOf(this.f402045m), Long.valueOf(j2Var.f402045m));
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
            String str = this.f402039d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402040e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f402041f);
            String str3 = this.f402042g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f402043h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f402044i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.h(8, this.f402045m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f402039d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f402040e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            int iE = i17 + gl5.a.e(4, this.f402041f);
            String str8 = this.f402042g;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            String str9 = this.f402043h;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f402044i;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            return iE + gl5.a.h(8, this.f402045m);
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
        j2 j2Var = (j2) objArr[1];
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
                    j2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                j2Var.f402039d = aVar3.k(iIntValue);
                return 0;
            case 3:
                j2Var.f402040e = aVar3.k(iIntValue);
                return 0;
            case 4:
                j2Var.f402041f = aVar3.g(iIntValue);
                return 0;
            case 5:
                j2Var.f402042g = aVar3.k(iIntValue);
                return 0;
            case 6:
                j2Var.f402043h = aVar3.k(iIntValue);
                return 0;
            case 7:
                j2Var.f402044i = aVar3.k(iIntValue);
                return 0;
            case 8:
                j2Var.f402045m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
