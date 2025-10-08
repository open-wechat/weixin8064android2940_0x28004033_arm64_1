package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rs extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244087d;

    /* renamed from: f, reason: collision with root package name */
    public int f244089f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f244088e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244090g = new boolean[4];

    static {
        new rs();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rs parseFrom(byte[] bArr) {
        return (rs) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rs)) {
            return false;
        }
        rs rsVar = (rs) fVar;
        return oy0.f.a(this.f244087d, rsVar.f244087d) && oy0.f.a(this.f244088e, rsVar.f244088e) && oy0.f.a(Integer.valueOf(this.f244089f), Integer.valueOf(rsVar.f244089f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rs();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244088e;
        boolean[] zArr = this.f244090g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244087d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            if (zArr[3]) {
                aVar.e(3, this.f244089f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244087d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            return zArr[3] ? iG + gl5.a.e(3, this.f244089f) : iG;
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
            this.f244087d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f244089f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ss ssVar = new ss();
            if (bArr != null && bArr.length > 0) {
                ssVar.parseFrom(bArr);
            }
            linkedList.add(ssVar);
        }
        zArr[2] = true;
        return 0;
    }
}
