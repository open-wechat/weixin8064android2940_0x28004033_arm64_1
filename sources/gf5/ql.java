package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ql extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243727d;

    /* renamed from: f, reason: collision with root package name */
    public long f243729f;

    /* renamed from: g, reason: collision with root package name */
    public long f243730g;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f243728e = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243731h = new boolean[6];

    static {
        new ql();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ql parseFrom(byte[] bArr) {
        return (ql) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ql)) {
            return false;
        }
        ql qlVar = (ql) fVar;
        return oy0.f.a(Long.valueOf(this.f243727d), Long.valueOf(qlVar.f243727d)) && oy0.f.a(this.f243728e, qlVar.f243728e) && oy0.f.a(Long.valueOf(this.f243729f), Long.valueOf(qlVar.f243729f)) && oy0.f.a(Long.valueOf(this.f243730g), Long.valueOf(qlVar.f243730g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ql();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243728e;
        boolean[] zArr = this.f243731h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243727d);
            }
            aVar.g(2, 8, linkedList);
            if (zArr[3]) {
                aVar.h(3, this.f243729f);
            }
            if (zArr[5]) {
                aVar.h(5, this.f243730g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = (zArr[1] ? 0 + gl5.a.h(1, this.f243727d) : 0) + gl5.a.g(2, 8, linkedList);
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f243729f);
            }
            return zArr[5] ? iH + gl5.a.h(5, this.f243730g) : iH;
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
            this.f243727d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f243729f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f243730g = aVar3.i(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            rl rlVar = new rl();
            if (bArr != null && bArr.length > 0) {
                rlVar.parseFrom(bArr);
            }
            linkedList.add(rlVar);
        }
        zArr[2] = true;
        return 0;
    }
}
