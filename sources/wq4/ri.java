package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ri extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409062d;

    /* renamed from: e, reason: collision with root package name */
    public String f409063e;

    /* renamed from: f, reason: collision with root package name */
    public int f409064f;

    /* renamed from: g, reason: collision with root package name */
    public String f409065g;

    /* renamed from: h, reason: collision with root package name */
    public String f409066h;

    /* renamed from: i, reason: collision with root package name */
    public int f409067i;

    /* renamed from: m, reason: collision with root package name */
    public String f409068m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f409069n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public int f409070o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ri)) {
            return false;
        }
        ri riVar = (ri) fVar;
        return oy0.f.a(this.f409062d, riVar.f409062d) && oy0.f.a(this.f409063e, riVar.f409063e) && oy0.f.a(Integer.valueOf(this.f409064f), Integer.valueOf(riVar.f409064f)) && oy0.f.a(this.f409065g, riVar.f409065g) && oy0.f.a(this.f409066h, riVar.f409066h) && oy0.f.a(Integer.valueOf(this.f409067i), Integer.valueOf(riVar.f409067i)) && oy0.f.a(this.f409068m, riVar.f409068m) && oy0.f.a(this.f409069n, riVar.f409069n) && oy0.f.a(Integer.valueOf(this.f409070o), Integer.valueOf(riVar.f409070o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409069n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409062d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409063e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f409064f);
            String str3 = this.f409065g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f409066h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f409067i);
            String str5 = this.f409068m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.g(8, 8, linkedList);
            aVar.e(9, this.f409070o);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f409062d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f409063e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iE = iJ + gl5.a.e(3, this.f409064f);
            String str8 = this.f409065g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f409066h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            int iE2 = iE + gl5.a.e(6, this.f409067i);
            String str10 = this.f409068m;
            if (str10 != null) {
                iE2 += gl5.a.j(7, str10);
            }
            return iE2 + gl5.a.g(8, 8, linkedList) + gl5.a.e(9, this.f409070o);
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
        ri riVar = (ri) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                riVar.f409062d = aVar3.k(iIntValue);
                return 0;
            case 2:
                riVar.f409063e = aVar3.k(iIntValue);
                return 0;
            case 3:
                riVar.f409064f = aVar3.g(iIntValue);
                return 0;
            case 4:
                riVar.f409065g = aVar3.k(iIntValue);
                return 0;
            case 5:
                riVar.f409066h = aVar3.k(iIntValue);
                return 0;
            case 6:
                riVar.f409067i = aVar3.g(iIntValue);
                return 0;
            case 7:
                riVar.f409068m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    si siVar = new si();
                    if (bArr2 != null && bArr2.length > 0) {
                        siVar.parseFrom(bArr2);
                    }
                    riVar.f409069n.add(siVar);
                }
                return 0;
            case 9:
                riVar.f409070o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
