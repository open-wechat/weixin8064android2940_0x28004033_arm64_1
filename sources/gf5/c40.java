package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public wq4.kd f238792d;

    /* renamed from: e */
    public e40 f238793e;

    /* renamed from: f */
    public h40 f238794f;

    /* renamed from: g */
    public long f238795g;

    /* renamed from: h */
    public final boolean[] f238796h = new boolean[5];

    static {
        new c40();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c40)) {
            return false;
        }
        c40 c40Var = (c40) fVar;
        return oy0.f.a(this.f238792d, c40Var.f238792d) && oy0.f.a(this.f238793e, c40Var.f238793e) && oy0.f.a(this.f238794f, c40Var.f238794f) && oy0.f.a(Long.valueOf(this.f238795g), Long.valueOf(c40Var.f238795g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238796h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.f238792d;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.f238792d.writeFields(aVar);
            }
            e40 e40Var = this.f238793e;
            if (e40Var != null && zArr[2]) {
                aVar.i(2, e40Var.computeSize());
                this.f238793e.writeFields(aVar);
            }
            h40 h40Var = this.f238794f;
            if (h40Var != null && zArr[3]) {
                aVar.i(3, h40Var.computeSize());
                this.f238794f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.h(4, this.f238795g);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.f238792d;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            e40 e40Var2 = this.f238793e;
            if (e40Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, e40Var2.computeSize());
            }
            h40 h40Var2 = this.f238794f;
            if (h40Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, h40Var2.computeSize());
            }
            return zArr[4] ? i17 + gl5.a.h(4, this.f238795g) : i17;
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
                wq4.kd kdVar3 = new wq4.kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                this.f238792d = kdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                e40 e40Var3 = new e40();
                if (bArr2 != null && bArr2.length > 0) {
                    e40Var3.parseFrom(bArr2);
                }
                this.f238793e = e40Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            this.f238795g = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            h40 h40Var3 = new h40();
            if (bArr3 != null && bArr3.length > 0) {
                h40Var3.parseFrom(bArr3);
            }
            this.f238794f = h40Var3;
        }
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (c40) super.parseFrom(bArr);
    }
}
