package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ds3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public fr3 f397597d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397598e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f397599f;

    /* renamed from: g, reason: collision with root package name */
    public String f397600g;

    /* renamed from: h, reason: collision with root package name */
    public String f397601h;

    /* renamed from: i, reason: collision with root package name */
    public String f397602i;

    /* renamed from: m, reason: collision with root package name */
    public String f397603m;

    /* renamed from: n, reason: collision with root package name */
    public o6 f397604n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397605o;

    /* renamed from: p, reason: collision with root package name */
    public String f397606p;

    /* renamed from: q, reason: collision with root package name */
    public oj6 f397607q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ds3)) {
            return false;
        }
        ds3 ds3Var = (ds3) fVar;
        return oy0.f.a(this.BaseResponse, ds3Var.BaseResponse) && oy0.f.a(this.f397597d, ds3Var.f397597d) && oy0.f.a(this.f397598e, ds3Var.f397598e) && oy0.f.a(this.f397599f, ds3Var.f397599f) && oy0.f.a(this.f397600g, ds3Var.f397600g) && oy0.f.a(this.f397601h, ds3Var.f397601h) && oy0.f.a(this.f397602i, ds3Var.f397602i) && oy0.f.a(this.f397603m, ds3Var.f397603m) && oy0.f.a(this.f397604n, ds3Var.f397604n) && oy0.f.a(this.f397605o, ds3Var.f397605o) && oy0.f.a(this.f397606p, ds3Var.f397606p) && oy0.f.a(this.f397607q, ds3Var.f397607q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397598e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            fr3 fr3Var = this.f397597d;
            if (fr3Var != null) {
                aVar.i(2, fr3Var.computeSize());
                this.f397597d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            String str = this.f397599f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f397600g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f397601h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f397602i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f397603m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            o6 o6Var = this.f397604n;
            if (o6Var != null) {
                aVar.i(9, o6Var.computeSize());
                this.f397604n.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f397605o;
            if (gVar != null) {
                aVar.b(10, gVar);
            }
            String str6 = this.f397606p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            oj6 oj6Var = this.f397607q;
            if (oj6Var == null) {
                return 0;
            }
            aVar.i(12, oj6Var.computeSize());
            this.f397607q.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            fr3 fr3Var2 = this.f397597d;
            if (fr3Var2 != null) {
                i17 += gl5.a.i(2, fr3Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList);
            String str7 = this.f397599f;
            if (str7 != null) {
                iG += gl5.a.j(4, str7);
            }
            String str8 = this.f397600g;
            if (str8 != null) {
                iG += gl5.a.j(5, str8);
            }
            String str9 = this.f397601h;
            if (str9 != null) {
                iG += gl5.a.j(6, str9);
            }
            String str10 = this.f397602i;
            if (str10 != null) {
                iG += gl5.a.j(7, str10);
            }
            String str11 = this.f397603m;
            if (str11 != null) {
                iG += gl5.a.j(8, str11);
            }
            o6 o6Var2 = this.f397604n;
            if (o6Var2 != null) {
                iG += gl5.a.i(9, o6Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f397605o;
            if (gVar2 != null) {
                iG += gl5.a.b(10, gVar2);
            }
            String str12 = this.f397606p;
            if (str12 != null) {
                iG += gl5.a.j(11, str12);
            }
            oj6 oj6Var2 = this.f397607q;
            return oj6Var2 != null ? iG + gl5.a.i(12, oj6Var2.computeSize()) : iG;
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
        ds3 ds3Var = (ds3) objArr[1];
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
                    ds3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fr3 fr3Var3 = new fr3();
                    if (bArr3 != null && bArr3.length > 0) {
                        fr3Var3.parseFrom(bArr3);
                    }
                    ds3Var.f397597d = fr3Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    vi5 vi5Var = new vi5();
                    if (bArr4 != null && bArr4.length > 0) {
                        vi5Var.parseFrom(bArr4);
                    }
                    ds3Var.f397598e.add(vi5Var);
                }
                return 0;
            case 4:
                ds3Var.f397599f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ds3Var.f397600g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ds3Var.f397601h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ds3Var.f397602i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ds3Var.f397603m = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    o6 o6Var3 = new o6();
                    if (bArr5 != null && bArr5.length > 0) {
                        o6Var3.parseFrom(bArr5);
                    }
                    ds3Var.f397604n = o6Var3;
                }
                return 0;
            case 10:
                ds3Var.f397605o = aVar3.d(iIntValue);
                return 0;
            case 11:
                ds3Var.f397606p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    oj6 oj6Var3 = new oj6();
                    if (bArr6 != null && bArr6.length > 0) {
                        oj6Var3.parseFrom(bArr6);
                    }
                    ds3Var.f397607q = oj6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
