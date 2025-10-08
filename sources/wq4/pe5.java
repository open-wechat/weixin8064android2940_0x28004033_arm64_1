package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pe5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407313d;

    /* renamed from: e, reason: collision with root package name */
    public String f407314e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f407315f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pe5)) {
            return false;
        }
        pe5 pe5Var = (pe5) fVar;
        return oy0.f.a(this.BaseRequest, pe5Var.BaseRequest) && oy0.f.a(this.f407313d, pe5Var.f407313d) && oy0.f.a(this.f407314e, pe5Var.f407314e) && oy0.f.a(Boolean.valueOf(this.f407315f), Boolean.valueOf(pe5Var.f407315f));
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
            String str = this.f407313d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407314e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f407315f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f407313d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f407314e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.a(4, this.f407315f);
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
        pe5 pe5Var = (pe5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                pe5Var.f407313d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                pe5Var.f407314e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            pe5Var.f407315f = aVar3.c(iIntValue);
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
            pe5Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
