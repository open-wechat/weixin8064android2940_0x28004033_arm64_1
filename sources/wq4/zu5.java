package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zu5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f416395d;

    /* renamed from: e, reason: collision with root package name */
    public String f416396e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f416397f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zu5)) {
            return false;
        }
        zu5 zu5Var = (zu5) fVar;
        return oy0.f.a(this.BaseRequest, zu5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f416395d), Integer.valueOf(zu5Var.f416395d)) && oy0.f.a(this.f416396e, zu5Var.f416396e) && oy0.f.a(this.f416397f, zu5Var.f416397f);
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
            aVar.e(2, this.f416395d);
            String str = this.f416396e;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f416397f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f416395d);
            String str2 = this.f416396e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f416397f;
            return gVar2 != null ? i17 + gl5.a.b(4, gVar2) : i17;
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
        zu5 zu5Var = (zu5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                zu5Var.f416395d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                zu5Var.f416396e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            zu5Var.f416397f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            zu5Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
