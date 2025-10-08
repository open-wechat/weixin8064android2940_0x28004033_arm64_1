package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243522d;

    /* renamed from: e, reason: collision with root package name */
    public z00 f243523e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f243524f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243525g = new boolean[4];

    static {
        new q10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q10 parseFrom(byte[] bArr) {
        return (q10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q10)) {
            return false;
        }
        q10 q10Var = (q10) fVar;
        return oy0.f.a(Integer.valueOf(this.f243522d), Integer.valueOf(q10Var.f243522d)) && oy0.f.a(this.f243523e, q10Var.f243523e) && oy0.f.a(this.f243524f, q10Var.f243524f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243524f;
        boolean[] zArr = this.f243525g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243522d);
            }
            z00 z00Var = this.f243523e;
            if (z00Var != null && zArr[2]) {
                aVar.i(2, z00Var.computeSize());
                this.f243523e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243522d) : 0;
            z00 z00Var2 = this.f243523e;
            if (z00Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, z00Var2.computeSize());
            }
            return iE + gl5.a.g(3, 8, linkedList);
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
            this.f243522d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                z00 z00Var3 = new z00();
                if (bArr != null && bArr.length > 0) {
                    z00Var3.parseFrom(bArr);
                }
                this.f243523e = z00Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            g10 g10Var = new g10();
            if (bArr2 != null && bArr2.length > 0) {
                g10Var.parseFrom(bArr2);
            }
            linkedList.add(g10Var);
        }
        zArr[3] = true;
        return 0;
    }
}
