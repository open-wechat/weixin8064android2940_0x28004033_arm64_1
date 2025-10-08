package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j84 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402165d;

    /* renamed from: e, reason: collision with root package name */
    public int f402166e;

    /* renamed from: f, reason: collision with root package name */
    public String f402167f;

    /* renamed from: g, reason: collision with root package name */
    public s84 f402168g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j84)) {
            return false;
        }
        j84 j84Var = (j84) fVar;
        return oy0.f.a(this.f402165d, j84Var.f402165d) && oy0.f.a(Integer.valueOf(this.f402166e), Integer.valueOf(j84Var.f402166e)) && oy0.f.a(this.f402167f, j84Var.f402167f) && oy0.f.a(this.f402168g, j84Var.f402168g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402165d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f402166e);
            String str2 = this.f402167f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            s84 s84Var = this.f402168g;
            if (s84Var != null) {
                aVar.i(4, s84Var.computeSize());
                this.f402168g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f402165d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f402166e);
            String str4 = this.f402167f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            s84 s84Var2 = this.f402168g;
            return s84Var2 != null ? iJ + gl5.a.i(4, s84Var2.computeSize()) : iJ;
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
        j84 j84Var = (j84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            j84Var.f402165d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            j84Var.f402166e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            j84Var.f402167f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            s84 s84Var3 = new s84();
            if (bArr != null && bArr.length > 0) {
                s84Var3.parseFrom(bArr);
            }
            j84Var.f402168g = s84Var3;
        }
        return 0;
    }
}
