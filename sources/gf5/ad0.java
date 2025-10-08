package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ad0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public yc0 f238285d;

    /* renamed from: e */
    public int f238286e;

    /* renamed from: f */
    public kb0 f238287f;

    /* renamed from: g */
    public mb0 f238288g;

    /* renamed from: h */
    public long f238289h;

    /* renamed from: i */
    public bc0 f238290i;

    /* renamed from: m */
    public pc0 f238291m;

    /* renamed from: n */
    public final boolean[] f238292n = new boolean[8];

    static {
        new ad0();
    }

    public kb0 b() {
        return this.f238292n[3] ? this.f238287f : new kb0();
    }

    public yc0 c() {
        return this.f238292n[1] ? this.f238285d : new yc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ad0)) {
            return false;
        }
        ad0 ad0Var = (ad0) fVar;
        return oy0.f.a(this.f238285d, ad0Var.f238285d) && oy0.f.a(Integer.valueOf(this.f238286e), Integer.valueOf(ad0Var.f238286e)) && oy0.f.a(this.f238287f, ad0Var.f238287f) && oy0.f.a(this.f238288g, ad0Var.f238288g) && oy0.f.a(Long.valueOf(this.f238289h), Long.valueOf(ad0Var.f238289h)) && oy0.f.a(this.f238290i, ad0Var.f238290i) && oy0.f.a(this.f238291m, ad0Var.f238291m);
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d */
    public ad0 parseFrom(byte[] bArr) {
        return (ad0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ad0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f238292n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yc0 yc0Var = this.f238285d;
            if (yc0Var != null && zArr[1]) {
                aVar.i(1, yc0Var.computeSize());
                this.f238285d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238286e);
            }
            kb0 kb0Var = this.f238287f;
            if (kb0Var != null && zArr[3]) {
                aVar.i(3, kb0Var.computeSize());
                this.f238287f.writeFields(aVar);
            }
            mb0 mb0Var = this.f238288g;
            if (mb0Var != null && zArr[4]) {
                aVar.i(4, mb0Var.computeSize());
                this.f238288g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.h(5, this.f238289h);
            }
            bc0 bc0Var = this.f238290i;
            if (bc0Var != null && zArr[6]) {
                aVar.e(6, bc0Var.f238585d);
            }
            pc0 pc0Var = this.f238291m;
            if (pc0Var != null && zArr[7]) {
                aVar.i(7, pc0Var.computeSize());
                this.f238291m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            yc0 yc0Var2 = this.f238285d;
            if (yc0Var2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, yc0Var2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f238286e);
            }
            kb0 kb0Var2 = this.f238287f;
            if (kb0Var2 != null && zArr[3]) {
                iE += gl5.a.i(3, kb0Var2.computeSize());
            }
            mb0 mb0Var2 = this.f238288g;
            if (mb0Var2 != null && zArr[4]) {
                iE += gl5.a.i(4, mb0Var2.computeSize());
            }
            if (zArr[5]) {
                iE += gl5.a.h(5, this.f238289h);
            }
            bc0 bc0Var2 = this.f238290i;
            if (bc0Var2 != null && zArr[6]) {
                iE += gl5.a.e(6, bc0Var2.f238585d);
            }
            pc0 pc0Var2 = this.f238291m;
            return (pc0Var2 == null || !zArr[7]) ? iE : iE + gl5.a.i(7, pc0Var2.computeSize());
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
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    yc0 yc0Var3 = new yc0();
                    if (bArr != null && bArr.length > 0) {
                        yc0Var3.parseFrom(bArr);
                    }
                    this.f238285d = yc0Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f238286e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    kb0 kb0Var3 = new kb0();
                    if (bArr2 != null && bArr2.length > 0) {
                        kb0Var3.parseFrom(bArr2);
                    }
                    this.f238287f = kb0Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    mb0 mb0Var3 = new mb0();
                    if (bArr3 != null && bArr3.length > 0) {
                        mb0Var3.parseFrom(bArr3);
                    }
                    this.f238288g = mb0Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f238289h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238290i = bc0.a(aVar3.g(iIntValue));
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    pc0 pc0Var3 = new pc0();
                    if (bArr4 != null && bArr4.length > 0) {
                        pc0Var3.parseFrom(bArr4);
                    }
                    this.f238291m = pc0Var3;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
