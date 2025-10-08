package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class u extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final u f244811m = new u();

    /* renamed from: d, reason: collision with root package name */
    public y f244812d;

    /* renamed from: e, reason: collision with root package name */
    public z f244813e;

    /* renamed from: f, reason: collision with root package name */
    public x f244814f;

    /* renamed from: g, reason: collision with root package name */
    public q f244815g;

    /* renamed from: h, reason: collision with root package name */
    public g70 f244816h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244817i = new boolean[6];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u)) {
            return false;
        }
        u uVar = (u) fVar;
        return oy0.f.a(this.f244812d, uVar.f244812d) && oy0.f.a(this.f244813e, uVar.f244813e) && oy0.f.a(this.f244814f, uVar.f244814f) && oy0.f.a(this.f244815g, uVar.f244815g) && oy0.f.a(this.f244816h, uVar.f244816h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244817i;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            y yVar = this.f244812d;
            if (yVar != null && zArr[1]) {
                aVar.i(1, yVar.computeSize());
                this.f244812d.writeFields(aVar);
            }
            z zVar = this.f244813e;
            if (zVar != null && zArr[2]) {
                aVar.i(2, zVar.computeSize());
                this.f244813e.writeFields(aVar);
            }
            x xVar = this.f244814f;
            if (xVar != null && zArr[3]) {
                aVar.i(3, xVar.computeSize());
                this.f244814f.writeFields(aVar);
            }
            q qVar = this.f244815g;
            if (qVar != null && zArr[4]) {
                aVar.i(4, qVar.computeSize());
                this.f244815g.writeFields(aVar);
            }
            g70 g70Var = this.f244816h;
            if (g70Var != null && zArr[5]) {
                aVar.i(5, g70Var.computeSize());
                this.f244816h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            y yVar2 = this.f244812d;
            if (yVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, yVar2.computeSize());
            }
            z zVar2 = this.f244813e;
            if (zVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, zVar2.computeSize());
            }
            x xVar2 = this.f244814f;
            if (xVar2 != null && zArr[3]) {
                i17 += gl5.a.i(3, xVar2.computeSize());
            }
            q qVar2 = this.f244815g;
            if (qVar2 != null && zArr[4]) {
                i17 += gl5.a.i(4, qVar2.computeSize());
            }
            g70 g70Var2 = this.f244816h;
            return (g70Var2 == null || !zArr[5]) ? i17 : i17 + gl5.a.i(5, g70Var2.computeSize());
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
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                y yVar3 = new y();
                if (bArr != null && bArr.length > 0) {
                    yVar3.parseFrom(bArr);
                }
                this.f244812d = yVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                z zVar3 = new z();
                if (bArr2 != null && bArr2.length > 0) {
                    zVar3.parseFrom(bArr2);
                }
                this.f244813e = zVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                x xVar3 = new x();
                if (bArr3 != null && bArr3.length > 0) {
                    xVar3.parseFrom(bArr3);
                }
                this.f244814f = xVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                q qVar3 = new q();
                if (bArr4 != null && bArr4.length > 0) {
                    qVar3.parseFrom(bArr4);
                }
                this.f244815g = qVar3;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            g70 g70Var3 = new g70();
            if (bArr5 != null && bArr5.length > 0) {
                g70Var3.parseFrom(bArr5);
            }
            this.f244816h = g70Var3;
        }
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (u) super.parseFrom(bArr);
    }
}
