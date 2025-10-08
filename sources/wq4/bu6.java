package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bu6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f395923d;

    /* renamed from: e */
    public cu6 f395924e;

    /* renamed from: f */
    public String f395925f;

    /* renamed from: g */
    public String f395926g;

    /* renamed from: h */
    public String f395927h;

    /* renamed from: i */
    public String f395928i;

    /* renamed from: m */
    public String f395929m;

    /* renamed from: n */
    public String f395930n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bu6)) {
            return false;
        }
        bu6 bu6Var = (bu6) fVar;
        return oy0.f.a(Integer.valueOf(this.f395923d), Integer.valueOf(bu6Var.f395923d)) && oy0.f.a(this.f395924e, bu6Var.f395924e) && oy0.f.a(this.f395925f, bu6Var.f395925f) && oy0.f.a(this.f395926g, bu6Var.f395926g) && oy0.f.a(this.f395927h, bu6Var.f395927h) && oy0.f.a(this.f395928i, bu6Var.f395928i) && oy0.f.a(this.f395929m, bu6Var.f395929m) && oy0.f.a(this.f395930n, bu6Var.f395930n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395923d);
            cu6 cu6Var = this.f395924e;
            if (cu6Var != null) {
                aVar.i(2, cu6Var.computeSize());
                this.f395924e.writeFields(aVar);
            }
            String str = this.f395925f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f395926g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f395927h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f395928i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f395929m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f395930n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395923d) + 0;
            cu6 cu6Var2 = this.f395924e;
            if (cu6Var2 != null) {
                iE += gl5.a.i(2, cu6Var2.computeSize());
            }
            String str7 = this.f395925f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f395926g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f395927h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f395928i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f395929m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f395930n;
            return str12 != null ? iE + gl5.a.j(8, str12) : iE;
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
        bu6 bu6Var = (bu6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bu6Var.f395923d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    cu6 cu6Var3 = new cu6();
                    if (bArr != null && bArr.length > 0) {
                        cu6Var3.parseFrom(bArr);
                    }
                    bu6Var.f395924e = cu6Var3;
                }
                return 0;
            case 3:
                bu6Var.f395925f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bu6Var.f395926g = aVar3.k(iIntValue);
                return 0;
            case 5:
                bu6Var.f395927h = aVar3.k(iIntValue);
                return 0;
            case 6:
                bu6Var.f395928i = aVar3.k(iIntValue);
                return 0;
            case 7:
                bu6Var.f395929m = aVar3.k(iIntValue);
                return 0;
            case 8:
                bu6Var.f395930n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
