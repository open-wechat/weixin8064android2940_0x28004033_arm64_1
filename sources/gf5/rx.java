package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244104d;

    /* renamed from: e, reason: collision with root package name */
    public String f244105e;

    /* renamed from: g, reason: collision with root package name */
    public int f244107g;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f244106f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244108h = new boolean[5];

    static {
        new rx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rx parseFrom(byte[] bArr) {
        return (rx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rx)) {
            return false;
        }
        rx rxVar = (rx) fVar;
        return oy0.f.a(this.f244104d, rxVar.f244104d) && oy0.f.a(this.f244105e, rxVar.f244105e) && oy0.f.a(this.f244106f, rxVar.f244106f) && oy0.f.a(Integer.valueOf(this.f244107g), Integer.valueOf(rxVar.f244107g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244106f;
        boolean[] zArr = this.f244108h;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244104d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244105e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, linkedList);
            if (zArr[4]) {
                aVar.e(4, this.f244107g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f244104d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f244105e;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            int iG = iJ + gl5.a.g(3, 1, linkedList);
            return zArr[4] ? iG + gl5.a.e(4, this.f244107g) : iG;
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
            this.f244104d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244105e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            linkedList.add(aVar3.k(iIntValue));
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f244107g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
