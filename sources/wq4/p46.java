package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class p46 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407071d;

    /* renamed from: e, reason: collision with root package name */
    public int f407072e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f407073f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f407074g;

    /* renamed from: h, reason: collision with root package name */
    public int f407075h;

    /* renamed from: i, reason: collision with root package name */
    public int f407076i;

    /* renamed from: m, reason: collision with root package name */
    public String f407077m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407078n;

    /* renamed from: o, reason: collision with root package name */
    public my4 f407079o;

    /* renamed from: p, reason: collision with root package name */
    public int f407080p;

    /* renamed from: q, reason: collision with root package name */
    public int f407081q;

    /* renamed from: r, reason: collision with root package name */
    public String f407082r;

    /* renamed from: s, reason: collision with root package name */
    public String f407083s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p46)) {
            return false;
        }
        p46 p46Var = (p46) fVar;
        return oy0.f.a(this.BaseRequest, p46Var.BaseRequest) && oy0.f.a(this.f407071d, p46Var.f407071d) && oy0.f.a(Integer.valueOf(this.f407072e), Integer.valueOf(p46Var.f407072e)) && oy0.f.a(this.f407073f, p46Var.f407073f) && oy0.f.a(this.f407074g, p46Var.f407074g) && oy0.f.a(Integer.valueOf(this.f407075h), Integer.valueOf(p46Var.f407075h)) && oy0.f.a(Integer.valueOf(this.f407076i), Integer.valueOf(p46Var.f407076i)) && oy0.f.a(this.f407077m, p46Var.f407077m) && oy0.f.a(this.f407078n, p46Var.f407078n) && oy0.f.a(this.f407079o, p46Var.f407079o) && oy0.f.a(Integer.valueOf(this.f407080p), Integer.valueOf(p46Var.f407080p)) && oy0.f.a(Integer.valueOf(this.f407081q), Integer.valueOf(p46Var.f407081q)) && oy0.f.a(this.f407082r, p46Var.f407082r) && oy0.f.a(this.f407083s, p46Var.f407083s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407073f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f407071d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f407072e);
            aVar.g(4, 8, linkedList);
            String str2 = this.f407074g;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f407075h);
            aVar.e(8, this.f407076i);
            String str3 = this.f407077m;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f407078n;
            if (gVar != null) {
                aVar.b(10, gVar);
            }
            my4 my4Var = this.f407079o;
            if (my4Var != null) {
                aVar.i(11, my4Var.computeSize());
                this.f407079o.writeFields(aVar);
            }
            aVar.e(12, this.f407080p);
            aVar.e(13, this.f407081q);
            String str4 = this.f407082r;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            String str5 = this.f407083s;
            if (str5 != null) {
                aVar.j(15, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str6 = this.f407071d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            int iE = i17 + gl5.a.e(3, this.f407072e) + gl5.a.g(4, 8, linkedList);
            String str7 = this.f407074g;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            int iE2 = iE + gl5.a.e(7, this.f407075h) + gl5.a.e(8, this.f407076i);
            String str8 = this.f407077m;
            if (str8 != null) {
                iE2 += gl5.a.j(9, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f407078n;
            if (gVar2 != null) {
                iE2 += gl5.a.b(10, gVar2);
            }
            my4 my4Var2 = this.f407079o;
            if (my4Var2 != null) {
                iE2 += gl5.a.i(11, my4Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(12, this.f407080p) + gl5.a.e(13, this.f407081q);
            String str9 = this.f407082r;
            if (str9 != null) {
                iE3 += gl5.a.j(14, str9);
            }
            String str10 = this.f407083s;
            return str10 != null ? iE3 + gl5.a.j(15, str10) : iE3;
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
        p46 p46Var = (p46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    p46Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                p46Var.f407071d = aVar3.k(iIntValue);
                return 0;
            case 3:
                p46Var.f407072e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    o46 o46Var = new o46();
                    if (bArr3 != null && bArr3.length > 0) {
                        o46Var.parseFrom(bArr3);
                    }
                    p46Var.f407073f.add(o46Var);
                }
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                p46Var.f407074g = aVar3.k(iIntValue);
                return 0;
            case 7:
                p46Var.f407075h = aVar3.g(iIntValue);
                return 0;
            case 8:
                p46Var.f407076i = aVar3.g(iIntValue);
                return 0;
            case 9:
                p46Var.f407077m = aVar3.k(iIntValue);
                return 0;
            case 10:
                p46Var.f407078n = aVar3.d(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    my4 my4Var3 = new my4();
                    if (bArr4 != null && bArr4.length > 0) {
                        my4Var3.parseFrom(bArr4);
                    }
                    p46Var.f407079o = my4Var3;
                }
                return 0;
            case 12:
                p46Var.f407080p = aVar3.g(iIntValue);
                return 0;
            case 13:
                p46Var.f407081q = aVar3.g(iIntValue);
                return 0;
            case 14:
                p46Var.f407082r = aVar3.k(iIntValue);
                return 0;
            case 15:
                p46Var.f407083s = aVar3.k(iIntValue);
                return 0;
        }
    }
}
