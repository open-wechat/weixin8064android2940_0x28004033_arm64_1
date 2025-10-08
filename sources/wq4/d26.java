package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d26 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f396987d;

    /* renamed from: e */
    public String f396988e;

    /* renamed from: f */
    public String f396989f;

    /* renamed from: g */
    public int f396990g;

    /* renamed from: h */
    public int f396991h;

    /* renamed from: i */
    public nh5 f396992i;

    /* renamed from: m */
    public int f396993m;

    /* renamed from: o */
    public int f396995o;

    /* renamed from: q */
    public int f396997q;

    /* renamed from: r */
    public int f396998r;

    /* renamed from: s */
    public int f396999s;

    /* renamed from: t */
    public int f397000t;

    /* renamed from: u */
    public int f397001u;

    /* renamed from: w */
    public int f397003w;

    /* renamed from: y */
    public int f397005y;

    /* renamed from: n */
    public final LinkedList f396994n = new LinkedList();

    /* renamed from: p */
    public final LinkedList f396996p = new LinkedList();

    /* renamed from: v */
    public final LinkedList f397002v = new LinkedList();

    /* renamed from: x */
    public final LinkedList f397004x = new LinkedList();

    /* renamed from: z */
    public final LinkedList f397006z = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d26)) {
            return false;
        }
        d26 d26Var = (d26) fVar;
        return oy0.f.a(Long.valueOf(this.f396987d), Long.valueOf(d26Var.f396987d)) && oy0.f.a(this.f396988e, d26Var.f396988e) && oy0.f.a(this.f396989f, d26Var.f396989f) && oy0.f.a(Integer.valueOf(this.f396990g), Integer.valueOf(d26Var.f396990g)) && oy0.f.a(Integer.valueOf(this.f396991h), Integer.valueOf(d26Var.f396991h)) && oy0.f.a(this.f396992i, d26Var.f396992i) && oy0.f.a(Integer.valueOf(this.f396993m), Integer.valueOf(d26Var.f396993m)) && oy0.f.a(this.f396994n, d26Var.f396994n) && oy0.f.a(Integer.valueOf(this.f396995o), Integer.valueOf(d26Var.f396995o)) && oy0.f.a(this.f396996p, d26Var.f396996p) && oy0.f.a(Integer.valueOf(this.f396997q), Integer.valueOf(d26Var.f396997q)) && oy0.f.a(Integer.valueOf(this.f396998r), Integer.valueOf(d26Var.f396998r)) && oy0.f.a(Integer.valueOf(this.f396999s), Integer.valueOf(d26Var.f396999s)) && oy0.f.a(Integer.valueOf(this.f397000t), Integer.valueOf(d26Var.f397000t)) && oy0.f.a(Integer.valueOf(this.f397001u), Integer.valueOf(d26Var.f397001u)) && oy0.f.a(this.f397002v, d26Var.f397002v) && oy0.f.a(Integer.valueOf(this.f397003w), Integer.valueOf(d26Var.f397003w)) && oy0.f.a(this.f397004x, d26Var.f397004x) && oy0.f.a(Integer.valueOf(this.f397005y), Integer.valueOf(d26Var.f397005y)) && oy0.f.a(this.f397006z, d26Var.f397006z);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397006z;
        LinkedList linkedList2 = this.f397004x;
        LinkedList linkedList3 = this.f397002v;
        LinkedList linkedList4 = this.f396996p;
        LinkedList linkedList5 = this.f396994n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f396987d);
            String str = this.f396988e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f396989f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f396990g);
            aVar.e(5, this.f396991h);
            nh5 nh5Var = this.f396992i;
            if (nh5Var != null) {
                aVar.i(6, nh5Var.computeSize());
                this.f396992i.writeFields(aVar);
            }
            aVar.e(7, this.f396993m);
            aVar.g(8, 8, linkedList5);
            aVar.e(9, this.f396995o);
            aVar.g(10, 8, linkedList4);
            aVar.e(11, this.f396997q);
            aVar.e(12, this.f396998r);
            aVar.e(13, this.f396999s);
            aVar.e(14, this.f397000t);
            aVar.e(15, this.f397001u);
            aVar.g(16, 8, linkedList3);
            aVar.e(17, this.f397003w);
            aVar.g(18, 8, linkedList2);
            aVar.e(19, this.f397005y);
            aVar.g(20, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f396987d) + 0;
            String str3 = this.f396988e;
            if (str3 != null) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f396989f;
            if (str4 != null) {
                iH += gl5.a.j(3, str4);
            }
            int iE = iH + gl5.a.e(4, this.f396990g) + gl5.a.e(5, this.f396991h);
            nh5 nh5Var2 = this.f396992i;
            if (nh5Var2 != null) {
                iE += gl5.a.i(6, nh5Var2.computeSize());
            }
            return iE + gl5.a.e(7, this.f396993m) + gl5.a.g(8, 8, linkedList5) + gl5.a.e(9, this.f396995o) + gl5.a.g(10, 8, linkedList4) + gl5.a.e(11, this.f396997q) + gl5.a.e(12, this.f396998r) + gl5.a.e(13, this.f396999s) + gl5.a.e(14, this.f397000t) + gl5.a.e(15, this.f397001u) + gl5.a.g(16, 8, linkedList3) + gl5.a.e(17, this.f397003w) + gl5.a.g(18, 8, linkedList2) + gl5.a.e(19, this.f397005y) + gl5.a.g(20, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList5.clear();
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
        d26 d26Var = (d26) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d26Var.f396987d = aVar3.i(iIntValue);
                return 0;
            case 2:
                d26Var.f396988e = aVar3.k(iIntValue);
                return 0;
            case 3:
                d26Var.f396989f = aVar3.k(iIntValue);
                return 0;
            case 4:
                d26Var.f396990g = aVar3.g(iIntValue);
                return 0;
            case 5:
                d26Var.f396991h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    d26Var.f396992i = nh5Var3;
                }
                return 0;
            case 7:
                d26Var.f396993m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    k16 k16Var = new k16();
                    if (bArr3 != null && bArr3.length > 0) {
                        k16Var.parseFrom(bArr3);
                    }
                    d26Var.f396994n.add(k16Var);
                }
                return 0;
            case 9:
                d26Var.f396995o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    k16 k16Var2 = new k16();
                    if (bArr4 != null && bArr4.length > 0) {
                        k16Var2.parseFrom(bArr4);
                    }
                    d26Var.f396996p.add(k16Var2);
                }
                return 0;
            case 11:
                d26Var.f396997q = aVar3.g(iIntValue);
                return 0;
            case 12:
                d26Var.f396998r = aVar3.g(iIntValue);
                return 0;
            case 13:
                d26Var.f396999s = aVar3.g(iIntValue);
                return 0;
            case 14:
                d26Var.f397000t = aVar3.g(iIntValue);
                return 0;
            case 15:
                d26Var.f397001u = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    oh5 oh5Var = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var.b(bArr5);
                    }
                    d26Var.f397002v.add(oh5Var);
                }
                return 0;
            case 17:
                d26Var.f397003w = aVar3.g(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    oh5 oh5Var2 = new oh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        oh5Var2.b(bArr6);
                    }
                    d26Var.f397004x.add(oh5Var2);
                }
                return 0;
            case 19:
                d26Var.f397005y = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    k16 k16Var3 = new k16();
                    if (bArr7 != null && bArr7.length > 0) {
                        k16Var3.parseFrom(bArr7);
                    }
                    d26Var.f397006z.add(k16Var3);
                }
                return 0;
            default:
                return -1;
        }
    }
}
