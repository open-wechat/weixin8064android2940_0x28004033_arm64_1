package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fg5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f399059d;

    /* renamed from: e, reason: collision with root package name */
    public String f399060e;

    /* renamed from: f, reason: collision with root package name */
    public String f399061f;

    /* renamed from: g, reason: collision with root package name */
    public String f399062g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fg5)) {
            return false;
        }
        fg5 fg5Var = (fg5) fVar;
        return oy0.f.a(this.BaseRequest, fg5Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f399059d), Long.valueOf(fg5Var.f399059d)) && oy0.f.a(this.f399060e, fg5Var.f399060e) && oy0.f.a(this.f399061f, fg5Var.f399061f) && oy0.f.a(this.f399062g, fg5Var.f399062g);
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
            aVar.h(2, this.f399059d);
            String str = this.f399060e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399061f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f399062g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f399059d);
            String str4 = this.f399060e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f399061f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f399062g;
            return str6 != null ? i17 + gl5.a.j(5, str6) : i17;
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
        fg5 fg5Var = (fg5) objArr[1];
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
                fg5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            fg5Var.f399059d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fg5Var.f399060e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fg5Var.f399061f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        fg5Var.f399062g = aVar3.k(iIntValue);
        return 0;
    }
}
