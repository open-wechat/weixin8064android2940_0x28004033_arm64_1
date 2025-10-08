package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class zr3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f416346d;

    /* renamed from: e */
    public String f416347e;

    /* renamed from: f */
    public String f416348f;

    /* renamed from: g */
    public final LinkedList f416349g = new LinkedList();

    /* renamed from: h */
    public int f416350h;

    /* renamed from: i */
    public int f416351i;

    /* renamed from: m */
    public String f416352m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zr3)) {
            return false;
        }
        zr3 zr3Var = (zr3) fVar;
        return oy0.f.a(this.f416346d, zr3Var.f416346d) && oy0.f.a(this.f416347e, zr3Var.f416347e) && oy0.f.a(this.f416348f, zr3Var.f416348f) && oy0.f.a(this.f416349g, zr3Var.f416349g) && oy0.f.a(Integer.valueOf(this.f416350h), Integer.valueOf(zr3Var.f416350h)) && oy0.f.a(Integer.valueOf(this.f416351i), Integer.valueOf(zr3Var.f416351i)) && oy0.f.a(this.f416352m, zr3Var.f416352m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416349g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416346d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f416347e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f416348f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.g(4, 1, linkedList);
            aVar.e(5, this.f416350h);
            aVar.e(6, this.f416351i);
            String str4 = this.f416352m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f416346d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f416347e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f416348f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iG = iJ + gl5.a.g(4, 1, linkedList) + gl5.a.e(5, this.f416350h) + gl5.a.e(6, this.f416351i);
            String str8 = this.f416352m;
            return str8 != null ? iG + gl5.a.j(7, str8) : iG;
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
        zr3 zr3Var = (zr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zr3Var.f416346d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zr3Var.f416347e = aVar3.k(iIntValue);
                return 0;
            case 3:
                zr3Var.f416348f = aVar3.k(iIntValue);
                return 0;
            case 4:
                zr3Var.f416349g.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                zr3Var.f416350h = aVar3.g(iIntValue);
                return 0;
            case 6:
                zr3Var.f416351i = aVar3.g(iIntValue);
                return 0;
            case 7:
                zr3Var.f416352m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
