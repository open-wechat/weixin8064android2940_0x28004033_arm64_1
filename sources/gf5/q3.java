package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q3 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public s3 f243537e;

    /* renamed from: g, reason: collision with root package name */
    public fg f243539g;

    /* renamed from: h, reason: collision with root package name */
    public fg f243540h;

    /* renamed from: i, reason: collision with root package name */
    public fg f243541i;

    /* renamed from: m, reason: collision with root package name */
    public fg f243542m;

    /* renamed from: n, reason: collision with root package name */
    public String f243543n;

    /* renamed from: o, reason: collision with root package name */
    public fg f243544o;

    /* renamed from: p, reason: collision with root package name */
    public String f243545p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f243546q;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f243536d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f243538f = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f243547r = new boolean[12];

    static {
        new q3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q3 parseFrom(byte[] bArr) {
        return (q3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q3)) {
            return false;
        }
        q3 q3Var = (q3) fVar;
        return oy0.f.a(this.f243536d, q3Var.f243536d) && oy0.f.a(this.f243537e, q3Var.f243537e) && oy0.f.a(this.f243538f, q3Var.f243538f) && oy0.f.a(this.f243539g, q3Var.f243539g) && oy0.f.a(this.f243540h, q3Var.f243540h) && oy0.f.a(this.f243541i, q3Var.f243541i) && oy0.f.a(this.f243542m, q3Var.f243542m) && oy0.f.a(this.f243543n, q3Var.f243543n) && oy0.f.a(this.f243544o, q3Var.f243544o) && oy0.f.a(this.f243545p, q3Var.f243545p) && oy0.f.a(Boolean.valueOf(this.f243546q), Boolean.valueOf(q3Var.f243546q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243538f;
        LinkedList linkedList2 = this.f243536d;
        boolean[] zArr = this.f243547r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            s3 s3Var = this.f243537e;
            if (s3Var != null && zArr[2]) {
                aVar.i(2, s3Var.computeSize());
                this.f243537e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            fg fgVar = this.f243539g;
            if (fgVar != null && zArr[4]) {
                aVar.i(4, fgVar.computeSize());
                this.f243539g.writeFields(aVar);
            }
            fg fgVar2 = this.f243540h;
            if (fgVar2 != null && zArr[5]) {
                aVar.i(5, fgVar2.computeSize());
                this.f243540h.writeFields(aVar);
            }
            fg fgVar3 = this.f243541i;
            if (fgVar3 != null && zArr[6]) {
                aVar.i(6, fgVar3.computeSize());
                this.f243541i.writeFields(aVar);
            }
            fg fgVar4 = this.f243542m;
            if (fgVar4 != null && zArr[7]) {
                aVar.i(7, fgVar4.computeSize());
                this.f243542m.writeFields(aVar);
            }
            String str = this.f243543n;
            if (str != null && zArr[8]) {
                aVar.j(8, str);
            }
            fg fgVar5 = this.f243544o;
            if (fgVar5 != null && zArr[9]) {
                aVar.i(9, fgVar5.computeSize());
                this.f243544o.writeFields(aVar);
            }
            String str2 = this.f243545p;
            if (str2 != null && zArr[10]) {
                aVar.j(10, str2);
            }
            if (zArr[11]) {
                aVar.a(11, this.f243546q);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0;
            s3 s3Var2 = this.f243537e;
            if (s3Var2 != null && zArr[2]) {
                iG += gl5.a.i(2, s3Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(3, 8, linkedList);
            fg fgVar6 = this.f243539g;
            if (fgVar6 != null && zArr[4]) {
                iG2 += gl5.a.i(4, fgVar6.computeSize());
            }
            fg fgVar7 = this.f243540h;
            if (fgVar7 != null && zArr[5]) {
                iG2 += gl5.a.i(5, fgVar7.computeSize());
            }
            fg fgVar8 = this.f243541i;
            if (fgVar8 != null && zArr[6]) {
                iG2 += gl5.a.i(6, fgVar8.computeSize());
            }
            fg fgVar9 = this.f243542m;
            if (fgVar9 != null && zArr[7]) {
                iG2 += gl5.a.i(7, fgVar9.computeSize());
            }
            String str3 = this.f243543n;
            if (str3 != null && zArr[8]) {
                iG2 += gl5.a.j(8, str3);
            }
            fg fgVar10 = this.f243544o;
            if (fgVar10 != null && zArr[9]) {
                iG2 += gl5.a.i(9, fgVar10.computeSize());
            }
            String str4 = this.f243545p;
            if (str4 != null && zArr[10]) {
                iG2 += gl5.a.j(10, str4);
            }
            return zArr[11] ? iG2 + gl5.a.a(11, this.f243546q) : iG2;
        }
        if (i16 == 2) {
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    p3 p3Var = new p3();
                    if (bArr != null && bArr.length > 0) {
                        p3Var.parseFrom(bArr);
                    }
                    linkedList2.add(p3Var);
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    s3 s3Var3 = new s3();
                    if (bArr2 != null && bArr2.length > 0) {
                        s3Var3.parseFrom(bArr2);
                    }
                    this.f243537e = s3Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    r3 r3Var = new r3();
                    if (bArr3 != null && bArr3.length > 0) {
                        r3Var.parseFrom(bArr3);
                    }
                    linkedList.add(r3Var);
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    fg fgVar11 = new fg();
                    if (bArr4 != null && bArr4.length > 0) {
                        fgVar11.parseFrom(bArr4);
                    }
                    this.f243539g = fgVar11;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    fg fgVar12 = new fg();
                    if (bArr5 != null && bArr5.length > 0) {
                        fgVar12.parseFrom(bArr5);
                    }
                    this.f243540h = fgVar12;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    fg fgVar13 = new fg();
                    if (bArr6 != null && bArr6.length > 0) {
                        fgVar13.parseFrom(bArr6);
                    }
                    this.f243541i = fgVar13;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    fg fgVar14 = new fg();
                    if (bArr7 != null && bArr7.length > 0) {
                        fgVar14.parseFrom(bArr7);
                    }
                    this.f243542m = fgVar14;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f243543n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    fg fgVar15 = new fg();
                    if (bArr8 != null && bArr8.length > 0) {
                        fgVar15.parseFrom(bArr8);
                    }
                    this.f243544o = fgVar15;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f243545p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243546q = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
