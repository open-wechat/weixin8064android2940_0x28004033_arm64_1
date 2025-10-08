package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class nt3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f405986d;

    /* renamed from: e */
    public boolean f405987e;

    /* renamed from: f */
    public String f405988f;

    /* renamed from: g */
    public String f405989g;

    /* renamed from: h */
    public String f405990h;

    /* renamed from: i */
    public bb5 f405991i;

    /* renamed from: m */
    public String f405992m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nt3)) {
            return false;
        }
        nt3 nt3Var = (nt3) fVar;
        return oy0.f.a(Integer.valueOf(this.f405986d), Integer.valueOf(nt3Var.f405986d)) && oy0.f.a(Boolean.valueOf(this.f405987e), Boolean.valueOf(nt3Var.f405987e)) && oy0.f.a(this.f405988f, nt3Var.f405988f) && oy0.f.a(this.f405989g, nt3Var.f405989g) && oy0.f.a(this.f405990h, nt3Var.f405990h) && oy0.f.a(this.f405991i, nt3Var.f405991i) && oy0.f.a(this.f405992m, nt3Var.f405992m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405986d);
            aVar.a(2, this.f405987e);
            String str = this.f405988f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f405989g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f405990h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            bb5 bb5Var = this.f405991i;
            if (bb5Var != null) {
                aVar.i(6, bb5Var.computeSize());
                this.f405991i.writeFields(aVar);
            }
            String str4 = this.f405992m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405986d) + 0 + gl5.a.a(2, this.f405987e);
            String str5 = this.f405988f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f405989g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f405990h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            bb5 bb5Var2 = this.f405991i;
            if (bb5Var2 != null) {
                iE += gl5.a.i(6, bb5Var2.computeSize());
            }
            String str8 = this.f405992m;
            return str8 != null ? iE + gl5.a.j(7, str8) : iE;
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
        nt3 nt3Var = (nt3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nt3Var.f405986d = aVar3.g(iIntValue);
                return 0;
            case 2:
                nt3Var.f405987e = aVar3.c(iIntValue);
                return 0;
            case 3:
                nt3Var.f405988f = aVar3.k(iIntValue);
                return 0;
            case 4:
                nt3Var.f405989g = aVar3.k(iIntValue);
                return 0;
            case 5:
                nt3Var.f405990h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    bb5 bb5Var3 = new bb5();
                    if (bArr != null && bArr.length > 0) {
                        bb5Var3.parseFrom(bArr);
                    }
                    nt3Var.f405991i = bb5Var3;
                }
                return 0;
            case 7:
                nt3Var.f405992m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
