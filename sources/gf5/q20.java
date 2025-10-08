package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f243531d;

    /* renamed from: e */
    public ay f243532e;

    /* renamed from: f */
    public int f243533f;

    /* renamed from: g */
    public boolean f243534g;

    /* renamed from: h */
    public final boolean[] f243535h = new boolean[5];

    static {
        new q20();
    }

    public ay b() {
        return this.f243535h[2] ? this.f243532e : new ay();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c */
    public q20 parseFrom(byte[] bArr) {
        return (q20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q20)) {
            return false;
        }
        q20 q20Var = (q20) fVar;
        return oy0.f.a(Integer.valueOf(this.f243531d), Integer.valueOf(q20Var.f243531d)) && oy0.f.a(this.f243532e, q20Var.f243532e) && oy0.f.a(Integer.valueOf(this.f243533f), Integer.valueOf(q20Var.f243533f)) && oy0.f.a(Boolean.valueOf(this.f243534g), Boolean.valueOf(q20Var.f243534g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243535h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243531d);
            }
            ay ayVar = this.f243532e;
            if (ayVar != null && zArr[2]) {
                aVar.i(2, ayVar.computeSize());
                this.f243532e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243533f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f243534g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243531d) : 0;
            ay ayVar2 = this.f243532e;
            if (ayVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, ayVar2.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f243533f);
            }
            return zArr[4] ? iE + gl5.a.a(4, this.f243534g) : iE;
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
            this.f243531d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f243533f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f243534g = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ay ayVar3 = new ay();
            if (bArr != null && bArr.length > 0) {
                ayVar3.parseFrom(bArr);
            }
            this.f243532e = ayVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
