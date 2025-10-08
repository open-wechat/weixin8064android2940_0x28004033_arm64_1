package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ib extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f240952d;

    /* renamed from: f */
    public String f240954f;

    /* renamed from: g */
    public int f240955g;

    /* renamed from: e */
    public final LinkedList f240953e = new LinkedList();

    /* renamed from: h */
    public final boolean[] f240956h = new boolean[5];

    static {
        new ib();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ib parseFrom(byte[] bArr) {
        return (ib) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ib)) {
            return false;
        }
        ib ibVar = (ib) fVar;
        return oy0.f.a(Long.valueOf(this.f240952d), Long.valueOf(ibVar.f240952d)) && oy0.f.a(this.f240953e, ibVar.f240953e) && oy0.f.a(this.f240954f, ibVar.f240954f) && oy0.f.a(Integer.valueOf(this.f240955g), Integer.valueOf(ibVar.f240955g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ib();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240953e;
        boolean[] zArr = this.f240956h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f240952d);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f240954f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240955g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = (zArr[1] ? 0 + gl5.a.h(1, this.f240952d) : 0) + gl5.a.g(2, 8, linkedList);
            String str2 = this.f240954f;
            if (str2 != null && zArr[3]) {
                iH += gl5.a.j(3, str2);
            }
            return zArr[4] ? iH + gl5.a.e(4, this.f240955g) : iH;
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
            this.f240952d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f240954f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f240955g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            fe feVar = new fe();
            if (bArr != null && bArr.length > 0) {
                feVar.parseFrom(bArr);
            }
            linkedList.add(feVar);
        }
        zArr[2] = true;
        return 0;
    }
}
