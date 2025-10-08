package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bu extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f238687e;

    /* renamed from: f, reason: collision with root package name */
    public long f238688f;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f238686d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f238689g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f238690h = new boolean[6];

    static {
        new bu();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bu parseFrom(byte[] bArr) {
        return (bu) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bu)) {
            return false;
        }
        bu buVar = (bu) fVar;
        return oy0.f.a(this.f238686d, buVar.f238686d) && oy0.f.a(Integer.valueOf(this.f238687e), Integer.valueOf(buVar.f238687e)) && oy0.f.a(Long.valueOf(this.f238688f), Long.valueOf(buVar.f238688f)) && oy0.f.a(this.f238689g, buVar.f238689g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bu();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238689g;
        LinkedList linkedList2 = this.f238686d;
        boolean[] zArr = this.f238690h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            if (zArr[2]) {
                aVar.e(2, this.f238687e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f238688f);
            }
            aVar.g(5, 3, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0;
            if (zArr[2]) {
                iG += gl5.a.e(2, this.f238687e);
            }
            if (zArr[3]) {
                iG += gl5.a.h(3, this.f238688f);
            }
            return iG + gl5.a.g(5, 3, linkedList);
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f238687e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue == 3) {
                this.f238688f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            linkedList.add(Long.valueOf(aVar3.i(iIntValue)));
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            au auVar = new au();
            if (bArr != null && bArr.length > 0) {
                auVar.parseFrom(bArr);
            }
            linkedList2.add(auVar);
        }
        zArr[1] = true;
        return 0;
    }
}
