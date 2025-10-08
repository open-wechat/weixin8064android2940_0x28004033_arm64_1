package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ie3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401510d;

    /* renamed from: e, reason: collision with root package name */
    public int f401511e;

    /* renamed from: f, reason: collision with root package name */
    public String f401512f;

    /* renamed from: g, reason: collision with root package name */
    public String f401513g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ie3)) {
            return false;
        }
        ie3 ie3Var = (ie3) fVar;
        return oy0.f.a(this.BaseRequest, ie3Var.BaseRequest) && oy0.f.a(this.f401510d, ie3Var.f401510d) && oy0.f.a(Integer.valueOf(this.f401511e), Integer.valueOf(ie3Var.f401511e)) && oy0.f.a(this.f401512f, ie3Var.f401512f) && oy0.f.a(this.f401513g, ie3Var.f401513g);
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
            String str = this.f401510d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f401511e);
            String str2 = this.f401512f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f401513g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f401510d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f401511e);
            String str5 = this.f401512f;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f401513g;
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
        ie3 ie3Var = (ie3) objArr[1];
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
                ie3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ie3Var.f401510d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ie3Var.f401511e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ie3Var.f401512f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        ie3Var.f401513g = aVar3.k(iIntValue);
        return 0;
    }
}
