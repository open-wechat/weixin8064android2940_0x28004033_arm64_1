package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xn6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414500d;

    /* renamed from: e, reason: collision with root package name */
    public int f414501e;

    /* renamed from: f, reason: collision with root package name */
    public int f414502f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f414503g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xn6)) {
            return false;
        }
        xn6 xn6Var = (xn6) fVar;
        return oy0.f.a(Integer.valueOf(this.f414500d), Integer.valueOf(xn6Var.f414500d)) && oy0.f.a(Integer.valueOf(this.f414501e), Integer.valueOf(xn6Var.f414501e)) && oy0.f.a(Integer.valueOf(this.f414502f), Integer.valueOf(xn6Var.f414502f)) && oy0.f.a(this.f414503g, xn6Var.f414503g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414500d);
            aVar.e(2, this.f414501e);
            aVar.e(3, this.f414502f);
            nh5 nh5Var = this.f414503g;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f414503g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414500d) + 0 + gl5.a.e(2, this.f414501e) + gl5.a.e(3, this.f414502f);
            nh5 nh5Var2 = this.f414503g;
            return nh5Var2 != null ? iE + gl5.a.i(4, nh5Var2.computeSize()) : iE;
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
        xn6 xn6Var = (xn6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xn6Var.f414500d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xn6Var.f414501e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xn6Var.f414502f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            xn6Var.f414503g = nh5Var3;
        }
        return 0;
    }
}
