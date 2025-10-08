package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class yc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: n */
    public static final yc0 f246367n = new yc0();

    /* renamed from: d */
    public int f246368d;

    /* renamed from: e */
    public kb0 f246369e;

    /* renamed from: f */
    public cb0 f246370f;

    /* renamed from: i */
    public int f246373i;

    /* renamed from: g */
    public final LinkedList f246371g = new LinkedList();

    /* renamed from: h */
    public final LinkedList f246372h = new LinkedList();

    /* renamed from: m */
    public final boolean[] f246374m = new boolean[7];

    public cb0 b() {
        return this.f246374m[3] ? this.f246370f : new cb0();
    }

    public kb0 c() {
        return this.f246374m[2] ? this.f246369e : new kb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yc0)) {
            return false;
        }
        yc0 yc0Var = (yc0) fVar;
        return oy0.f.a(Integer.valueOf(this.f246368d), Integer.valueOf(yc0Var.f246368d)) && oy0.f.a(this.f246369e, yc0Var.f246369e) && oy0.f.a(this.f246370f, yc0Var.f246370f) && oy0.f.a(this.f246371g, yc0Var.f246371g) && oy0.f.a(this.f246372h, yc0Var.f246372h) && oy0.f.a(Integer.valueOf(this.f246373i), Integer.valueOf(yc0Var.f246373i));
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d */
    public yc0 parseFrom(byte[] bArr) {
        return (yc0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246372h;
        LinkedList linkedList2 = this.f246371g;
        boolean[] zArr = this.f246374m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246368d);
            }
            kb0 kb0Var = this.f246369e;
            if (kb0Var != null && zArr[2]) {
                aVar.i(2, kb0Var.computeSize());
                this.f246369e.writeFields(aVar);
            }
            cb0 cb0Var = this.f246370f;
            if (cb0Var != null && zArr[3]) {
                aVar.i(3, cb0Var.computeSize());
                this.f246370f.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 1, linkedList);
            if (zArr[6]) {
                aVar.e(6, this.f246373i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246368d) : 0;
            kb0 kb0Var2 = this.f246369e;
            if (kb0Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, kb0Var2.computeSize());
            }
            cb0 cb0Var2 = this.f246370f;
            if (cb0Var2 != null && zArr[3]) {
                iE += gl5.a.i(3, cb0Var2.computeSize());
            }
            int iG = iE + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 1, linkedList);
            return zArr[6] ? iG + gl5.a.e(6, this.f246373i) : iG;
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
        switch (iIntValue) {
            case 1:
                this.f246368d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kb0 kb0Var3 = new kb0();
                    if (bArr != null && bArr.length > 0) {
                        kb0Var3.parseFrom(bArr);
                    }
                    this.f246369e = kb0Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    cb0 cb0Var3 = new cb0();
                    if (bArr2 != null && bArr2.length > 0) {
                        cb0Var3.parseFrom(bArr2);
                    }
                    this.f246370f = cb0Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    kb0 kb0Var4 = new kb0();
                    if (bArr3 != null && bArr3.length > 0) {
                        kb0Var4.parseFrom(bArr3);
                    }
                    linkedList2.add(kb0Var4);
                }
                zArr[4] = true;
                return 0;
            case 5:
                linkedList.add(aVar3.k(iIntValue));
                zArr[5] = true;
                return 0;
            case 6:
                this.f246373i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
