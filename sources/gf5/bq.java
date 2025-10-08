package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f238671d;

    /* renamed from: e, reason: collision with root package name */
    public long f238672e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f238673f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238674g = new boolean[4];

    static {
        new bq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bq parseFrom(byte[] bArr) {
        return (bq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bq)) {
            return false;
        }
        bq bqVar = (bq) fVar;
        return oy0.f.a(Long.valueOf(this.f238671d), Long.valueOf(bqVar.f238671d)) && oy0.f.a(Long.valueOf(this.f238672e), Long.valueOf(bqVar.f238672e)) && oy0.f.a(this.f238673f, bqVar.f238673f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238673f;
        boolean[] zArr = this.f238674g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238671d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f238672e);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f238671d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f238672e);
            }
            return iH + gl5.a.g(3, 8, linkedList);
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
            this.f238671d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238672e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            cq cqVar = new cq();
            if (bArr != null && bArr.length > 0) {
                cqVar.parseFrom(bArr);
            }
            linkedList.add(cqVar);
        }
        zArr[3] = true;
        return 0;
    }
}
