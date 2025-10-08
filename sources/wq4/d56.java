package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d56 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397138d;

    /* renamed from: e, reason: collision with root package name */
    public String f397139e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f397140f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d56)) {
            return false;
        }
        d56 d56Var = (d56) fVar;
        return oy0.f.a(Integer.valueOf(this.f397138d), Integer.valueOf(d56Var.f397138d)) && oy0.f.a(this.f397139e, d56Var.f397139e) && oy0.f.a(this.f397140f, d56Var.f397140f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397138d);
            String str = this.f397139e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, this.f397140f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397138d) + 0;
            String str2 = this.f397139e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.g(3, 8, this.f397140f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f397140f.clear();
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
        d56 d56Var = (d56) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d56Var.f397138d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            d56Var.f397139e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            i56 i56Var = new i56();
            if (bArr2 != null && bArr2.length > 0) {
                i56Var.parseFrom(bArr2);
            }
            d56Var.f397140f.add(i56Var);
        }
        return 0;
    }
}
