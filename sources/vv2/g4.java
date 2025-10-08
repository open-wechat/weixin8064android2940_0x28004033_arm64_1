package vv2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class g4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public h4 f386419d;

    /* renamed from: e, reason: collision with root package name */
    public h4 f386420e;

    /* renamed from: f, reason: collision with root package name */
    public h4 f386421f;

    /* renamed from: g, reason: collision with root package name */
    public h4 f386422g;

    /* renamed from: h, reason: collision with root package name */
    public h4 f386423h;

    /* renamed from: i, reason: collision with root package name */
    public String f386424i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g4)) {
            return false;
        }
        g4 g4Var = (g4) fVar;
        return oy0.f.a(this.f386419d, g4Var.f386419d) && oy0.f.a(this.f386420e, g4Var.f386420e) && oy0.f.a(this.f386421f, g4Var.f386421f) && oy0.f.a(this.f386422g, g4Var.f386422g) && oy0.f.a(this.f386423h, g4Var.f386423h) && oy0.f.a(this.f386424i, g4Var.f386424i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h4 h4Var = this.f386419d;
            if (h4Var != null) {
                aVar.i(1, h4Var.computeSize());
                this.f386419d.writeFields(aVar);
            }
            h4 h4Var2 = this.f386420e;
            if (h4Var2 != null) {
                aVar.i(2, h4Var2.computeSize());
                this.f386420e.writeFields(aVar);
            }
            h4 h4Var3 = this.f386421f;
            if (h4Var3 != null) {
                aVar.i(3, h4Var3.computeSize());
                this.f386421f.writeFields(aVar);
            }
            h4 h4Var4 = this.f386422g;
            if (h4Var4 != null) {
                aVar.i(4, h4Var4.computeSize());
                this.f386422g.writeFields(aVar);
            }
            h4 h4Var5 = this.f386423h;
            if (h4Var5 != null) {
                aVar.i(6, h4Var5.computeSize());
                this.f386423h.writeFields(aVar);
            }
            String str = this.f386424i;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            h4 h4Var6 = this.f386419d;
            int i17 = h4Var6 != null ? 0 + gl5.a.i(1, h4Var6.computeSize()) : 0;
            h4 h4Var7 = this.f386420e;
            if (h4Var7 != null) {
                i17 += gl5.a.i(2, h4Var7.computeSize());
            }
            h4 h4Var8 = this.f386421f;
            if (h4Var8 != null) {
                i17 += gl5.a.i(3, h4Var8.computeSize());
            }
            h4 h4Var9 = this.f386422g;
            if (h4Var9 != null) {
                i17 += gl5.a.i(4, h4Var9.computeSize());
            }
            h4 h4Var10 = this.f386423h;
            if (h4Var10 != null) {
                i17 += gl5.a.i(6, h4Var10.computeSize());
            }
            String str2 = this.f386424i;
            return str2 != null ? i17 + gl5.a.j(5, str2) : i17;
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
        g4 g4Var = (g4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    h4 h4Var11 = new h4();
                    if (bArr != null && bArr.length > 0) {
                        h4Var11.parseFrom(bArr);
                    }
                    g4Var.f386419d = h4Var11;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    h4 h4Var12 = new h4();
                    if (bArr2 != null && bArr2.length > 0) {
                        h4Var12.parseFrom(bArr2);
                    }
                    g4Var.f386420e = h4Var12;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    h4 h4Var13 = new h4();
                    if (bArr3 != null && bArr3.length > 0) {
                        h4Var13.parseFrom(bArr3);
                    }
                    g4Var.f386421f = h4Var13;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    h4 h4Var14 = new h4();
                    if (bArr4 != null && bArr4.length > 0) {
                        h4Var14.parseFrom(bArr4);
                    }
                    g4Var.f386422g = h4Var14;
                }
                return 0;
            case 5:
                g4Var.f386424i = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    h4 h4Var15 = new h4();
                    if (bArr5 != null && bArr5.length > 0) {
                        h4Var15.parseFrom(bArr5);
                    }
                    g4Var.f386423h = h4Var15;
                }
                return 0;
            default:
                return -1;
        }
    }
}
