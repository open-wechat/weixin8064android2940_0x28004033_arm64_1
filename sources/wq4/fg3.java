package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class fg3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399048d;

    /* renamed from: e, reason: collision with root package name */
    public String f399049e;

    /* renamed from: f, reason: collision with root package name */
    public int f399050f;

    /* renamed from: g, reason: collision with root package name */
    public String f399051g;

    /* renamed from: h, reason: collision with root package name */
    public int f399052h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f399053i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f399054m;

    /* renamed from: n, reason: collision with root package name */
    public int f399055n;

    /* renamed from: o, reason: collision with root package name */
    public String f399056o;

    /* renamed from: p, reason: collision with root package name */
    public int f399057p;

    /* renamed from: q, reason: collision with root package name */
    public nh5 f399058q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fg3)) {
            return false;
        }
        fg3 fg3Var = (fg3) fVar;
        return oy0.f.a(this.BaseResponse, fg3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399048d), Integer.valueOf(fg3Var.f399048d)) && oy0.f.a(this.f399049e, fg3Var.f399049e) && oy0.f.a(Integer.valueOf(this.f399050f), Integer.valueOf(fg3Var.f399050f)) && oy0.f.a(this.f399051g, fg3Var.f399051g) && oy0.f.a(Integer.valueOf(this.f399052h), Integer.valueOf(fg3Var.f399052h)) && oy0.f.a(this.f399053i, fg3Var.f399053i) && oy0.f.a(this.f399054m, fg3Var.f399054m) && oy0.f.a(Integer.valueOf(this.f399055n), Integer.valueOf(fg3Var.f399055n)) && oy0.f.a(this.f399056o, fg3Var.f399056o) && oy0.f.a(Integer.valueOf(this.f399057p), Integer.valueOf(fg3Var.f399057p)) && oy0.f.a(this.f399058q, fg3Var.f399058q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399053i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f399048d);
            String str = this.f399049e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f399050f);
            String str2 = this.f399051g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f399052h);
            aVar.g(7, 8, linkedList);
            String str3 = this.f399054m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f399055n);
            String str4 = this.f399056o;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            aVar.e(11, this.f399057p);
            nh5 nh5Var = this.f399058q;
            if (nh5Var == null) {
                return 0;
            }
            aVar.i(12, nh5Var.computeSize());
            this.f399058q.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399048d);
            String str5 = this.f399049e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f399050f);
            String str6 = this.f399051g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            int iE2 = iE + gl5.a.e(6, this.f399052h) + gl5.a.g(7, 8, linkedList);
            String str7 = this.f399054m;
            if (str7 != null) {
                iE2 += gl5.a.j(8, str7);
            }
            int iE3 = iE2 + gl5.a.e(9, this.f399055n);
            String str8 = this.f399056o;
            if (str8 != null) {
                iE3 += gl5.a.j(10, str8);
            }
            int iE4 = iE3 + gl5.a.e(11, this.f399057p);
            nh5 nh5Var2 = this.f399058q;
            return nh5Var2 != null ? iE4 + gl5.a.i(12, nh5Var2.computeSize()) : iE4;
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
        fg3 fg3Var = (fg3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    fg3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                fg3Var.f399048d = aVar3.g(iIntValue);
                return 0;
            case 3:
                fg3Var.f399049e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fg3Var.f399050f = aVar3.g(iIntValue);
                return 0;
            case 5:
                fg3Var.f399051g = aVar3.k(iIntValue);
                return 0;
            case 6:
                fg3Var.f399052h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var.b(bArr3);
                    }
                    fg3Var.f399053i.add(oh5Var);
                }
                return 0;
            case 8:
                fg3Var.f399054m = aVar3.k(iIntValue);
                return 0;
            case 9:
                fg3Var.f399055n = aVar3.g(iIntValue);
                return 0;
            case 10:
                fg3Var.f399056o = aVar3.k(iIntValue);
                return 0;
            case 11:
                fg3Var.f399057p = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var3 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var3.b(bArr4);
                    }
                    fg3Var.f399058q = nh5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
