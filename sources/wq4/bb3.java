package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class bb3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395425d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f395426e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f395427f;

    /* renamed from: g, reason: collision with root package name */
    public int f395428g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f395429h;

    /* renamed from: i, reason: collision with root package name */
    public String f395430i;

    /* renamed from: m, reason: collision with root package name */
    public String f395431m;

    /* renamed from: n, reason: collision with root package name */
    public String f395432n;

    /* renamed from: o, reason: collision with root package name */
    public String f395433o;

    /* renamed from: p, reason: collision with root package name */
    public int f395434p;

    /* renamed from: q, reason: collision with root package name */
    public String f395435q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bb3)) {
            return false;
        }
        bb3 bb3Var = (bb3) fVar;
        return oy0.f.a(this.BaseResponse, bb3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395425d), Integer.valueOf(bb3Var.f395425d)) && oy0.f.a(this.f395426e, bb3Var.f395426e) && oy0.f.a(Integer.valueOf(this.f395427f), Integer.valueOf(bb3Var.f395427f)) && oy0.f.a(Integer.valueOf(this.f395428g), Integer.valueOf(bb3Var.f395428g)) && oy0.f.a(this.f395429h, bb3Var.f395429h) && oy0.f.a(this.f395430i, bb3Var.f395430i) && oy0.f.a(this.f395431m, bb3Var.f395431m) && oy0.f.a(this.f395432n, bb3Var.f395432n) && oy0.f.a(this.f395433o, bb3Var.f395433o) && oy0.f.a(Integer.valueOf(this.f395434p), Integer.valueOf(bb3Var.f395434p)) && oy0.f.a(this.f395435q, bb3Var.f395435q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395426e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f395425d);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f395427f);
            aVar.e(5, this.f395428g);
            nh5 nh5Var = this.f395429h;
            if (nh5Var != null) {
                aVar.i(6, nh5Var.computeSize());
                this.f395429h.writeFields(aVar);
            }
            String str = this.f395430i;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f395431m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            String str3 = this.f395432n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f395433o;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            aVar.e(11, this.f395434p);
            String str5 = this.f395435q;
            if (str5 == null) {
                return 0;
            }
            aVar.j(12, str5);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395425d) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f395427f) + gl5.a.e(5, this.f395428g);
            nh5 nh5Var2 = this.f395429h;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(6, nh5Var2.computeSize());
            }
            String str6 = this.f395430i;
            if (str6 != null) {
                i17 += gl5.a.j(7, str6);
            }
            String str7 = this.f395431m;
            if (str7 != null) {
                i17 += gl5.a.j(8, str7);
            }
            String str8 = this.f395432n;
            if (str8 != null) {
                i17 += gl5.a.j(9, str8);
            }
            String str9 = this.f395433o;
            if (str9 != null) {
                i17 += gl5.a.j(10, str9);
            }
            int iE = i17 + gl5.a.e(11, this.f395434p);
            String str10 = this.f395435q;
            return str10 != null ? iE + gl5.a.j(12, str10) : iE;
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
        bb3 bb3Var = (bb3) objArr[1];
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
                    bb3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                bb3Var.f395425d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    lr4 lr4Var = new lr4();
                    if (bArr3 != null && bArr3.length > 0) {
                        lr4Var.parseFrom(bArr3);
                    }
                    bb3Var.f395426e.add(lr4Var);
                }
                return 0;
            case 4:
                bb3Var.f395427f = aVar3.g(iIntValue);
                return 0;
            case 5:
                bb3Var.f395428g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var3 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var3.b(bArr4);
                    }
                    bb3Var.f395429h = nh5Var3;
                }
                return 0;
            case 7:
                bb3Var.f395430i = aVar3.k(iIntValue);
                return 0;
            case 8:
                bb3Var.f395431m = aVar3.k(iIntValue);
                return 0;
            case 9:
                bb3Var.f395432n = aVar3.k(iIntValue);
                return 0;
            case 10:
                bb3Var.f395433o = aVar3.k(iIntValue);
                return 0;
            case 11:
                bb3Var.f395434p = aVar3.g(iIntValue);
                return 0;
            case 12:
                bb3Var.f395435q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
