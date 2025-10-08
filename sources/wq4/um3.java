package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class um3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f411765d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f411766e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f411767f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f411768g = -1;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f411769h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f411770i = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f411771m = -1;

    /* renamed from: n, reason: collision with root package name */
    public long f411772n = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f411773o = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof um3)) {
            return false;
        }
        um3 um3Var = (um3) fVar;
        return oy0.f.a(Long.valueOf(this.f411765d), Long.valueOf(um3Var.f411765d)) && oy0.f.a(Long.valueOf(this.f411766e), Long.valueOf(um3Var.f411766e)) && oy0.f.a(this.f411767f, um3Var.f411767f) && oy0.f.a(Integer.valueOf(this.f411768g), Integer.valueOf(um3Var.f411768g)) && oy0.f.a(this.f411769h, um3Var.f411769h) && oy0.f.a(Integer.valueOf(this.f411770i), Integer.valueOf(um3Var.f411770i)) && oy0.f.a(Integer.valueOf(this.f411771m), Integer.valueOf(um3Var.f411771m)) && oy0.f.a(Long.valueOf(this.f411772n), Long.valueOf(um3Var.f411772n)) && oy0.f.a(Boolean.valueOf(this.f411773o), Boolean.valueOf(um3Var.f411773o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411769h;
        LinkedList linkedList2 = this.f411767f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f411765d);
            aVar.h(2, this.f411766e);
            aVar.g(3, 8, linkedList2);
            aVar.e(4, this.f411768g);
            aVar.g(5, 8, linkedList);
            aVar.e(6, this.f411770i);
            aVar.e(7, this.f411771m);
            aVar.h(8, this.f411772n);
            aVar.a(9, this.f411773o);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f411765d) + 0 + gl5.a.h(2, this.f411766e) + gl5.a.g(3, 8, linkedList2) + gl5.a.e(4, this.f411768g) + gl5.a.g(5, 8, linkedList) + gl5.a.e(6, this.f411770i) + gl5.a.e(7, this.f411771m) + gl5.a.h(8, this.f411772n) + gl5.a.a(9, this.f411773o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        um3 um3Var = (um3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                um3Var.f411765d = aVar3.i(iIntValue);
                return 0;
            case 2:
                um3Var.f411766e = aVar3.i(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ks4 ks4Var = new ks4();
                    if (bArr2 != null && bArr2.length > 0) {
                        ks4Var.parseFrom(bArr2);
                    }
                    um3Var.f411767f.add(ks4Var);
                }
                return 0;
            case 4:
                um3Var.f411768g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    es4 es4Var = new es4();
                    if (bArr3 != null && bArr3.length > 0) {
                        es4Var.parseFrom(bArr3);
                    }
                    um3Var.f411769h.add(es4Var);
                }
                return 0;
            case 6:
                um3Var.f411770i = aVar3.g(iIntValue);
                return 0;
            case 7:
                um3Var.f411771m = aVar3.g(iIntValue);
                return 0;
            case 8:
                um3Var.f411772n = aVar3.i(iIntValue);
                return 0;
            case 9:
                um3Var.f411773o = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
