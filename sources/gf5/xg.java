package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xg extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f246143e;

    /* renamed from: f, reason: collision with root package name */
    public int f246144f;

    /* renamed from: g, reason: collision with root package name */
    public int f246145g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f246142d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246146h = new boolean[5];

    static {
        new xg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xg parseFrom(byte[] bArr) {
        return (xg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xg)) {
            return false;
        }
        xg xgVar = (xg) fVar;
        return oy0.f.a(this.f246142d, xgVar.f246142d) && oy0.f.a(Integer.valueOf(this.f246143e), Integer.valueOf(xgVar.f246143e)) && oy0.f.a(Integer.valueOf(this.f246144f), Integer.valueOf(xgVar.f246144f)) && oy0.f.a(Integer.valueOf(this.f246145g), Integer.valueOf(xgVar.f246145g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246142d;
        boolean[] zArr = this.f246146h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            if (zArr[2]) {
                aVar.e(2, this.f246143e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246144f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246145g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            if (zArr[2]) {
                iG += gl5.a.e(2, this.f246143e);
            }
            if (zArr[3]) {
                iG += gl5.a.e(3, this.f246144f);
            }
            return zArr[4] ? iG + gl5.a.e(4, this.f246145g) : iG;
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f246143e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue == 3) {
                this.f246144f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f246145g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            wg wgVar = new wg();
            if (bArr != null && bArr.length > 0) {
                wgVar.parseFrom(bArr);
            }
            linkedList.add(wgVar);
        }
        zArr[1] = true;
        return 0;
    }
}
