package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ni5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f405674d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f405675e;

    /* renamed from: f, reason: collision with root package name */
    public nh f405676f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ni5)) {
            return false;
        }
        ni5 ni5Var = (ni5) fVar;
        return oy0.f.a(this.BaseRequest, ni5Var.BaseRequest) && oy0.f.a(this.f405674d, ni5Var.f405674d) && oy0.f.a(Boolean.valueOf(this.f405675e), Boolean.valueOf(ni5Var.f405675e)) && oy0.f.a(this.f405676f, ni5Var.f405676f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405674d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            aVar.a(3, this.f405675e);
            nh nhVar = this.f405676f;
            if (nhVar != null) {
                aVar.i(4, nhVar.computeSize());
                this.f405676f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 1, linkedList) + gl5.a.a(3, this.f405675e);
            nh nhVar2 = this.f405676f;
            return nhVar2 != null ? i17 + gl5.a.i(4, nhVar2.computeSize()) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ni5 ni5Var = (ni5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                ni5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ni5Var.f405674d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            ni5Var.f405675e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            nh nhVar3 = new nh();
            if (bArr3 != null && bArr3.length > 0) {
                nhVar3.parseFrom(bArr3);
            }
            ni5Var.f405676f = nhVar3;
        }
        return 0;
    }
}
