package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ih6 extends df5 {

    /* renamed from: d */
    public String f401593d;

    /* renamed from: e */
    public int f401594e;

    /* renamed from: f */
    public boolean f401595f;

    /* renamed from: g */
    public int f401596g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ih6)) {
            return false;
        }
        ih6 ih6Var = (ih6) fVar;
        return oy0.f.a(this.BaseRequest, ih6Var.BaseRequest) && oy0.f.a(this.f401593d, ih6Var.f401593d) && oy0.f.a(Integer.valueOf(this.f401594e), Integer.valueOf(ih6Var.f401594e)) && oy0.f.a(Boolean.valueOf(this.f401595f), Boolean.valueOf(ih6Var.f401595f)) && oy0.f.a(Integer.valueOf(this.f401596g), Integer.valueOf(ih6Var.f401596g));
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
            String str = this.f401593d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f401594e);
            aVar.a(4, this.f401595f);
            aVar.e(5, this.f401596g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f401593d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f401594e) + gl5.a.a(4, this.f401595f) + gl5.a.e(5, this.f401596g);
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
        ih6 ih6Var = (ih6) objArr[1];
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
                ih6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ih6Var.f401593d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ih6Var.f401594e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ih6Var.f401595f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        ih6Var.f401596g = aVar3.g(iIntValue);
        return 0;
    }
}
