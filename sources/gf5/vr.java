package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245596d;

    /* renamed from: e, reason: collision with root package name */
    public int f245597e;

    /* renamed from: f, reason: collision with root package name */
    public long f245598f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f245599g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245600h = new boolean[5];

    static {
        new vr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vr parseFrom(byte[] bArr) {
        return (vr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vr)) {
            return false;
        }
        vr vrVar = (vr) fVar;
        return oy0.f.a(this.f245596d, vrVar.f245596d) && oy0.f.a(Integer.valueOf(this.f245597e), Integer.valueOf(vrVar.f245597e)) && oy0.f.a(Long.valueOf(this.f245598f), Long.valueOf(vrVar.f245598f)) && oy0.f.a(this.f245599g, vrVar.f245599g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245599g;
        boolean[] zArr = this.f245600h;
        int iH = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245596d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245597e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f245598f);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f245596d;
            if (str2 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f245597e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f245598f);
            }
            return iH + gl5.a.g(4, 8, linkedList);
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
            this.f245596d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245597e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245598f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ur urVar = new ur();
            if (bArr != null && bArr.length > 0) {
                urVar.parseFrom(bArr);
            }
            linkedList.add(urVar);
        }
        zArr[4] = true;
        return 0;
    }
}
