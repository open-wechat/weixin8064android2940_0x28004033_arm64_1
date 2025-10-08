package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class nr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405948d;

    /* renamed from: e, reason: collision with root package name */
    public String f405949e;

    /* renamed from: g, reason: collision with root package name */
    public int f405951g;

    /* renamed from: h, reason: collision with root package name */
    public String f405952h;

    /* renamed from: m, reason: collision with root package name */
    public int f405954m;

    /* renamed from: n, reason: collision with root package name */
    public int f405955n;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f405950f = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f405953i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nr4)) {
            return false;
        }
        nr4 nr4Var = (nr4) fVar;
        return oy0.f.a(this.f405948d, nr4Var.f405948d) && oy0.f.a(this.f405949e, nr4Var.f405949e) && oy0.f.a(this.f405950f, nr4Var.f405950f) && oy0.f.a(Integer.valueOf(this.f405951g), Integer.valueOf(nr4Var.f405951g)) && oy0.f.a(this.f405952h, nr4Var.f405952h) && oy0.f.a(this.f405953i, nr4Var.f405953i) && oy0.f.a(Integer.valueOf(this.f405954m), Integer.valueOf(nr4Var.f405954m)) && oy0.f.a(Integer.valueOf(this.f405955n), Integer.valueOf(nr4Var.f405955n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405948d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405949e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, this.f405950f);
            aVar.e(4, this.f405951g);
            String str3 = this.f405952h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.g(6, 8, this.f405953i);
            aVar.e(7, this.f405954m);
            aVar.e(8, this.f405955n);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f405948d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f405949e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iG = iJ + gl5.a.g(3, 8, this.f405950f) + gl5.a.e(4, this.f405951g);
            String str6 = this.f405952h;
            if (str6 != null) {
                iG += gl5.a.j(5, str6);
            }
            return iG + gl5.a.g(6, 8, this.f405953i) + gl5.a.e(7, this.f405954m) + gl5.a.e(8, this.f405955n);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405950f.clear();
            this.f405953i.clear();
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
        nr4 nr4Var = (nr4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nr4Var.f405948d = aVar3.k(iIntValue);
                return 0;
            case 2:
                nr4Var.f405949e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    mr4 mr4Var = new mr4();
                    if (bArr2 != null && bArr2.length > 0) {
                        mr4Var.parseFrom(bArr2);
                    }
                    nr4Var.f405950f.add(mr4Var);
                }
                return 0;
            case 4:
                nr4Var.f405951g = aVar3.g(iIntValue);
                return 0;
            case 5:
                nr4Var.f405952h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    nr4 nr4Var2 = new nr4();
                    if (bArr3 != null && bArr3.length > 0) {
                        nr4Var2.parseFrom(bArr3);
                    }
                    nr4Var.f405953i.add(nr4Var2);
                }
                return 0;
            case 7:
                nr4Var.f405954m = aVar3.g(iIntValue);
                return 0;
            case 8:
                nr4Var.f405955n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
