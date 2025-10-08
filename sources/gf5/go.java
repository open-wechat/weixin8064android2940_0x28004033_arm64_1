package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class go extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240407d;

    /* renamed from: e, reason: collision with root package name */
    public float f240408e;

    /* renamed from: f, reason: collision with root package name */
    public int f240409f;

    /* renamed from: g, reason: collision with root package name */
    public int f240410g;

    /* renamed from: h, reason: collision with root package name */
    public int f240411h;

    /* renamed from: i, reason: collision with root package name */
    public int f240412i;

    /* renamed from: n, reason: collision with root package name */
    public float f240414n;

    /* renamed from: p, reason: collision with root package name */
    public int f240416p;

    /* renamed from: q, reason: collision with root package name */
    public int f240417q;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f240413m = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f240415o = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f240418r = new boolean[12];

    static {
        new go();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public go parseFrom(byte[] bArr) {
        return (go) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof go)) {
            return false;
        }
        go goVar = (go) fVar;
        return oy0.f.a(Integer.valueOf(this.f240407d), Integer.valueOf(goVar.f240407d)) && oy0.f.a(Float.valueOf(this.f240408e), Float.valueOf(goVar.f240408e)) && oy0.f.a(Integer.valueOf(this.f240409f), Integer.valueOf(goVar.f240409f)) && oy0.f.a(Integer.valueOf(this.f240410g), Integer.valueOf(goVar.f240410g)) && oy0.f.a(Integer.valueOf(this.f240411h), Integer.valueOf(goVar.f240411h)) && oy0.f.a(Integer.valueOf(this.f240412i), Integer.valueOf(goVar.f240412i)) && oy0.f.a(this.f240413m, goVar.f240413m) && oy0.f.a(Float.valueOf(this.f240414n), Float.valueOf(goVar.f240414n)) && oy0.f.a(this.f240415o, goVar.f240415o) && oy0.f.a(Integer.valueOf(this.f240416p), Integer.valueOf(goVar.f240416p)) && oy0.f.a(Integer.valueOf(this.f240417q), Integer.valueOf(goVar.f240417q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new go();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240415o;
        LinkedList linkedList2 = this.f240413m;
        boolean[] zArr = this.f240418r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240407d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f240408e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240409f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240410g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240411h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240412i);
            }
            aVar.g(7, 1, linkedList2);
            if (zArr[8]) {
                aVar.d(8, this.f240414n);
            }
            aVar.g(9, 8, linkedList);
            if (zArr[10]) {
                aVar.e(10, this.f240416p);
            }
            if (!zArr[11]) {
                return 0;
            }
            aVar.e(11, this.f240417q);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240407d) : 0;
            if (zArr[2]) {
                iE += gl5.a.d(2, this.f240408e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f240409f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f240410g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f240411h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f240412i);
            }
            int iG = iE + gl5.a.g(7, 1, linkedList2);
            if (zArr[8]) {
                iG += gl5.a.d(8, this.f240414n);
            }
            int iG2 = iG + gl5.a.g(9, 8, linkedList);
            if (zArr[10]) {
                iG2 += gl5.a.e(10, this.f240416p);
            }
            return zArr[11] ? iG2 + gl5.a.e(11, this.f240417q) : iG2;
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
                this.f240407d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240408e = aVar3.f(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240409f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240410g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240411h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240412i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[7] = true;
                return 0;
            case 8:
                this.f240414n = aVar3.f(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ho hoVar = new ho();
                    if (bArr != null && bArr.length > 0) {
                        hoVar.parseFrom(bArr);
                    }
                    linkedList.add(hoVar);
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f240416p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240417q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
