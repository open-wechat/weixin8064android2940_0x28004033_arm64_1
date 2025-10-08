package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class id5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401495d;

    /* renamed from: e, reason: collision with root package name */
    public int f401496e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f401497f;

    /* renamed from: g, reason: collision with root package name */
    public long f401498g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof id5)) {
            return false;
        }
        id5 id5Var = (id5) fVar;
        return oy0.f.a(this.BaseRequest, id5Var.BaseRequest) && oy0.f.a(this.f401495d, id5Var.f401495d) && oy0.f.a(Integer.valueOf(this.f401496e), Integer.valueOf(id5Var.f401496e)) && oy0.f.a(this.f401497f, id5Var.f401497f) && oy0.f.a(Long.valueOf(this.f401498g), Long.valueOf(id5Var.f401498g));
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
            com.tencent.mm.protobuf.g gVar = this.f401495d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f401496e);
            nh5 nh5Var = this.f401497f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f401497f.writeFields(aVar);
            }
            aVar.h(5, this.f401498g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f401495d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            int iE = i17 + gl5.a.e(3, this.f401496e);
            nh5 nh5Var2 = this.f401497f;
            if (nh5Var2 != null) {
                iE += gl5.a.i(4, nh5Var2.computeSize());
            }
            return iE + gl5.a.h(5, this.f401498g);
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
        id5 id5Var = (id5) objArr[1];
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
                id5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            id5Var.f401495d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            id5Var.f401496e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            id5Var.f401498g = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            nh5 nh5Var3 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var3.b(bArr2);
            }
            id5Var.f401497f = nh5Var3;
        }
        return 0;
    }
}
