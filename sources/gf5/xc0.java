package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class xc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public fz f246102d;

    /* renamed from: e, reason: collision with root package name */
    public jx f246103e;

    /* renamed from: f, reason: collision with root package name */
    public fz f246104f;

    /* renamed from: g, reason: collision with root package name */
    public int f246105g;

    /* renamed from: h, reason: collision with root package name */
    public int f246106h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f246107i = new boolean[6];

    static {
        new xc0();
    }

    public jx b() {
        return this.f246107i[2] ? this.f246103e : new jx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public xc0 parseFrom(byte[] bArr) {
        return (xc0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xc0)) {
            return false;
        }
        xc0 xc0Var = (xc0) fVar;
        return oy0.f.a(this.f246102d, xc0Var.f246102d) && oy0.f.a(this.f246103e, xc0Var.f246103e) && oy0.f.a(this.f246104f, xc0Var.f246104f) && oy0.f.a(Integer.valueOf(this.f246105g), Integer.valueOf(xc0Var.f246105g)) && oy0.f.a(Integer.valueOf(this.f246106h), Integer.valueOf(xc0Var.f246106h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f246107i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            fz fzVar = this.f246102d;
            if (fzVar != null && zArr[1]) {
                aVar.i(1, fzVar.computeSize());
                this.f246102d.writeFields(aVar);
            }
            jx jxVar = this.f246103e;
            if (jxVar != null && zArr[2]) {
                aVar.i(2, jxVar.computeSize());
                this.f246103e.writeFields(aVar);
            }
            fz fzVar2 = this.f246104f;
            if (fzVar2 != null && zArr[3]) {
                aVar.i(3, fzVar2.computeSize());
                this.f246104f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246105g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246106h);
            }
            return 0;
        }
        if (i16 == 1) {
            fz fzVar3 = this.f246102d;
            if (fzVar3 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, fzVar3.computeSize());
            }
            jx jxVar2 = this.f246103e;
            if (jxVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, jxVar2.computeSize());
            }
            fz fzVar4 = this.f246104f;
            if (fzVar4 != null && zArr[3]) {
                iE += gl5.a.i(3, fzVar4.computeSize());
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f246105g);
            }
            return zArr[5] ? iE + gl5.a.e(5, this.f246106h) : iE;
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
                fz fzVar5 = new fz();
                if (bArr != null && bArr.length > 0) {
                    fzVar5.parseFrom(bArr);
                }
                this.f246102d = fzVar5;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                jx jxVar3 = new jx();
                if (bArr2 != null && bArr2.length > 0) {
                    jxVar3.parseFrom(bArr2);
                }
                this.f246103e = jxVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f246105g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f246106h = aVar3.g(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            fz fzVar6 = new fz();
            if (bArr3 != null && bArr3.length > 0) {
                fzVar6.parseFrom(bArr3);
            }
            this.f246104f = fzVar6;
        }
        zArr[3] = true;
        return 0;
    }
}
