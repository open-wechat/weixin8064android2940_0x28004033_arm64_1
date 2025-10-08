package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vp extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f245590e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f245591f;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f245589d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f245592g = new boolean[4];

    static {
        new vp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vp parseFrom(byte[] bArr) {
        return (vp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vp)) {
            return false;
        }
        vp vpVar = (vp) fVar;
        return oy0.f.a(this.f245589d, vpVar.f245589d) && oy0.f.a(Integer.valueOf(this.f245590e), Integer.valueOf(vpVar.f245590e)) && oy0.f.a(this.f245591f, vpVar.f245591f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245589d;
        boolean[] zArr = this.f245592g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            if (zArr[2]) {
                aVar.e(2, this.f245590e);
            }
            com.tencent.mm.protobuf.g gVar = this.f245591f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            if (zArr[2]) {
                iG += gl5.a.e(2, this.f245590e);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f245591f;
            return (gVar2 == null || !zArr[3]) ? iG : iG + gl5.a.b(3, gVar2);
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
                this.f245590e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f245591f = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            up upVar = new up();
            if (bArr != null && bArr.length > 0) {
                upVar.parseFrom(bArr);
            }
            linkedList.add(upVar);
        }
        zArr[1] = true;
        return 0;
    }
}
