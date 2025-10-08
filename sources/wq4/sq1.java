package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class sq1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f410092d;

    /* renamed from: e */
    public String f410093e;

    /* renamed from: f */
    public int f410094f;

    /* renamed from: g */
    public int f410095g;

    /* renamed from: h */
    public int f410096h;

    /* renamed from: i */
    public th1 f410097i;

    /* renamed from: m */
    public int f410098m;

    /* renamed from: n */
    public boolean f410099n;

    /* renamed from: o */
    public vq1 f410100o;

    /* renamed from: p */
    public String f410101p;

    /* renamed from: q */
    public int f410102q;

    /* renamed from: r */
    public String f410103r;

    /* renamed from: s */
    public int f410104s;

    /* renamed from: t */
    public int f410105t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sq1)) {
            return false;
        }
        sq1 sq1Var = (sq1) fVar;
        return oy0.f.a(this.f410092d, sq1Var.f410092d) && oy0.f.a(this.f410093e, sq1Var.f410093e) && oy0.f.a(Integer.valueOf(this.f410094f), Integer.valueOf(sq1Var.f410094f)) && oy0.f.a(Integer.valueOf(this.f410095g), Integer.valueOf(sq1Var.f410095g)) && oy0.f.a(Integer.valueOf(this.f410096h), Integer.valueOf(sq1Var.f410096h)) && oy0.f.a(this.f410097i, sq1Var.f410097i) && oy0.f.a(Integer.valueOf(this.f410098m), Integer.valueOf(sq1Var.f410098m)) && oy0.f.a(Boolean.valueOf(this.f410099n), Boolean.valueOf(sq1Var.f410099n)) && oy0.f.a(this.f410100o, sq1Var.f410100o) && oy0.f.a(this.f410101p, sq1Var.f410101p) && oy0.f.a(Integer.valueOf(this.f410102q), Integer.valueOf(sq1Var.f410102q)) && oy0.f.a(this.f410103r, sq1Var.f410103r) && oy0.f.a(Integer.valueOf(this.f410104s), Integer.valueOf(sq1Var.f410104s)) && oy0.f.a(Integer.valueOf(this.f410105t), Integer.valueOf(sq1Var.f410105t));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410092d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410093e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f410094f);
            aVar.e(4, this.f410095g);
            aVar.e(5, this.f410096h);
            th1 th1Var = this.f410097i;
            if (th1Var != null) {
                aVar.i(6, th1Var.computeSize());
                this.f410097i.writeFields(aVar);
            }
            aVar.e(7, this.f410098m);
            aVar.a(8, this.f410099n);
            vq1 vq1Var = this.f410100o;
            if (vq1Var != null) {
                aVar.i(9, vq1Var.computeSize());
                this.f410100o.writeFields(aVar);
            }
            String str3 = this.f410101p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            aVar.e(11, this.f410102q);
            String str4 = this.f410103r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.e(13, this.f410104s);
            aVar.e(14, this.f410105t);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f410092d;
            int iJ = str5 != null ? gl5.a.j(1, str5) + 0 : 0;
            String str6 = this.f410093e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f410094f) + gl5.a.e(4, this.f410095g) + gl5.a.e(5, this.f410096h);
            th1 th1Var2 = this.f410097i;
            if (th1Var2 != null) {
                iE += gl5.a.i(6, th1Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(7, this.f410098m) + gl5.a.a(8, this.f410099n);
            vq1 vq1Var2 = this.f410100o;
            if (vq1Var2 != null) {
                iE2 += gl5.a.i(9, vq1Var2.computeSize());
            }
            String str7 = this.f410101p;
            if (str7 != null) {
                iE2 += gl5.a.j(10, str7);
            }
            int iE3 = iE2 + gl5.a.e(11, this.f410102q);
            String str8 = this.f410103r;
            if (str8 != null) {
                iE3 += gl5.a.j(12, str8);
            }
            return iE3 + gl5.a.e(13, this.f410104s) + gl5.a.e(14, this.f410105t);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        sq1 sq1Var = (sq1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sq1Var.f410092d = aVar3.k(iIntValue);
                return 0;
            case 2:
                sq1Var.f410093e = aVar3.k(iIntValue);
                return 0;
            case 3:
                sq1Var.f410094f = aVar3.g(iIntValue);
                return 0;
            case 4:
                sq1Var.f410095g = aVar3.g(iIntValue);
                return 0;
            case 5:
                sq1Var.f410096h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    th1 th1Var3 = new th1();
                    if (bArr != null && bArr.length > 0) {
                        th1Var3.parseFrom(bArr);
                    }
                    sq1Var.f410097i = th1Var3;
                }
                return 0;
            case 7:
                sq1Var.f410098m = aVar3.g(iIntValue);
                return 0;
            case 8:
                sq1Var.f410099n = aVar3.c(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    vq1 vq1Var3 = new vq1();
                    if (bArr2 != null && bArr2.length > 0) {
                        vq1Var3.parseFrom(bArr2);
                    }
                    sq1Var.f410100o = vq1Var3;
                }
                return 0;
            case 10:
                sq1Var.f410101p = aVar3.k(iIntValue);
                return 0;
            case 11:
                sq1Var.f410102q = aVar3.g(iIntValue);
                return 0;
            case 12:
                sq1Var.f410103r = aVar3.k(iIntValue);
                return 0;
            case 13:
                sq1Var.f410104s = aVar3.g(iIntValue);
                return 0;
            case 14:
                sq1Var.f410105t = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
