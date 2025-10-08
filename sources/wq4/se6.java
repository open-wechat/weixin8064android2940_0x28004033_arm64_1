package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class se6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409842d;

    /* renamed from: e, reason: collision with root package name */
    public String f409843e;

    /* renamed from: f, reason: collision with root package name */
    public String f409844f;

    /* renamed from: g, reason: collision with root package name */
    public int f409845g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof se6)) {
            return false;
        }
        se6 se6Var = (se6) fVar;
        return oy0.f.a(this.BaseRequest, se6Var.BaseRequest) && oy0.f.a(this.f409842d, se6Var.f409842d) && oy0.f.a(this.f409843e, se6Var.f409843e) && oy0.f.a(this.f409844f, se6Var.f409844f) && oy0.f.a(Integer.valueOf(this.f409845g), Integer.valueOf(se6Var.f409845g));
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
            String str = this.f409842d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409843e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f409844f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f409845g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f409842d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f409843e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f409844f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            return i17 + gl5.a.e(5, this.f409845g);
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
        se6 se6Var = (se6) objArr[1];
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
                se6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            se6Var.f409842d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            se6Var.f409843e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            se6Var.f409844f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        se6Var.f409845g = aVar3.g(iIntValue);
        return 0;
    }
}
