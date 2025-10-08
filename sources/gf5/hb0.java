package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240652d;

    /* renamed from: e, reason: collision with root package name */
    public n10 f240653e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240654f;

    /* renamed from: g, reason: collision with root package name */
    public xw f240655g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240656h = new boolean[5];

    static {
        new hb0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hb0 parseFrom(byte[] bArr) {
        return (hb0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hb0)) {
            return false;
        }
        hb0 hb0Var = (hb0) fVar;
        return oy0.f.a(Integer.valueOf(this.f240652d), Integer.valueOf(hb0Var.f240652d)) && oy0.f.a(this.f240653e, hb0Var.f240653e) && oy0.f.a(this.f240654f, hb0Var.f240654f) && oy0.f.a(this.f240655g, hb0Var.f240655g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240656h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240652d);
            }
            n10 n10Var = this.f240653e;
            if (n10Var != null && zArr[2]) {
                aVar.i(2, n10Var.computeSize());
                this.f240653e.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f240654f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            xw xwVar = this.f240655g;
            if (xwVar != null && zArr[4]) {
                aVar.i(4, xwVar.computeSize());
                this.f240655g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240652d) : 0;
            n10 n10Var2 = this.f240653e;
            if (n10Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, n10Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240654f;
            if (gVar2 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            xw xwVar2 = this.f240655g;
            return (xwVar2 == null || !zArr[4]) ? iE : iE + gl5.a.i(4, xwVar2.computeSize());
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
            this.f240652d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                n10 n10Var3 = new n10();
                if (bArr != null && bArr.length > 0) {
                    n10Var3.parseFrom(bArr);
                }
                this.f240653e = n10Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240654f = aVar3.d(iIntValue);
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
            xw xwVar3 = new xw();
            if (bArr2 != null && bArr2.length > 0) {
                xwVar3.parseFrom(bArr2);
            }
            this.f240655g = xwVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
