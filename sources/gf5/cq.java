package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public zp f239039d;

    /* renamed from: e, reason: collision with root package name */
    public String f239040e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f239041f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239042g = new boolean[4];

    static {
        new cq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cq parseFrom(byte[] bArr) {
        return (cq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cq)) {
            return false;
        }
        cq cqVar = (cq) fVar;
        return oy0.f.a(this.f239039d, cqVar.f239039d) && oy0.f.a(this.f239040e, cqVar.f239040e) && oy0.f.a(this.f239041f, cqVar.f239041f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239041f;
        boolean[] zArr = this.f239042g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            zp zpVar = this.f239039d;
            if (zpVar != null && zArr[1]) {
                aVar.e(1, zpVar.f246731d);
            }
            String str = this.f239040e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            zp zpVar2 = this.f239039d;
            if (zpVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.e(1, zpVar2.f246731d);
            }
            String str2 = this.f239040e;
            if (str2 != null && zArr[2]) {
                iJ += gl5.a.j(2, str2);
            }
            return iJ + gl5.a.g(3, 8, linkedList);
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
            int iG = aVar3.g(iIntValue);
            this.f239039d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 30000 ? null : zp.Invalid : zp.Origin : zp.English : zp.Chinese;
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239040e = aVar3.k(iIntValue);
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
            dq dqVar = new dq();
            if (bArr != null && bArr.length > 0) {
                dqVar.parseFrom(bArr);
            }
            linkedList.add(dqVar);
        }
        zArr[3] = true;
        return 0;
    }
}
