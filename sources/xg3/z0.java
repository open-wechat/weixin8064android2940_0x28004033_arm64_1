package xg3;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class z0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f423561d;

    /* renamed from: e, reason: collision with root package name */
    public x0 f423562e;

    /* renamed from: i, reason: collision with root package name */
    public String f423566i;

    /* renamed from: m, reason: collision with root package name */
    public String f423567m;

    /* renamed from: p, reason: collision with root package name */
    public String f423570p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f423571q;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f423563f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f423564g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f423565h = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f423568n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f423569o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) fVar;
        return oy0.f.a(Integer.valueOf(this.f423561d), Integer.valueOf(z0Var.f423561d)) && oy0.f.a(this.f423562e, z0Var.f423562e) && oy0.f.a(this.f423563f, z0Var.f423563f) && oy0.f.a(this.f423564g, z0Var.f423564g) && oy0.f.a(this.f423565h, z0Var.f423565h) && oy0.f.a(this.f423566i, z0Var.f423566i) && oy0.f.a(this.f423567m, z0Var.f423567m) && oy0.f.a(this.f423568n, z0Var.f423568n) && oy0.f.a(this.f423569o, z0Var.f423569o) && oy0.f.a(this.f423570p, z0Var.f423570p) && oy0.f.a(Boolean.valueOf(this.f423571q), Boolean.valueOf(z0Var.f423571q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f423569o;
        LinkedList linkedList2 = this.f423568n;
        LinkedList linkedList3 = this.f423565h;
        LinkedList linkedList4 = this.f423564g;
        LinkedList linkedList5 = this.f423563f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f423561d);
            x0 x0Var = this.f423562e;
            if (x0Var != null) {
                aVar.i(2, x0Var.computeSize());
                this.f423562e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList5);
            aVar.g(4, 8, linkedList4);
            aVar.g(5, 8, linkedList3);
            String str = this.f423566i;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f423567m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.g(8, 8, linkedList2);
            aVar.g(9, 8, linkedList);
            String str3 = this.f423570p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            aVar.a(11, this.f423571q);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f423561d) + 0;
            x0 x0Var2 = this.f423562e;
            if (x0Var2 != null) {
                iE += gl5.a.i(2, x0Var2.computeSize());
            }
            int iG = iE + gl5.a.g(3, 8, linkedList5) + gl5.a.g(4, 8, linkedList4) + gl5.a.g(5, 8, linkedList3);
            String str4 = this.f423566i;
            if (str4 != null) {
                iG += gl5.a.j(6, str4);
            }
            String str5 = this.f423567m;
            if (str5 != null) {
                iG += gl5.a.j(7, str5);
            }
            int iG2 = iG + gl5.a.g(8, 8, linkedList2) + gl5.a.g(9, 8, linkedList);
            String str6 = this.f423570p;
            if (str6 != null) {
                iG2 += gl5.a.j(10, str6);
            }
            return iG2 + gl5.a.a(11, this.f423571q);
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
        z0 z0Var = (z0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                z0Var.f423561d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    x0 x0Var3 = new x0();
                    if (bArr2 != null && bArr2.length > 0) {
                        x0Var3.parseFrom(bArr2);
                    }
                    z0Var.f423562e = x0Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    x0 x0Var4 = new x0();
                    if (bArr3 != null && bArr3.length > 0) {
                        x0Var4.parseFrom(bArr3);
                    }
                    z0Var.f423563f.add(x0Var4);
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    x0 x0Var5 = new x0();
                    if (bArr4 != null && bArr4.length > 0) {
                        x0Var5.parseFrom(bArr4);
                    }
                    z0Var.f423564g.add(x0Var5);
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    x0 x0Var6 = new x0();
                    if (bArr5 != null && bArr5.length > 0) {
                        x0Var6.parseFrom(bArr5);
                    }
                    z0Var.f423565h.add(x0Var6);
                }
                return 0;
            case 6:
                z0Var.f423566i = aVar3.k(iIntValue);
                return 0;
            case 7:
                z0Var.f423567m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    w0 w0Var = new w0();
                    if (bArr6 != null && bArr6.length > 0) {
                        w0Var.parseFrom(bArr6);
                    }
                    z0Var.f423568n.add(w0Var);
                }
                return 0;
            case 9:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    w0 w0Var2 = new w0();
                    if (bArr7 != null && bArr7.length > 0) {
                        w0Var2.parseFrom(bArr7);
                    }
                    z0Var.f423569o.add(w0Var2);
                }
                return 0;
            case 10:
                z0Var.f423570p = aVar3.k(iIntValue);
                return 0;
            case 11:
                z0Var.f423571q = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
