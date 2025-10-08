package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class nd5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f405598d;

    /* renamed from: e, reason: collision with root package name */
    public long f405599e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f405600f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public sa0 f405601g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nd5)) {
            return false;
        }
        nd5 nd5Var = (nd5) fVar;
        return oy0.f.a(this.BaseRequest, nd5Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f405598d), Long.valueOf(nd5Var.f405598d)) && oy0.f.a(Long.valueOf(this.f405599e), Long.valueOf(nd5Var.f405599e)) && oy0.f.a(this.f405600f, nd5Var.f405600f) && oy0.f.a(this.f405601g, nd5Var.f405601g);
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
            aVar.h(2, this.f405598d);
            aVar.h(3, this.f405599e);
            aVar.g(4, 8, this.f405600f);
            sa0 sa0Var = this.f405601g;
            if (sa0Var != null) {
                aVar.i(5, sa0Var.computeSize());
                this.f405601g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f405598d) + gl5.a.h(3, this.f405599e) + gl5.a.g(4, 8, this.f405600f);
            sa0 sa0Var2 = this.f405601g;
            return sa0Var2 != null ? i17 + gl5.a.i(5, sa0Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405600f.clear();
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
        nd5 nd5Var = (nd5) objArr[1];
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
                nd5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            nd5Var.f405598d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            nd5Var.f405599e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                ii0 ii0Var = new ii0();
                if (bArr3 != null && bArr3.length > 0) {
                    ii0Var.parseFrom(bArr3);
                }
                nd5Var.f405600f.add(ii0Var);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            sa0 sa0Var3 = new sa0();
            if (bArr4 != null && bArr4.length > 0) {
                sa0Var3.parseFrom(bArr4);
            }
            nd5Var.f405601g = sa0Var3;
        }
        return 0;
    }
}
