package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ls extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242036d;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f242038f;

    /* renamed from: i, reason: collision with root package name */
    public String f242041i;

    /* renamed from: m, reason: collision with root package name */
    public cs f242042m;

    /* renamed from: n, reason: collision with root package name */
    public cs f242043n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f242044o;

    /* renamed from: p, reason: collision with root package name */
    public int f242045p;

    /* renamed from: s, reason: collision with root package name */
    public boolean f242048s;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f242037e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f242039g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f242040h = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f242046q = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f242047r = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f242049t = new boolean[15];

    static {
        new ls();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ls parseFrom(byte[] bArr) {
        return (ls) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ls)) {
            return false;
        }
        ls lsVar = (ls) fVar;
        return oy0.f.a(this.f242036d, lsVar.f242036d) && oy0.f.a(this.f242037e, lsVar.f242037e) && oy0.f.a(this.f242038f, lsVar.f242038f) && oy0.f.a(this.f242039g, lsVar.f242039g) && oy0.f.a(this.f242040h, lsVar.f242040h) && oy0.f.a(this.f242041i, lsVar.f242041i) && oy0.f.a(this.f242042m, lsVar.f242042m) && oy0.f.a(this.f242043n, lsVar.f242043n) && oy0.f.a(this.f242044o, lsVar.f242044o) && oy0.f.a(Integer.valueOf(this.f242045p), Integer.valueOf(lsVar.f242045p)) && oy0.f.a(this.f242046q, lsVar.f242046q) && oy0.f.a(this.f242047r, lsVar.f242047r) && oy0.f.a(Boolean.valueOf(this.f242048s), Boolean.valueOf(lsVar.f242048s));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ls();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242047r;
        LinkedList linkedList2 = this.f242046q;
        LinkedList linkedList3 = this.f242040h;
        LinkedList linkedList4 = this.f242039g;
        LinkedList linkedList5 = this.f242037e;
        int iJ = 0;
        boolean[] zArr = this.f242049t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242036d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList5);
            com.tencent.mm.protobuf.g gVar = this.f242038f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            aVar.g(4, 8, linkedList4);
            aVar.g(5, 8, linkedList3);
            String str2 = this.f242041i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            cs csVar = this.f242042m;
            if (csVar != null && zArr[7]) {
                aVar.i(7, csVar.computeSize());
                this.f242042m.writeFields(aVar);
            }
            cs csVar2 = this.f242043n;
            if (csVar2 != null && zArr[8]) {
                aVar.i(8, csVar2.computeSize());
                this.f242043n.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f242044o;
            if (gVar2 != null && zArr[9]) {
                aVar.b(9, gVar2);
            }
            if (zArr[10]) {
                aVar.e(10, this.f242045p);
            }
            aVar.g(11, 8, linkedList2);
            aVar.g(12, 8, linkedList);
            if (zArr[14]) {
                aVar.a(14, this.f242048s);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f242036d;
            if (str3 != null && zArr[1]) {
                iJ = gl5.a.j(1, str3) + 0;
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList5);
            com.tencent.mm.protobuf.g gVar3 = this.f242038f;
            if (gVar3 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar3);
            }
            int iG2 = iG + gl5.a.g(4, 8, linkedList4) + gl5.a.g(5, 8, linkedList3);
            String str4 = this.f242041i;
            if (str4 != null && zArr[6]) {
                iG2 += gl5.a.j(6, str4);
            }
            cs csVar3 = this.f242042m;
            if (csVar3 != null && zArr[7]) {
                iG2 += gl5.a.i(7, csVar3.computeSize());
            }
            cs csVar4 = this.f242043n;
            if (csVar4 != null && zArr[8]) {
                iG2 += gl5.a.i(8, csVar4.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f242044o;
            if (gVar4 != null && zArr[9]) {
                iG2 += gl5.a.b(9, gVar4);
            }
            if (zArr[10]) {
                iG2 += gl5.a.e(10, this.f242045p);
            }
            int iG3 = iG2 + gl5.a.g(11, 8, linkedList2) + gl5.a.g(12, 8, linkedList);
            return zArr[14] ? iG3 + gl5.a.a(14, this.f242048s) : iG3;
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
                this.f242036d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    gs gsVar = new gs();
                    if (bArr != null && bArr.length > 0) {
                        gsVar.parseFrom(bArr);
                    }
                    linkedList5.add(gsVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f242038f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    js jsVar = new js();
                    if (bArr2 != null && bArr2.length > 0) {
                        jsVar.parseFrom(bArr2);
                    }
                    linkedList4.add(jsVar);
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    hs hsVar = new hs();
                    if (bArr3 != null && bArr3.length > 0) {
                        hsVar.parseFrom(bArr3);
                    }
                    linkedList3.add(hsVar);
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f242041i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    cs csVar5 = new cs();
                    if (bArr4 != null && bArr4.length > 0) {
                        csVar5.parseFrom(bArr4);
                    }
                    this.f242042m = csVar5;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    cs csVar6 = new cs();
                    if (bArr5 != null && bArr5.length > 0) {
                        csVar6.parseFrom(bArr5);
                    }
                    this.f242043n = csVar6;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f242044o = aVar3.d(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f242045p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    fs fsVar = new fs();
                    if (bArr6 != null && bArr6.length > 0) {
                        fsVar.parseFrom(bArr6);
                    }
                    linkedList2.add(fsVar);
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    ds dsVar = new ds();
                    if (bArr7 != null && bArr7.length > 0) {
                        dsVar.parseFrom(bArr7);
                    }
                    linkedList.add(dsVar);
                }
                zArr[12] = true;
                return 0;
            case 13:
            default:
                return -1;
            case 14:
                this.f242048s = aVar3.c(iIntValue);
                zArr[14] = true;
                return 0;
        }
    }
}
