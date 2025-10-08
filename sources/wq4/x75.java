package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x75 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414072d;

    /* renamed from: e, reason: collision with root package name */
    public String f414073e;

    /* renamed from: f, reason: collision with root package name */
    public int f414074f;

    /* renamed from: g, reason: collision with root package name */
    public String f414075g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x75)) {
            return false;
        }
        x75 x75Var = (x75) fVar;
        return oy0.f.a(this.BaseRequest, x75Var.BaseRequest) && oy0.f.a(this.f414072d, x75Var.f414072d) && oy0.f.a(this.f414073e, x75Var.f414073e) && oy0.f.a(Integer.valueOf(this.f414074f), Integer.valueOf(x75Var.f414074f)) && oy0.f.a(this.f414075g, x75Var.f414075g);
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
            String str = this.f414072d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414073e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f414074f);
            String str3 = this.f414075g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f414072d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f414073e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f414074f);
            String str6 = this.f414075g;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        x75 x75Var = (x75) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                x75Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            x75Var.f414072d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            x75Var.f414073e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            x75Var.f414074f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        x75Var.f414075g = aVar3.k(iIntValue);
        return 0;
    }
}
