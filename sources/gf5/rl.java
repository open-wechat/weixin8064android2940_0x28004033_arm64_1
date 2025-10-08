package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244036d;

    /* renamed from: e, reason: collision with root package name */
    public String f244037e;

    /* renamed from: g, reason: collision with root package name */
    public int f244039g;

    /* renamed from: h, reason: collision with root package name */
    public int f244040h;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f244038f = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244041i = new boolean[6];

    static {
        new rl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rl parseFrom(byte[] bArr) {
        return (rl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rl)) {
            return false;
        }
        rl rlVar = (rl) fVar;
        return oy0.f.a(Long.valueOf(this.f244036d), Long.valueOf(rlVar.f244036d)) && oy0.f.a(this.f244037e, rlVar.f244037e) && oy0.f.a(this.f244038f, rlVar.f244038f) && oy0.f.a(Integer.valueOf(this.f244039g), Integer.valueOf(rlVar.f244039g)) && oy0.f.a(Integer.valueOf(this.f244040h), Integer.valueOf(rlVar.f244040h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244038f;
        boolean[] zArr = this.f244041i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244036d);
            }
            String str = this.f244037e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            if (zArr[4]) {
                aVar.e(4, this.f244039g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f244040h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f244036d) : 0;
            String str2 = this.f244037e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            int iG = iH + gl5.a.g(3, 8, linkedList);
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f244039g);
            }
            return zArr[5] ? iG + gl5.a.e(5, this.f244040h) : iG;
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
        if (iIntValue == 1) {
            this.f244036d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244037e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f244039g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f244040h = aVar3.g(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            pl plVar = new pl();
            if (bArr != null && bArr.length > 0) {
                plVar.parseFrom(bArr);
            }
            linkedList.add(plVar);
        }
        zArr[3] = true;
        return 0;
    }
}
