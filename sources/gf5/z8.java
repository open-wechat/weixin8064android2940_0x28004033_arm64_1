package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class z8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public xd f246584d;

    /* renamed from: e */
    public long f246585e;

    /* renamed from: f */
    public String f246586f;

    /* renamed from: g */
    public String f246587g;

    /* renamed from: h */
    public String f246588h;

    /* renamed from: i */
    public y3 f246589i;

    /* renamed from: m */
    public xd f246590m;

    /* renamed from: o */
    public String f246592o;

    /* renamed from: p */
    public String f246593p;

    /* renamed from: q */
    public xd f246594q;

    /* renamed from: n */
    public final LinkedList f246591n = new LinkedList();

    /* renamed from: r */
    public final boolean[] f246595r = new boolean[12];

    static {
        new z8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public z8 parseFrom(byte[] bArr) {
        return (z8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z8)) {
            return false;
        }
        z8 z8Var = (z8) fVar;
        return oy0.f.a(this.f246584d, z8Var.f246584d) && oy0.f.a(Long.valueOf(this.f246585e), Long.valueOf(z8Var.f246585e)) && oy0.f.a(this.f246586f, z8Var.f246586f) && oy0.f.a(this.f246587g, z8Var.f246587g) && oy0.f.a(this.f246588h, z8Var.f246588h) && oy0.f.a(this.f246589i, z8Var.f246589i) && oy0.f.a(this.f246590m, z8Var.f246590m) && oy0.f.a(this.f246591n, z8Var.f246591n) && oy0.f.a(this.f246592o, z8Var.f246592o) && oy0.f.a(this.f246593p, z8Var.f246593p) && oy0.f.a(this.f246594q, z8Var.f246594q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246591n;
        boolean[] zArr = this.f246595r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xd xdVar = this.f246584d;
            if (xdVar != null && zArr[1]) {
                aVar.i(1, xdVar.computeSize());
                this.f246584d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f246585e);
            }
            String str = this.f246586f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f246587g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f246588h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            y3 y3Var = this.f246589i;
            if (y3Var != null && zArr[6]) {
                aVar.i(6, y3Var.computeSize());
                this.f246589i.writeFields(aVar);
            }
            xd xdVar2 = this.f246590m;
            if (xdVar2 != null && zArr[7]) {
                aVar.i(7, xdVar2.computeSize());
                this.f246590m.writeFields(aVar);
            }
            aVar.g(8, 8, linkedList);
            String str4 = this.f246592o;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            String str5 = this.f246593p;
            if (str5 != null && zArr[10]) {
                aVar.j(10, str5);
            }
            xd xdVar3 = this.f246594q;
            if (xdVar3 == null || !zArr[11]) {
                return 0;
            }
            aVar.i(11, xdVar3.computeSize());
            this.f246594q.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            xd xdVar4 = this.f246584d;
            int i17 = (xdVar4 == null || !zArr[1]) ? 0 : 0 + gl5.a.i(1, xdVar4.computeSize());
            if (zArr[2]) {
                i17 += gl5.a.h(2, this.f246585e);
            }
            String str6 = this.f246586f;
            if (str6 != null && zArr[3]) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f246587g;
            if (str7 != null && zArr[4]) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f246588h;
            if (str8 != null && zArr[5]) {
                i17 += gl5.a.j(5, str8);
            }
            y3 y3Var2 = this.f246589i;
            if (y3Var2 != null && zArr[6]) {
                i17 += gl5.a.i(6, y3Var2.computeSize());
            }
            xd xdVar5 = this.f246590m;
            if (xdVar5 != null && zArr[7]) {
                i17 += gl5.a.i(7, xdVar5.computeSize());
            }
            int iG = i17 + gl5.a.g(8, 8, linkedList);
            String str9 = this.f246592o;
            if (str9 != null && zArr[9]) {
                iG += gl5.a.j(9, str9);
            }
            String str10 = this.f246593p;
            if (str10 != null && zArr[10]) {
                iG += gl5.a.j(10, str10);
            }
            xd xdVar6 = this.f246594q;
            return (xdVar6 == null || !zArr[11]) ? iG : iG + gl5.a.i(11, xdVar6.computeSize());
        }
        if (i16 == 2) {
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    xd xdVar7 = new xd();
                    if (bArr != null && bArr.length > 0) {
                        xdVar7.parseFrom(bArr);
                    }
                    this.f246584d = xdVar7;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f246585e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246586f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246587g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246588h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    y3 y3Var3 = new y3();
                    if (bArr2 != null && bArr2.length > 0) {
                        y3Var3.parseFrom(bArr2);
                    }
                    this.f246589i = y3Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    xd xdVar8 = new xd();
                    if (bArr3 != null && bArr3.length > 0) {
                        xdVar8.parseFrom(bArr3);
                    }
                    this.f246590m = xdVar8;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    y8 y8Var = new y8();
                    if (bArr4 != null && bArr4.length > 0) {
                        y8Var.parseFrom(bArr4);
                    }
                    linkedList.add(y8Var);
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f246592o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246593p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    xd xdVar9 = new xd();
                    if (bArr5 != null && bArr5.length > 0) {
                        xdVar9.parseFrom(bArr5);
                    }
                    this.f246594q = xdVar9;
                }
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
