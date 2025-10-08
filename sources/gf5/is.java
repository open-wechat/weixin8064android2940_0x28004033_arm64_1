package gf5;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class is extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241099d;

    /* renamed from: e, reason: collision with root package name */
    public String f241100e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f241101f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241102g = new boolean[5];

    static {
        new is();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public is parseFrom(byte[] bArr) {
        return (is) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof is)) {
            return false;
        }
        is isVar = (is) fVar;
        return oy0.f.a(this.f241099d, isVar.f241099d) && oy0.f.a(this.f241100e, isVar.f241100e) && oy0.f.a(this.f241101f, isVar.f241101f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new is();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241101f;
        boolean[] zArr = this.f241102g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241099d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241100e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f241099d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f241100e;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(4, 8, linkedList);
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
            this.f241099d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241100e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ks ksVar = new ks();
            if (bArr != null && bArr.length > 0) {
                ksVar.parseFrom(bArr);
            }
            linkedList.add(ksVar);
        }
        zArr[4] = true;
        return 0;
    }
}
