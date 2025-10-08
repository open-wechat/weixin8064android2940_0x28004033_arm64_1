package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jl5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f402520d;

    /* renamed from: e, reason: collision with root package name */
    public lc0 f402521e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f402522f;

    /* renamed from: g, reason: collision with root package name */
    public int f402523g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f402524h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f402525i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jl5)) {
            return false;
        }
        jl5 jl5Var = (jl5) fVar;
        return oy0.f.a(this.f402520d, jl5Var.f402520d) && oy0.f.a(this.f402521e, jl5Var.f402521e) && oy0.f.a(this.f402522f, jl5Var.f402522f) && oy0.f.a(Integer.valueOf(this.f402523g), Integer.valueOf(jl5Var.f402523g)) && oy0.f.a(this.f402524h, jl5Var.f402524h) && oy0.f.a(this.f402525i, jl5Var.f402525i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nh5 nh5Var = this.f402520d;
            if (nh5Var != null) {
                aVar.i(1, nh5Var.computeSize());
                this.f402520d.writeFields(aVar);
            }
            lc0 lc0Var = this.f402521e;
            if (lc0Var != null) {
                aVar.i(2, lc0Var.computeSize());
                this.f402521e.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f402522f;
            if (nh5Var2 != null) {
                aVar.i(3, nh5Var2.computeSize());
                this.f402522f.writeFields(aVar);
            }
            aVar.e(4, this.f402523g);
            nh5 nh5Var3 = this.f402524h;
            if (nh5Var3 != null) {
                aVar.i(5, nh5Var3.computeSize());
                this.f402524h.writeFields(aVar);
            }
            nh5 nh5Var4 = this.f402525i;
            if (nh5Var4 != null) {
                aVar.i(6, nh5Var4.computeSize());
                this.f402525i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            nh5 nh5Var5 = this.f402520d;
            int i17 = nh5Var5 != null ? 0 + gl5.a.i(1, nh5Var5.computeSize()) : 0;
            lc0 lc0Var2 = this.f402521e;
            if (lc0Var2 != null) {
                i17 += gl5.a.i(2, lc0Var2.computeSize());
            }
            nh5 nh5Var6 = this.f402522f;
            if (nh5Var6 != null) {
                i17 += gl5.a.i(3, nh5Var6.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f402523g);
            nh5 nh5Var7 = this.f402524h;
            if (nh5Var7 != null) {
                iE += gl5.a.i(5, nh5Var7.computeSize());
            }
            nh5 nh5Var8 = this.f402525i;
            return nh5Var8 != null ? iE + gl5.a.i(6, nh5Var8.computeSize()) : iE;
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
        jl5 jl5Var = (jl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    nh5 nh5Var9 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var9.b(bArr);
                    }
                    jl5Var.f402520d = nh5Var9;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    lc0 lc0Var3 = new lc0();
                    if (bArr2 != null && bArr2.length > 0) {
                        lc0Var3.parseFrom(bArr2);
                    }
                    jl5Var.f402521e = lc0Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var10 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var10.b(bArr3);
                    }
                    jl5Var.f402522f = nh5Var10;
                }
                return 0;
            case 4:
                jl5Var.f402523g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var11 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var11.b(bArr4);
                    }
                    jl5Var.f402524h = nh5Var11;
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var12 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var12.b(bArr5);
                    }
                    jl5Var.f402525i = nh5Var12;
                }
                return 0;
            default:
                return -1;
        }
    }
}
