package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class uv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245129d;

    /* renamed from: f, reason: collision with root package name */
    public boolean f245131f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f245132g;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f245130e = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245133h = new boolean[5];

    static {
        new uv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public uv parseFrom(byte[] bArr) {
        return (uv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uv)) {
            return false;
        }
        uv uvVar = (uv) fVar;
        return oy0.f.a(this.f245129d, uvVar.f245129d) && oy0.f.a(this.f245130e, uvVar.f245130e) && oy0.f.a(Boolean.valueOf(this.f245131f), Boolean.valueOf(uvVar.f245131f)) && oy0.f.a(Boolean.valueOf(this.f245132g), Boolean.valueOf(uvVar.f245132g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245130e;
        boolean[] zArr = this.f245133h;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245129d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            if (zArr[3]) {
                aVar.a(3, this.f245131f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f245132g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f245129d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            if (zArr[3]) {
                iG += gl5.a.a(3, this.f245131f);
            }
            return zArr[4] ? iG + gl5.a.a(4, this.f245132g) : iG;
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
            this.f245129d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f245131f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f245132g = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            tv tvVar = new tv();
            if (bArr != null && bArr.length > 0) {
                tvVar.parseFrom(bArr);
            }
            linkedList.add(tvVar);
        }
        zArr[2] = true;
        return 0;
    }
}
