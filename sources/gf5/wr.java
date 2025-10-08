package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class wr extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f245876e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f245875d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f245877f = new boolean[3];

    static {
        new wr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wr parseFrom(byte[] bArr) {
        return (wr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wr)) {
            return false;
        }
        wr wrVar = (wr) fVar;
        return oy0.f.a(this.f245875d, wrVar.f245875d) && oy0.f.a(Integer.valueOf(this.f245876e), Integer.valueOf(wrVar.f245876e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245877f;
        LinkedList linkedList = this.f245875d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            if (zArr[2]) {
                aVar.e(2, this.f245876e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            return zArr[2] ? iG + gl5.a.e(2, this.f245876e) : iG;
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
            if (iIntValue != 2) {
                return -1;
            }
            this.f245876e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            vr vrVar = new vr();
            if (bArr != null && bArr.length > 0) {
                vrVar.parseFrom(bArr);
            }
            linkedList.add(vrVar);
        }
        zArr[1] = true;
        return 0;
    }
}
