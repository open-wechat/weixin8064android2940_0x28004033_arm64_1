package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ch3 extends yf5 {

    /* renamed from: g, reason: collision with root package name */
    public String f396399g;

    /* renamed from: h, reason: collision with root package name */
    public String f396400h;

    /* renamed from: i, reason: collision with root package name */
    public String f396401i;

    /* renamed from: m, reason: collision with root package name */
    public String f396402m;

    /* renamed from: n, reason: collision with root package name */
    public String f396403n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f396404o;

    /* renamed from: p, reason: collision with root package name */
    public String f396405p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f396407r;

    /* renamed from: s, reason: collision with root package name */
    public String f396408s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f396409t;

    /* renamed from: u, reason: collision with root package name */
    public int f396410u;

    /* renamed from: v, reason: collision with root package name */
    public String f396411v;

    /* renamed from: w, reason: collision with root package name */
    public o47 f396412w;

    /* renamed from: x, reason: collision with root package name */
    public q65 f396413x;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f396396d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f396397e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f396398f = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f396406q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ch3)) {
            return false;
        }
        ch3 ch3Var = (ch3) fVar;
        return oy0.f.a(this.BaseResponse, ch3Var.BaseResponse) && oy0.f.a(this.f396396d, ch3Var.f396396d) && oy0.f.a(this.f396397e, ch3Var.f396397e) && oy0.f.a(this.f396398f, ch3Var.f396398f) && oy0.f.a(this.f396399g, ch3Var.f396399g) && oy0.f.a(this.f396400h, ch3Var.f396400h) && oy0.f.a(this.f396401i, ch3Var.f396401i) && oy0.f.a(this.f396402m, ch3Var.f396402m) && oy0.f.a(this.f396403n, ch3Var.f396403n) && oy0.f.a(Boolean.valueOf(this.f396404o), Boolean.valueOf(ch3Var.f396404o)) && oy0.f.a(this.f396405p, ch3Var.f396405p) && oy0.f.a(this.f396406q, ch3Var.f396406q) && oy0.f.a(Boolean.valueOf(this.f396407r), Boolean.valueOf(ch3Var.f396407r)) && oy0.f.a(this.f396408s, ch3Var.f396408s) && oy0.f.a(Boolean.valueOf(this.f396409t), Boolean.valueOf(ch3Var.f396409t)) && oy0.f.a(Integer.valueOf(this.f396410u), Integer.valueOf(ch3Var.f396410u)) && oy0.f.a(this.f396411v, ch3Var.f396411v) && oy0.f.a(this.f396412w, ch3Var.f396412w) && oy0.f.a(this.f396413x, ch3Var.f396413x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396406q;
        LinkedList linkedList2 = this.f396398f;
        LinkedList linkedList3 = this.f396397e;
        LinkedList linkedList4 = this.f396396d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList4);
            aVar.g(3, 8, linkedList3);
            aVar.g(4, 1, linkedList2);
            String str = this.f396399g;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f396400h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f396401i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f396402m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f396403n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.a(10, this.f396404o);
            String str6 = this.f396405p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.g(12, 8, linkedList);
            aVar.a(13, this.f396407r);
            String str7 = this.f396408s;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            aVar.a(15, this.f396409t);
            aVar.e(16, this.f396410u);
            String str8 = this.f396411v;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            o47 o47Var = this.f396412w;
            if (o47Var != null) {
                aVar.i(18, o47Var.computeSize());
                this.f396412w.writeFields(aVar);
            }
            q65 q65Var = this.f396413x;
            if (q65Var != null) {
                aVar.i(19, q65Var.computeSize());
                this.f396413x.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.g(2, 8, linkedList4) + gl5.a.g(3, 8, linkedList3) + gl5.a.g(4, 1, linkedList2);
            String str9 = this.f396399g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f396400h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            String str11 = this.f396401i;
            if (str11 != null) {
                i17 += gl5.a.j(7, str11);
            }
            String str12 = this.f396402m;
            if (str12 != null) {
                i17 += gl5.a.j(8, str12);
            }
            String str13 = this.f396403n;
            if (str13 != null) {
                i17 += gl5.a.j(9, str13);
            }
            int iA = i17 + gl5.a.a(10, this.f396404o);
            String str14 = this.f396405p;
            if (str14 != null) {
                iA += gl5.a.j(11, str14);
            }
            int iG = iA + gl5.a.g(12, 8, linkedList) + gl5.a.a(13, this.f396407r);
            String str15 = this.f396408s;
            if (str15 != null) {
                iG += gl5.a.j(14, str15);
            }
            int iA2 = iG + gl5.a.a(15, this.f396409t) + gl5.a.e(16, this.f396410u);
            String str16 = this.f396411v;
            if (str16 != null) {
                iA2 += gl5.a.j(17, str16);
            }
            o47 o47Var2 = this.f396412w;
            if (o47Var2 != null) {
                iA2 += gl5.a.i(18, o47Var2.computeSize());
            }
            q65 q65Var2 = this.f396413x;
            return q65Var2 != null ? iA2 + gl5.a.i(19, q65Var2.computeSize()) : iA2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
            linkedList3.clear();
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
        ch3 ch3Var = (ch3) objArr[1];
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
                    ch3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    o47 o47Var3 = new o47();
                    if (bArr3 != null && bArr3.length > 0) {
                        o47Var3.parseFrom(bArr3);
                    }
                    ch3Var.f396396d.add(o47Var3);
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    p47 p47Var = new p47();
                    if (bArr4 != null && bArr4.length > 0) {
                        p47Var.parseFrom(bArr4);
                    }
                    ch3Var.f396397e.add(p47Var);
                }
                return 0;
            case 4:
                ch3Var.f396398f.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                ch3Var.f396399g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ch3Var.f396400h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ch3Var.f396401i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ch3Var.f396402m = aVar3.k(iIntValue);
                return 0;
            case 9:
                ch3Var.f396403n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ch3Var.f396404o = aVar3.c(iIntValue);
                return 0;
            case 11:
                ch3Var.f396405p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    dv2 dv2Var = new dv2();
                    if (bArr5 != null && bArr5.length > 0) {
                        dv2Var.parseFrom(bArr5);
                    }
                    ch3Var.f396406q.add(dv2Var);
                }
                return 0;
            case 13:
                ch3Var.f396407r = aVar3.c(iIntValue);
                return 0;
            case 14:
                ch3Var.f396408s = aVar3.k(iIntValue);
                return 0;
            case 15:
                ch3Var.f396409t = aVar3.c(iIntValue);
                return 0;
            case 16:
                ch3Var.f396410u = aVar3.g(iIntValue);
                return 0;
            case 17:
                ch3Var.f396411v = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    o47 o47Var4 = new o47();
                    if (bArr6 != null && bArr6.length > 0) {
                        o47Var4.parseFrom(bArr6);
                    }
                    ch3Var.f396412w = o47Var4;
                }
                return 0;
            case 19:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    q65 q65Var3 = new q65();
                    if (bArr7 != null && bArr7.length > 0) {
                        q65Var3.parseFrom(bArr7);
                    }
                    ch3Var.f396413x = q65Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
