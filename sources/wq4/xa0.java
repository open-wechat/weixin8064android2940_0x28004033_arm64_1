package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f414149d;

    /* renamed from: e, reason: collision with root package name */
    public String f414150e;

    /* renamed from: f, reason: collision with root package name */
    public bp3 f414151f;

    /* renamed from: g, reason: collision with root package name */
    public g86 f414152g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f414153h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public boolean f414154i;

    /* renamed from: m, reason: collision with root package name */
    public int f414155m;

    /* renamed from: n, reason: collision with root package name */
    public ko f414156n;

    /* renamed from: o, reason: collision with root package name */
    public ko f414157o;

    /* renamed from: p, reason: collision with root package name */
    public g86 f414158p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xa0)) {
            return false;
        }
        xa0 xa0Var = (xa0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f414149d), Boolean.valueOf(xa0Var.f414149d)) && oy0.f.a(this.f414150e, xa0Var.f414150e) && oy0.f.a(this.f414151f, xa0Var.f414151f) && oy0.f.a(this.f414152g, xa0Var.f414152g) && oy0.f.a(this.f414153h, xa0Var.f414153h) && oy0.f.a(Boolean.valueOf(this.f414154i), Boolean.valueOf(xa0Var.f414154i)) && oy0.f.a(Integer.valueOf(this.f414155m), Integer.valueOf(xa0Var.f414155m)) && oy0.f.a(this.f414156n, xa0Var.f414156n) && oy0.f.a(this.f414157o, xa0Var.f414157o) && oy0.f.a(this.f414158p, xa0Var.f414158p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414153h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f414149d);
            String str = this.f414150e;
            if (str != null) {
                aVar.j(2, str);
            }
            bp3 bp3Var = this.f414151f;
            if (bp3Var != null) {
                aVar.i(3, bp3Var.computeSize());
                this.f414151f.writeFields(aVar);
            }
            g86 g86Var = this.f414152g;
            if (g86Var != null) {
                aVar.i(4, g86Var.computeSize());
                this.f414152g.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList);
            aVar.a(6, this.f414154i);
            aVar.e(7, this.f414155m);
            ko koVar = this.f414156n;
            if (koVar != null) {
                aVar.i(8, koVar.computeSize());
                this.f414156n.writeFields(aVar);
            }
            ko koVar2 = this.f414157o;
            if (koVar2 != null) {
                aVar.i(9, koVar2.computeSize());
                this.f414157o.writeFields(aVar);
            }
            g86 g86Var2 = this.f414158p;
            if (g86Var2 != null) {
                aVar.i(10, g86Var2.computeSize());
                this.f414158p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f414149d) + 0;
            String str2 = this.f414150e;
            if (str2 != null) {
                iA += gl5.a.j(2, str2);
            }
            bp3 bp3Var2 = this.f414151f;
            if (bp3Var2 != null) {
                iA += gl5.a.i(3, bp3Var2.computeSize());
            }
            g86 g86Var3 = this.f414152g;
            if (g86Var3 != null) {
                iA += gl5.a.i(4, g86Var3.computeSize());
            }
            int iG = iA + gl5.a.g(5, 8, linkedList) + gl5.a.a(6, this.f414154i) + gl5.a.e(7, this.f414155m);
            ko koVar3 = this.f414156n;
            if (koVar3 != null) {
                iG += gl5.a.i(8, koVar3.computeSize());
            }
            ko koVar4 = this.f414157o;
            if (koVar4 != null) {
                iG += gl5.a.i(9, koVar4.computeSize());
            }
            g86 g86Var4 = this.f414158p;
            return g86Var4 != null ? iG + gl5.a.i(10, g86Var4.computeSize()) : iG;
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
        xa0 xa0Var = (xa0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xa0Var.f414149d = aVar3.c(iIntValue);
                return 0;
            case 2:
                xa0Var.f414150e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    bp3 bp3Var3 = new bp3();
                    if (bArr2 != null && bArr2.length > 0) {
                        bp3Var3.parseFrom(bArr2);
                    }
                    xa0Var.f414151f = bp3Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    g86 g86Var5 = new g86();
                    if (bArr3 != null && bArr3.length > 0) {
                        g86Var5.parseFrom(bArr3);
                    }
                    xa0Var.f414152g = g86Var5;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    g86 g86Var6 = new g86();
                    if (bArr4 != null && bArr4.length > 0) {
                        g86Var6.parseFrom(bArr4);
                    }
                    xa0Var.f414153h.add(g86Var6);
                }
                return 0;
            case 6:
                xa0Var.f414154i = aVar3.c(iIntValue);
                return 0;
            case 7:
                xa0Var.f414155m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    ko koVar5 = new ko();
                    if (bArr5 != null && bArr5.length > 0) {
                        koVar5.parseFrom(bArr5);
                    }
                    xa0Var.f414156n = koVar5;
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    ko koVar6 = new ko();
                    if (bArr6 != null && bArr6.length > 0) {
                        koVar6.parseFrom(bArr6);
                    }
                    xa0Var.f414157o = koVar6;
                }
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    g86 g86Var7 = new g86();
                    if (bArr7 != null && bArr7.length > 0) {
                        g86Var7.parseFrom(bArr7);
                    }
                    xa0Var.f414158p = g86Var7;
                }
                return 0;
            default:
                return -1;
        }
    }
}
