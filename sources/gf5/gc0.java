package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class gc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public yc0 f240303d;

    /* renamed from: e, reason: collision with root package name */
    public int f240304e;

    /* renamed from: f, reason: collision with root package name */
    public kb0 f240305f;

    /* renamed from: g, reason: collision with root package name */
    public bc0 f240306g;

    /* renamed from: h, reason: collision with root package name */
    public ic0 f240307h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f240308i = new boolean[7];

    /* renamed from: q2, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240309q2;

    static {
        new gc0();
    }

    public kb0 b() {
        return this.f240308i[3] ? this.f240305f : new kb0();
    }

    public yc0 c() {
        return this.f240308i[1] ? this.f240303d : new yc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gc0)) {
            return false;
        }
        gc0 gc0Var = (gc0) fVar;
        return oy0.f.a(this.f240303d, gc0Var.f240303d) && oy0.f.a(Integer.valueOf(this.f240304e), Integer.valueOf(gc0Var.f240304e)) && oy0.f.a(this.f240305f, gc0Var.f240305f) && oy0.f.a(this.f240306g, gc0Var.f240306g) && oy0.f.a(this.f240307h, gc0Var.f240307h) && oy0.f.a(this.f240309q2, gc0Var.f240309q2);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f240308i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yc0 yc0Var = this.f240303d;
            if (yc0Var != null && zArr[1]) {
                aVar.i(1, yc0Var.computeSize());
                this.f240303d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240304e);
            }
            kb0 kb0Var = this.f240305f;
            if (kb0Var != null && zArr[3]) {
                aVar.i(3, kb0Var.computeSize());
                this.f240305f.writeFields(aVar);
            }
            bc0 bc0Var = this.f240306g;
            if (bc0Var != null && zArr[4]) {
                aVar.e(4, bc0Var.f238585d);
            }
            ic0 ic0Var = this.f240307h;
            if (ic0Var != null && zArr[5]) {
                aVar.e(5, ic0Var.f240976d);
            }
            com.tencent.mm.protobuf.g gVar = this.f240309q2;
            if (gVar != null && zArr[6]) {
                aVar.b(6, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            yc0 yc0Var2 = this.f240303d;
            if (yc0Var2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, yc0Var2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f240304e);
            }
            kb0 kb0Var2 = this.f240305f;
            if (kb0Var2 != null && zArr[3]) {
                iE += gl5.a.i(3, kb0Var2.computeSize());
            }
            bc0 bc0Var2 = this.f240306g;
            if (bc0Var2 != null && zArr[4]) {
                iE += gl5.a.e(4, bc0Var2.f238585d);
            }
            ic0 ic0Var2 = this.f240307h;
            if (ic0Var2 != null && zArr[5]) {
                iE += gl5.a.e(5, ic0Var2.f240976d);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240309q2;
            return (gVar2 == null || !zArr[6]) ? iE : iE + gl5.a.b(6, gVar2);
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
                    this.f240303d = yc0Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f240304e = aVar3.g(iIntValue);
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
                    this.f240305f = kb0Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f240306g = bc0.a(aVar3.g(iIntValue));
                zArr[4] = true;
                return 0;
            case 5:
                this.f240307h = ic0.a(aVar3.g(iIntValue));
                zArr[5] = true;
                return 0;
            case 6:
                this.f240309q2 = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (gc0) super.parseFrom(bArr);
    }
}
