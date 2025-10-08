package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class qi4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f408295d;

    /* renamed from: e */
    public String f408296e;

    /* renamed from: f */
    public String f408297f;

    /* renamed from: g */
    public int f408298g;

    /* renamed from: h */
    public int f408299h;

    /* renamed from: i */
    public String f408300i;

    /* renamed from: m */
    public String f408301m;

    /* renamed from: n */
    public z95 f408302n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qi4)) {
            return false;
        }
        qi4 qi4Var = (qi4) fVar;
        return oy0.f.a(this.f408295d, qi4Var.f408295d) && oy0.f.a(this.f408296e, qi4Var.f408296e) && oy0.f.a(this.f408297f, qi4Var.f408297f) && oy0.f.a(Integer.valueOf(this.f408298g), Integer.valueOf(qi4Var.f408298g)) && oy0.f.a(Integer.valueOf(this.f408299h), Integer.valueOf(qi4Var.f408299h)) && oy0.f.a(this.f408300i, qi4Var.f408300i) && oy0.f.a(this.f408301m, qi4Var.f408301m) && oy0.f.a(this.f408302n, qi4Var.f408302n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408295d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408296e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f408297f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f408298g);
            aVar.e(5, this.f408299h);
            String str4 = this.f408300i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f408301m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            z95 z95Var = this.f408302n;
            if (z95Var != null) {
                aVar.i(8, z95Var.computeSize());
                this.f408302n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f408295d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f408296e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f408297f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f408298g) + gl5.a.e(5, this.f408299h);
            String str9 = this.f408300i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f408301m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            z95 z95Var2 = this.f408302n;
            return z95Var2 != null ? iE + gl5.a.i(8, z95Var2.computeSize()) : iE;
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
        qi4 qi4Var = (qi4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qi4Var.f408295d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qi4Var.f408296e = aVar3.k(iIntValue);
                return 0;
            case 3:
                qi4Var.f408297f = aVar3.k(iIntValue);
                return 0;
            case 4:
                qi4Var.f408298g = aVar3.g(iIntValue);
                return 0;
            case 5:
                qi4Var.f408299h = aVar3.g(iIntValue);
                return 0;
            case 6:
                qi4Var.f408300i = aVar3.k(iIntValue);
                return 0;
            case 7:
                qi4Var.f408301m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    z95 z95Var3 = new z95();
                    if (bArr != null && bArr.length > 0) {
                        z95Var3.parseFrom(bArr);
                    }
                    qi4Var.f408302n = z95Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
