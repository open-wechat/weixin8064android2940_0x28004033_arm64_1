package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238865d;

    /* renamed from: e, reason: collision with root package name */
    public long f238866e;

    /* renamed from: h, reason: collision with root package name */
    public int f238869h;

    /* renamed from: i, reason: collision with root package name */
    public int f238870i;

    /* renamed from: m, reason: collision with root package name */
    public String f238871m;

    /* renamed from: n, reason: collision with root package name */
    public int f238872n;

    /* renamed from: p, reason: collision with root package name */
    public String f238874p;

    /* renamed from: q, reason: collision with root package name */
    public String f238875q;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f238867f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f238868g = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f238873o = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f238876r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f238877s = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f238878t = new boolean[15];

    static {
        new c90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c90 parseFrom(byte[] bArr) {
        return (c90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c90)) {
            return false;
        }
        c90 c90Var = (c90) fVar;
        return oy0.f.a(this.f238865d, c90Var.f238865d) && oy0.f.a(Long.valueOf(this.f238866e), Long.valueOf(c90Var.f238866e)) && oy0.f.a(this.f238867f, c90Var.f238867f) && oy0.f.a(this.f238868g, c90Var.f238868g) && oy0.f.a(Integer.valueOf(this.f238869h), Integer.valueOf(c90Var.f238869h)) && oy0.f.a(Integer.valueOf(this.f238870i), Integer.valueOf(c90Var.f238870i)) && oy0.f.a(this.f238871m, c90Var.f238871m) && oy0.f.a(Integer.valueOf(this.f238872n), Integer.valueOf(c90Var.f238872n)) && oy0.f.a(this.f238873o, c90Var.f238873o) && oy0.f.a(this.f238874p, c90Var.f238874p) && oy0.f.a(this.f238875q, c90Var.f238875q) && oy0.f.a(this.f238876r, c90Var.f238876r) && oy0.f.a(this.f238877s, c90Var.f238877s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238877s;
        LinkedList linkedList2 = this.f238876r;
        LinkedList linkedList3 = this.f238873o;
        LinkedList linkedList4 = this.f238868g;
        LinkedList linkedList5 = this.f238867f;
        int iH = 0;
        boolean[] zArr = this.f238878t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238865d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f238866e);
            }
            aVar.g(3, 8, linkedList5);
            aVar.g(4, 8, linkedList4);
            if (zArr[5]) {
                aVar.e(5, this.f238869h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f238870i);
            }
            String str2 = this.f238871m;
            if (str2 != null && zArr[7]) {
                aVar.j(7, str2);
            }
            if (zArr[8]) {
                aVar.e(8, this.f238872n);
            }
            aVar.g(9, 8, linkedList3);
            String str3 = this.f238874p;
            if (str3 != null && zArr[10]) {
                aVar.j(10, str3);
            }
            String str4 = this.f238875q;
            if (str4 != null && zArr[11]) {
                aVar.j(11, str4);
            }
            aVar.g(13, 8, linkedList2);
            aVar.g(14, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f238865d;
            if (str5 != null && zArr[1]) {
                iH = gl5.a.j(1, str5) + 0;
            }
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f238866e);
            }
            int iG = iH + gl5.a.g(3, 8, linkedList5) + gl5.a.g(4, 8, linkedList4);
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f238869h);
            }
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f238870i);
            }
            String str6 = this.f238871m;
            if (str6 != null && zArr[7]) {
                iG += gl5.a.j(7, str6);
            }
            if (zArr[8]) {
                iG += gl5.a.e(8, this.f238872n);
            }
            int iG2 = iG + gl5.a.g(9, 8, linkedList3);
            String str7 = this.f238874p;
            if (str7 != null && zArr[10]) {
                iG2 += gl5.a.j(10, str7);
            }
            String str8 = this.f238875q;
            if (str8 != null && zArr[11]) {
                iG2 += gl5.a.j(11, str8);
            }
            return iG2 + gl5.a.g(13, 8, linkedList2) + gl5.a.g(14, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f238865d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238866e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    a90 a90Var = new a90();
                    if (bArr != null && bArr.length > 0) {
                        a90Var.parseFrom(bArr);
                    }
                    linkedList5.add(a90Var);
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a90 a90Var2 = new a90();
                    if (bArr2 != null && bArr2.length > 0) {
                        a90Var2.parseFrom(bArr2);
                    }
                    linkedList4.add(a90Var2);
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f238869h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238870i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238871m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238872n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    a90 a90Var3 = new a90();
                    if (bArr3 != null && bArr3.length > 0) {
                        a90Var3.parseFrom(bArr3);
                    }
                    linkedList3.add(a90Var3);
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f238874p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238875q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
            default:
                return -1;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    a90 a90Var4 = new a90();
                    if (bArr4 != null && bArr4.length > 0) {
                        a90Var4.parseFrom(bArr4);
                    }
                    linkedList2.add(a90Var4);
                }
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    a90 a90Var5 = new a90();
                    if (bArr5 != null && bArr5.length > 0) {
                        a90Var5.parseFrom(bArr5);
                    }
                    linkedList.add(a90Var5);
                }
                zArr[14] = true;
                return 0;
        }
    }
}
