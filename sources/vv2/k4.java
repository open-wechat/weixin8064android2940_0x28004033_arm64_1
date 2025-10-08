package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386555d;

    /* renamed from: e */
    public String f386556e;

    /* renamed from: f */
    public String f386557f;

    /* renamed from: g */
    public String f386558g;

    /* renamed from: h */
    public String f386559h;

    /* renamed from: i */
    public h f386560i;

    /* renamed from: m */
    public final LinkedList f386561m = new LinkedList();

    /* renamed from: n */
    public String f386562n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) fVar;
        return oy0.f.a(this.f386555d, k4Var.f386555d) && oy0.f.a(this.f386556e, k4Var.f386556e) && oy0.f.a(this.f386557f, k4Var.f386557f) && oy0.f.a(this.f386558g, k4Var.f386558g) && oy0.f.a(this.f386559h, k4Var.f386559h) && oy0.f.a(this.f386560i, k4Var.f386560i) && oy0.f.a(this.f386561m, k4Var.f386561m) && oy0.f.a(this.f386562n, k4Var.f386562n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386561m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386555d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386556e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386557f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386558g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f386559h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            h hVar = this.f386560i;
            if (hVar != null) {
                aVar.i(6, hVar.computeSize());
                this.f386560i.writeFields(aVar);
            }
            aVar.g(7, 8, linkedList);
            String str6 = this.f386562n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f386555d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f386556e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f386557f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f386558g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f386559h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            h hVar2 = this.f386560i;
            if (hVar2 != null) {
                iJ += gl5.a.i(6, hVar2.computeSize());
            }
            int iG = iJ + gl5.a.g(7, 8, linkedList);
            String str12 = this.f386562n;
            return str12 != null ? iG + gl5.a.j(8, str12) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        k4 k4Var = (k4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                k4Var.f386555d = aVar3.k(iIntValue);
                return 0;
            case 2:
                k4Var.f386556e = aVar3.k(iIntValue);
                return 0;
            case 3:
                k4Var.f386557f = aVar3.k(iIntValue);
                return 0;
            case 4:
                k4Var.f386558g = aVar3.k(iIntValue);
                return 0;
            case 5:
                k4Var.f386559h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    h hVar3 = new h();
                    if (bArr2 != null && bArr2.length > 0) {
                        hVar3.parseFrom(bArr2);
                    }
                    k4Var.f386560i = hVar3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    m0 m0Var = new m0();
                    if (bArr3 != null && bArr3.length > 0) {
                        m0Var.parseFrom(bArr3);
                    }
                    k4Var.f386561m.add(m0Var);
                }
                return 0;
            case 8:
                k4Var.f386562n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
