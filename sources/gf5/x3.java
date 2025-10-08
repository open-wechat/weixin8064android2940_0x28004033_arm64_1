package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class x3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public pr f245990d;

    /* renamed from: e, reason: collision with root package name */
    public int f245991e;

    /* renamed from: f, reason: collision with root package name */
    public int f245992f;

    /* renamed from: g, reason: collision with root package name */
    public int f245993g;

    /* renamed from: h, reason: collision with root package name */
    public long f245994h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f245995i = new boolean[6];

    static {
        new x3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x3 parseFrom(byte[] bArr) {
        return (x3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x3)) {
            return false;
        }
        x3 x3Var = (x3) fVar;
        return oy0.f.a(this.f245990d, x3Var.f245990d) && oy0.f.a(Integer.valueOf(this.f245991e), Integer.valueOf(x3Var.f245991e)) && oy0.f.a(Integer.valueOf(this.f245992f), Integer.valueOf(x3Var.f245992f)) && oy0.f.a(Integer.valueOf(this.f245993g), Integer.valueOf(x3Var.f245993g)) && oy0.f.a(Long.valueOf(this.f245994h), Long.valueOf(x3Var.f245994h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f245995i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            pr prVar = this.f245990d;
            if (prVar != null && zArr[1]) {
                aVar.i(1, prVar.computeSize());
                this.f245990d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245991e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245992f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245993g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f245994h);
            }
            return 0;
        }
        if (i16 == 1) {
            pr prVar2 = this.f245990d;
            if (prVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, prVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f245991e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f245992f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f245993g);
            }
            return zArr[5] ? iE + gl5.a.h(5, this.f245994h) : iE;
        }
        if (i16 == 2) {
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                pr prVar3 = new pr();
                if (bArr != null && bArr.length > 0) {
                    prVar3.parseFrom(bArr);
                }
                this.f245990d = prVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245991e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245992f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f245993g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f245994h = aVar3.i(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
