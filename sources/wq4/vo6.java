package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vo6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f412699d;

    /* renamed from: e, reason: collision with root package name */
    public long f412700e;

    /* renamed from: g, reason: collision with root package name */
    public int f412702g;

    /* renamed from: h, reason: collision with root package name */
    public int f412703h;

    /* renamed from: i, reason: collision with root package name */
    public int f412704i;

    /* renamed from: m, reason: collision with root package name */
    public int f412705m;

    /* renamed from: n, reason: collision with root package name */
    public int f412706n;

    /* renamed from: o, reason: collision with root package name */
    public int f412707o;

    /* renamed from: p, reason: collision with root package name */
    public int f412708p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412709q;

    /* renamed from: r, reason: collision with root package name */
    public int f412710r;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f412701f = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f412711s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vo6)) {
            return false;
        }
        vo6 vo6Var = (vo6) fVar;
        return oy0.f.a(this.BaseResponse, vo6Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f412699d), Long.valueOf(vo6Var.f412699d)) && oy0.f.a(Long.valueOf(this.f412700e), Long.valueOf(vo6Var.f412700e)) && oy0.f.a(this.f412701f, vo6Var.f412701f) && oy0.f.a(Integer.valueOf(this.f412702g), Integer.valueOf(vo6Var.f412702g)) && oy0.f.a(Integer.valueOf(this.f412703h), Integer.valueOf(vo6Var.f412703h)) && oy0.f.a(Integer.valueOf(this.f412704i), Integer.valueOf(vo6Var.f412704i)) && oy0.f.a(Integer.valueOf(this.f412705m), Integer.valueOf(vo6Var.f412705m)) && oy0.f.a(Integer.valueOf(this.f412706n), Integer.valueOf(vo6Var.f412706n)) && oy0.f.a(Integer.valueOf(this.f412707o), Integer.valueOf(vo6Var.f412707o)) && oy0.f.a(Integer.valueOf(this.f412708p), Integer.valueOf(vo6Var.f412708p)) && oy0.f.a(this.f412709q, vo6Var.f412709q) && oy0.f.a(Integer.valueOf(this.f412710r), Integer.valueOf(vo6Var.f412710r)) && oy0.f.a(this.f412711s, vo6Var.f412711s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412711s;
        LinkedList linkedList2 = this.f412701f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.h(2, this.f412699d);
            aVar.h(3, this.f412700e);
            aVar.g(4, 8, linkedList2);
            aVar.e(5, this.f412702g);
            aVar.e(6, this.f412703h);
            aVar.e(7, this.f412704i);
            aVar.e(8, this.f412705m);
            aVar.e(9, this.f412706n);
            aVar.e(10, this.f412707o);
            aVar.e(11, this.f412708p);
            com.tencent.mm.protobuf.g gVar = this.f412709q;
            if (gVar != null) {
                aVar.b(12, gVar);
            }
            aVar.e(13, this.f412710r);
            aVar.g(14, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.h(2, this.f412699d) + gl5.a.h(3, this.f412700e) + gl5.a.g(4, 8, linkedList2) + gl5.a.e(5, this.f412702g) + gl5.a.e(6, this.f412703h) + gl5.a.e(7, this.f412704i) + gl5.a.e(8, this.f412705m) + gl5.a.e(9, this.f412706n) + gl5.a.e(10, this.f412707o) + gl5.a.e(11, this.f412708p);
            com.tencent.mm.protobuf.g gVar2 = this.f412709q;
            if (gVar2 != null) {
                i17 += gl5.a.b(12, gVar2);
            }
            return i17 + gl5.a.e(13, this.f412710r) + gl5.a.g(14, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        vo6 vo6Var = (vo6) objArr[1];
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
                    vo6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                vo6Var.f412699d = aVar3.i(iIntValue);
                return 0;
            case 3:
                vo6Var.f412700e = aVar3.i(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    po6 po6Var = new po6();
                    if (bArr3 != null && bArr3.length > 0) {
                        po6Var.parseFrom(bArr3);
                    }
                    vo6Var.f412701f.add(po6Var);
                }
                return 0;
            case 5:
                vo6Var.f412702g = aVar3.g(iIntValue);
                return 0;
            case 6:
                vo6Var.f412703h = aVar3.g(iIntValue);
                return 0;
            case 7:
                vo6Var.f412704i = aVar3.g(iIntValue);
                return 0;
            case 8:
                vo6Var.f412705m = aVar3.g(iIntValue);
                return 0;
            case 9:
                vo6Var.f412706n = aVar3.g(iIntValue);
                return 0;
            case 10:
                vo6Var.f412707o = aVar3.g(iIntValue);
                return 0;
            case 11:
                vo6Var.f412708p = aVar3.g(iIntValue);
                return 0;
            case 12:
                vo6Var.f412709q = aVar3.d(iIntValue);
                return 0;
            case 13:
                vo6Var.f412710r = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    po6 po6Var2 = new po6();
                    if (bArr4 != null && bArr4.length > 0) {
                        po6Var2.parseFrom(bArr4);
                    }
                    vo6Var.f412711s.add(po6Var2);
                }
                return 0;
            default:
                return -1;
        }
    }
}
