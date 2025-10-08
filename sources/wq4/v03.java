package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v03 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f412138d;

    /* renamed from: f, reason: collision with root package name */
    public int f412140f;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f412139e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f412141g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v03)) {
            return false;
        }
        v03 v03Var = (v03) fVar;
        return oy0.f.a(this.BaseRequest, v03Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f412138d), Integer.valueOf(v03Var.f412138d)) && oy0.f.a(this.f412139e, v03Var.f412139e) && oy0.f.a(Integer.valueOf(this.f412140f), Integer.valueOf(v03Var.f412140f)) && oy0.f.a(this.f412141g, v03Var.f412141g);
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
            aVar.e(2, this.f412138d);
            aVar.g(3, 8, this.f412139e);
            aVar.e(4, this.f412140f);
            aVar.g(5, 8, this.f412141g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f412138d) + gl5.a.g(3, 8, this.f412139e) + gl5.a.e(4, this.f412140f) + gl5.a.g(5, 8, this.f412141g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f412139e.clear();
            this.f412141g.clear();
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
        v03 v03Var = (v03) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                v03Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            v03Var.f412138d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                oh5 oh5Var = new oh5();
                if (bArr3 != null && bArr3.length > 0) {
                    oh5Var.b(bArr3);
                }
                v03Var.f412139e.add(oh5Var);
            }
            return 0;
        }
        if (iIntValue == 4) {
            v03Var.f412140f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            oh5 oh5Var2 = new oh5();
            if (bArr4 != null && bArr4.length > 0) {
                oh5Var2.b(bArr4);
            }
            v03Var.f412141g.add(oh5Var2);
        }
        return 0;
    }
}
