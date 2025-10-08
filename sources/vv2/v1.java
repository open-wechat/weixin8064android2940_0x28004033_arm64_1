package vv2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class v1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f386831d;

    /* renamed from: e, reason: collision with root package name */
    public String f386832e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f386833f;

    /* renamed from: g, reason: collision with root package name */
    public String f386834g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f386835h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f386836i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) fVar;
        return oy0.f.a(this.BaseRequest, v1Var.BaseRequest) && oy0.f.a(this.f386831d, v1Var.f386831d) && oy0.f.a(this.f386832e, v1Var.f386832e) && oy0.f.a(Boolean.valueOf(this.f386833f), Boolean.valueOf(v1Var.f386833f)) && oy0.f.a(this.f386834g, v1Var.f386834g) && oy0.f.a(Boolean.valueOf(this.f386835h), Boolean.valueOf(v1Var.f386835h)) && oy0.f.a(Boolean.valueOf(this.f386836i), Boolean.valueOf(v1Var.f386836i));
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
            String str = this.f386831d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f386832e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f386833f);
            String str3 = this.f386834g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.a(6, this.f386835h);
            aVar.a(7, this.f386836i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f386831d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f386832e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iA = i17 + gl5.a.a(4, this.f386833f);
            String str6 = this.f386834g;
            if (str6 != null) {
                iA += gl5.a.j(5, str6);
            }
            return iA + gl5.a.a(6, this.f386835h) + gl5.a.a(7, this.f386836i);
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
        v1 v1Var = (v1) objArr[1];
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
                    v1Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                v1Var.f386831d = aVar3.k(iIntValue);
                return 0;
            case 3:
                v1Var.f386832e = aVar3.k(iIntValue);
                return 0;
            case 4:
                v1Var.f386833f = aVar3.c(iIntValue);
                return 0;
            case 5:
                v1Var.f386834g = aVar3.k(iIntValue);
                return 0;
            case 6:
                v1Var.f386835h = aVar3.c(iIntValue);
                return 0;
            case 7:
                v1Var.f386836i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
