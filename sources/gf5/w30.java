package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245716d;

    /* renamed from: e, reason: collision with root package name */
    public String f245717e;

    /* renamed from: f, reason: collision with root package name */
    public bb f245718f;

    /* renamed from: g, reason: collision with root package name */
    public l30 f245719g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245720h = new boolean[5];

    static {
        new w30();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w30)) {
            return false;
        }
        w30 w30Var = (w30) fVar;
        return oy0.f.a(Integer.valueOf(this.f245716d), Integer.valueOf(w30Var.f245716d)) && oy0.f.a(this.f245717e, w30Var.f245717e) && oy0.f.a(this.f245718f, w30Var.f245718f) && oy0.f.a(this.f245719g, w30Var.f245719g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245720h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245716d);
            }
            String str = this.f245717e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            bb bbVar = this.f245718f;
            if (bbVar != null && zArr[3]) {
                aVar.i(3, bbVar.computeSize());
                this.f245718f.writeFields(aVar);
            }
            l30 l30Var = this.f245719g;
            if (l30Var != null && zArr[4]) {
                aVar.i(4, l30Var.computeSize());
                this.f245719g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245716d) : 0;
            String str2 = this.f245717e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            bb bbVar2 = this.f245718f;
            if (bbVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, bbVar2.computeSize());
            }
            l30 l30Var2 = this.f245719g;
            return (l30Var2 == null || !zArr[4]) ? iE : iE + gl5.a.i(4, l30Var2.computeSize());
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
            this.f245716d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245717e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                bb bbVar3 = new bb();
                if (bArr != null && bArr.length > 0) {
                    bbVar3.parseFrom(bArr);
                }
                this.f245718f = bbVar3;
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
            l30 l30Var3 = new l30();
            if (bArr2 != null && bArr2.length > 0) {
                l30Var3.parseFrom(bArr2);
            }
            this.f245719g = l30Var3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (w30) super.parseFrom(bArr);
    }
}
