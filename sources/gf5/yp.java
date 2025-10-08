package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246432d;

    /* renamed from: e, reason: collision with root package name */
    public long f246433e;

    /* renamed from: f, reason: collision with root package name */
    public long f246434f;

    /* renamed from: g, reason: collision with root package name */
    public long f246435g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f246436h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f246437i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f246438m = new boolean[7];

    static {
        new yp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yp parseFrom(byte[] bArr) {
        return (yp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yp)) {
            return false;
        }
        yp ypVar = (yp) fVar;
        return oy0.f.a(Integer.valueOf(this.f246432d), Integer.valueOf(ypVar.f246432d)) && oy0.f.a(Long.valueOf(this.f246433e), Long.valueOf(ypVar.f246433e)) && oy0.f.a(Long.valueOf(this.f246434f), Long.valueOf(ypVar.f246434f)) && oy0.f.a(Long.valueOf(this.f246435g), Long.valueOf(ypVar.f246435g)) && oy0.f.a(this.f246436h, ypVar.f246436h) && oy0.f.a(this.f246437i, ypVar.f246437i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246437i;
        LinkedList linkedList2 = this.f246436h;
        boolean[] zArr = this.f246438m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246432d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f246433e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f246434f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f246435g);
            }
            aVar.g(5, 8, linkedList2);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246432d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f246433e);
            }
            if (zArr[3]) {
                iE += gl5.a.h(3, this.f246434f);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f246435g);
            }
            return iE + gl5.a.g(5, 8, linkedList2) + gl5.a.g(6, 8, linkedList);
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
                this.f246432d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246433e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246434f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246435g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    bq bqVar = new bq();
                    if (bArr != null && bArr.length > 0) {
                        bqVar.parseFrom(bArr);
                    }
                    linkedList2.add(bqVar);
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    aq aqVar = new aq();
                    if (bArr2 != null && bArr2.length > 0) {
                        aqVar.parseFrom(bArr2);
                    }
                    linkedList.add(aqVar);
                }
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
