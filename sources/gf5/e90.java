package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f239582d;

    /* renamed from: e, reason: collision with root package name */
    public String f239583e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f239584f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f239585g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239586h = new boolean[5];

    static {
        new e90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e90 parseFrom(byte[] bArr) {
        return (e90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e90)) {
            return false;
        }
        e90 e90Var = (e90) fVar;
        return oy0.f.a(Long.valueOf(this.f239582d), Long.valueOf(e90Var.f239582d)) && oy0.f.a(this.f239583e, e90Var.f239583e) && oy0.f.a(this.f239584f, e90Var.f239584f) && oy0.f.a(this.f239585g, e90Var.f239585g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239585g;
        LinkedList linkedList2 = this.f239584f;
        boolean[] zArr = this.f239586h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f239582d);
            }
            String str = this.f239583e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f239582d) : 0;
            String str2 = this.f239583e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            return iH + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList);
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
        if (iIntValue == 1) {
            this.f239582d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239583e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                g90 g90Var = new g90();
                if (bArr != null && bArr.length > 0) {
                    g90Var.parseFrom(bArr);
                }
                linkedList2.add(g90Var);
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            b90 b90Var = new b90();
            if (bArr2 != null && bArr2.length > 0) {
                b90Var.parseFrom(bArr2);
            }
            linkedList.add(b90Var);
        }
        zArr[4] = true;
        return 0;
    }
}
