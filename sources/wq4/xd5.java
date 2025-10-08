package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xd5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public gg4 f414227d;

    /* renamed from: e, reason: collision with root package name */
    public String f414228e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xd5)) {
            return false;
        }
        xd5 xd5Var = (xd5) fVar;
        return oy0.f.a(this.BaseRequest, xd5Var.BaseRequest) && oy0.f.a(this.f414227d, xd5Var.f414227d) && oy0.f.a(this.f414228e, xd5Var.f414228e);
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
            gg4 gg4Var = this.f414227d;
            if (gg4Var != null) {
                aVar.i(2, gg4Var.computeSize());
                this.f414227d.writeFields(aVar);
            }
            String str = this.f414228e;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            gg4 gg4Var2 = this.f414227d;
            if (gg4Var2 != null) {
                i17 += gl5.a.i(2, gg4Var2.computeSize());
            }
            String str2 = this.f414228e;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        xd5 xd5Var = (xd5) objArr[1];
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
                xd5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            xd5Var.f414228e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            gg4 gg4Var3 = new gg4();
            if (bArr2 != null && bArr2.length > 0) {
                gg4Var3.parseFrom(bArr2);
            }
            xd5Var.f414227d = gg4Var3;
        }
        return 0;
    }
}
