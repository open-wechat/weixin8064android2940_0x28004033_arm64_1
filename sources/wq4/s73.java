package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class s73 extends yf5 {

    /* renamed from: f, reason: collision with root package name */
    public String f409654f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f409655g;

    /* renamed from: h, reason: collision with root package name */
    public String f409656h;

    /* renamed from: i, reason: collision with root package name */
    public String f409657i;

    /* renamed from: m, reason: collision with root package name */
    public String f409658m;

    /* renamed from: n, reason: collision with root package name */
    public String f409659n;

    /* renamed from: o, reason: collision with root package name */
    public String f409660o;

    /* renamed from: p, reason: collision with root package name */
    public String f409661p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f409663r;

    /* renamed from: d, reason: collision with root package name */
    public int f409652d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f409653e = "ok";

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f409662q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s73)) {
            return false;
        }
        s73 s73Var = (s73) fVar;
        return oy0.f.a(this.BaseResponse, s73Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409652d), Integer.valueOf(s73Var.f409652d)) && oy0.f.a(this.f409653e, s73Var.f409653e) && oy0.f.a(this.f409654f, s73Var.f409654f) && oy0.f.a(Boolean.valueOf(this.f409655g), Boolean.valueOf(s73Var.f409655g)) && oy0.f.a(this.f409656h, s73Var.f409656h) && oy0.f.a(this.f409657i, s73Var.f409657i) && oy0.f.a(this.f409658m, s73Var.f409658m) && oy0.f.a(this.f409659n, s73Var.f409659n) && oy0.f.a(this.f409660o, s73Var.f409660o) && oy0.f.a(this.f409661p, s73Var.f409661p) && oy0.f.a(this.f409662q, s73Var.f409662q) && oy0.f.a(Boolean.valueOf(this.f409663r), Boolean.valueOf(s73Var.f409663r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409662q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f409652d);
            String str = this.f409653e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f409654f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(6, this.f409655g);
            String str3 = this.f409656h;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f409657i;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f409658m;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f409659n;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f409660o;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f409661p;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.g(13, 8, linkedList);
            aVar.a(14, this.f409663r);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f409652d);
            String str9 = this.f409653e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f409654f;
            if (str10 != null) {
                i17 += gl5.a.j(4, str10);
            }
            int iA = i17 + gl5.a.a(6, this.f409655g);
            String str11 = this.f409656h;
            if (str11 != null) {
                iA += gl5.a.j(7, str11);
            }
            String str12 = this.f409657i;
            if (str12 != null) {
                iA += gl5.a.j(8, str12);
            }
            String str13 = this.f409658m;
            if (str13 != null) {
                iA += gl5.a.j(9, str13);
            }
            String str14 = this.f409659n;
            if (str14 != null) {
                iA += gl5.a.j(10, str14);
            }
            String str15 = this.f409660o;
            if (str15 != null) {
                iA += gl5.a.j(11, str15);
            }
            String str16 = this.f409661p;
            if (str16 != null) {
                iA += gl5.a.j(12, str16);
            }
            return iA + gl5.a.g(13, 8, linkedList) + gl5.a.a(14, this.f409663r);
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
        s73 s73Var = (s73) objArr[1];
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
                    s73Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                s73Var.f409652d = aVar3.g(iIntValue);
                return 0;
            case 3:
                s73Var.f409653e = aVar3.k(iIntValue);
                return 0;
            case 4:
                s73Var.f409654f = aVar3.k(iIntValue);
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                s73Var.f409655g = aVar3.c(iIntValue);
                return 0;
            case 7:
                s73Var.f409656h = aVar3.k(iIntValue);
                return 0;
            case 8:
                s73Var.f409657i = aVar3.k(iIntValue);
                return 0;
            case 9:
                s73Var.f409658m = aVar3.k(iIntValue);
                return 0;
            case 10:
                s73Var.f409659n = aVar3.k(iIntValue);
                return 0;
            case 11:
                s73Var.f409660o = aVar3.k(iIntValue);
                return 0;
            case 12:
                s73Var.f409661p = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    hm3 hm3Var = new hm3();
                    if (bArr3 != null && bArr3.length > 0) {
                        hm3Var.parseFrom(bArr3);
                    }
                    s73Var.f409662q.add(hm3Var);
                }
                return 0;
            case 14:
                s73Var.f409663r = aVar3.c(iIntValue);
                return 0;
        }
    }
}
