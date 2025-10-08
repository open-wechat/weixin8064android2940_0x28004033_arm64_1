package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class dk6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397407d;

    /* renamed from: e, reason: collision with root package name */
    public String f397408e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f397409f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public c1 f397410g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dk6)) {
            return false;
        }
        dk6 dk6Var = (dk6) fVar;
        return oy0.f.a(Integer.valueOf(this.f397407d), Integer.valueOf(dk6Var.f397407d)) && oy0.f.a(this.f397408e, dk6Var.f397408e) && oy0.f.a(this.f397409f, dk6Var.f397409f) && oy0.f.a(this.f397410g, dk6Var.f397410g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397407d);
            String str = this.f397408e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, this.f397409f);
            c1 c1Var = this.f397410g;
            if (c1Var != null) {
                aVar.i(4, c1Var.computeSize());
                this.f397410g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397407d) + 0;
            String str2 = this.f397408e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            int iG = iE + gl5.a.g(3, 8, this.f397409f);
            c1 c1Var2 = this.f397410g;
            return c1Var2 != null ? iG + gl5.a.i(4, c1Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f397409f.clear();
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
        dk6 dk6Var = (dk6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dk6Var.f397407d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dk6Var.f397408e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                b1 b1Var = new b1();
                if (bArr2 != null && bArr2.length > 0) {
                    b1Var.parseFrom(bArr2);
                }
                dk6Var.f397409f.add(b1Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            c1 c1Var3 = new c1();
            if (bArr3 != null && bArr3.length > 0) {
                c1Var3.parseFrom(bArr3);
            }
            dk6Var.f397410g = c1Var3;
        }
        return 0;
    }
}
