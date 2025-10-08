package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class nk5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f405721d;

    /* renamed from: e */
    public int f405722e;

    /* renamed from: f */
    public String f405723f;

    /* renamed from: g */
    public yb4 f405724g;

    /* renamed from: h */
    public s2 f405725h;

    /* renamed from: i */
    public tk3 f405726i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nk5)) {
            return false;
        }
        nk5 nk5Var = (nk5) fVar;
        return oy0.f.a(Integer.valueOf(this.f405721d), Integer.valueOf(nk5Var.f405721d)) && oy0.f.a(Integer.valueOf(this.f405722e), Integer.valueOf(nk5Var.f405722e)) && oy0.f.a(this.f405723f, nk5Var.f405723f) && oy0.f.a(this.f405724g, nk5Var.f405724g) && oy0.f.a(this.f405725h, nk5Var.f405725h) && oy0.f.a(this.f405726i, nk5Var.f405726i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405721d);
            aVar.e(2, this.f405722e);
            String str = this.f405723f;
            if (str != null) {
                aVar.j(3, str);
            }
            yb4 yb4Var = this.f405724g;
            if (yb4Var != null) {
                aVar.i(4, yb4Var.computeSize());
                this.f405724g.writeFields(aVar);
            }
            s2 s2Var = this.f405725h;
            if (s2Var != null) {
                aVar.i(5, s2Var.computeSize());
                this.f405725h.writeFields(aVar);
            }
            tk3 tk3Var = this.f405726i;
            if (tk3Var != null) {
                aVar.i(6, tk3Var.computeSize());
                this.f405726i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405721d) + 0 + gl5.a.e(2, this.f405722e);
            String str2 = this.f405723f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            yb4 yb4Var2 = this.f405724g;
            if (yb4Var2 != null) {
                iE += gl5.a.i(4, yb4Var2.computeSize());
            }
            s2 s2Var2 = this.f405725h;
            if (s2Var2 != null) {
                iE += gl5.a.i(5, s2Var2.computeSize());
            }
            tk3 tk3Var2 = this.f405726i;
            return tk3Var2 != null ? iE + gl5.a.i(6, tk3Var2.computeSize()) : iE;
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
        nk5 nk5Var = (nk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nk5Var.f405721d = aVar3.g(iIntValue);
                return 0;
            case 2:
                nk5Var.f405722e = aVar3.g(iIntValue);
                return 0;
            case 3:
                nk5Var.f405723f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    yb4 yb4Var3 = new yb4();
                    if (bArr != null && bArr.length > 0) {
                        yb4Var3.parseFrom(bArr);
                    }
                    nk5Var.f405724g = yb4Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    s2 s2Var3 = new s2();
                    if (bArr2 != null && bArr2.length > 0) {
                        s2Var3.parseFrom(bArr2);
                    }
                    nk5Var.f405725h = s2Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    tk3 tk3Var3 = new tk3();
                    if (bArr3 != null && bArr3.length > 0) {
                        tk3Var3.parseFrom(bArr3);
                    }
                    nk5Var.f405726i = tk3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
