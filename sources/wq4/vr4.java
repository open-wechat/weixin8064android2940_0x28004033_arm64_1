package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f412768d;

    /* renamed from: e */
    public int f412769e;

    /* renamed from: f */
    public String f412770f;

    /* renamed from: g */
    public int f412771g;

    /* renamed from: h */
    public nh5 f412772h;

    /* renamed from: i */
    public String f412773i;

    /* renamed from: m */
    public nh5 f412774m;

    /* renamed from: n */
    public String f412775n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vr4)) {
            return false;
        }
        vr4 vr4Var = (vr4) fVar;
        return oy0.f.a(Integer.valueOf(this.f412768d), Integer.valueOf(vr4Var.f412768d)) && oy0.f.a(Integer.valueOf(this.f412769e), Integer.valueOf(vr4Var.f412769e)) && oy0.f.a(this.f412770f, vr4Var.f412770f) && oy0.f.a(Integer.valueOf(this.f412771g), Integer.valueOf(vr4Var.f412771g)) && oy0.f.a(this.f412772h, vr4Var.f412772h) && oy0.f.a(this.f412773i, vr4Var.f412773i) && oy0.f.a(this.f412774m, vr4Var.f412774m) && oy0.f.a(this.f412775n, vr4Var.f412775n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412768d);
            aVar.e(2, this.f412769e);
            String str = this.f412770f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f412771g);
            nh5 nh5Var = this.f412772h;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f412772h.writeFields(aVar);
            }
            String str2 = this.f412773i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            nh5 nh5Var2 = this.f412774m;
            if (nh5Var2 != null) {
                aVar.i(7, nh5Var2.computeSize());
                this.f412774m.writeFields(aVar);
            }
            String str3 = this.f412775n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412768d) + 0 + gl5.a.e(2, this.f412769e);
            String str4 = this.f412770f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            int iE2 = iE + gl5.a.e(4, this.f412771g);
            nh5 nh5Var3 = this.f412772h;
            if (nh5Var3 != null) {
                iE2 += gl5.a.i(5, nh5Var3.computeSize());
            }
            String str5 = this.f412773i;
            if (str5 != null) {
                iE2 += gl5.a.j(6, str5);
            }
            nh5 nh5Var4 = this.f412774m;
            if (nh5Var4 != null) {
                iE2 += gl5.a.i(7, nh5Var4.computeSize());
            }
            String str6 = this.f412775n;
            return str6 != null ? iE2 + gl5.a.j(8, str6) : iE2;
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
        vr4 vr4Var = (vr4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vr4Var.f412768d = aVar3.g(iIntValue);
                return 0;
            case 2:
                vr4Var.f412769e = aVar3.g(iIntValue);
                return 0;
            case 3:
                vr4Var.f412770f = aVar3.k(iIntValue);
                return 0;
            case 4:
                vr4Var.f412771g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var5 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var5.b(bArr);
                    }
                    vr4Var.f412772h = nh5Var5;
                }
                return 0;
            case 6:
                vr4Var.f412773i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var6 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var6.b(bArr2);
                    }
                    vr4Var.f412774m = nh5Var6;
                }
                return 0;
            case 8:
                vr4Var.f412775n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
