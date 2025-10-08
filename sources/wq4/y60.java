package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class y60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public h84 f414945d;

    /* renamed from: e, reason: collision with root package name */
    public t95 f414946e;

    /* renamed from: f, reason: collision with root package name */
    public t95 f414947f;

    /* renamed from: g, reason: collision with root package name */
    public t95 f414948g;

    /* renamed from: h, reason: collision with root package name */
    public t95 f414949h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y60)) {
            return false;
        }
        y60 y60Var = (y60) fVar;
        return oy0.f.a(this.f414945d, y60Var.f414945d) && oy0.f.a(this.f414946e, y60Var.f414946e) && oy0.f.a(this.f414947f, y60Var.f414947f) && oy0.f.a(this.f414948g, y60Var.f414948g) && oy0.f.a(this.f414949h, y60Var.f414949h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h84 h84Var = this.f414945d;
            if (h84Var != null) {
                aVar.i(1, h84Var.computeSize());
                this.f414945d.writeFields(aVar);
            }
            t95 t95Var = this.f414946e;
            if (t95Var != null) {
                aVar.i(2, t95Var.computeSize());
                this.f414946e.writeFields(aVar);
            }
            t95 t95Var2 = this.f414947f;
            if (t95Var2 != null) {
                aVar.i(3, t95Var2.computeSize());
                this.f414947f.writeFields(aVar);
            }
            t95 t95Var3 = this.f414948g;
            if (t95Var3 != null) {
                aVar.i(4, t95Var3.computeSize());
                this.f414948g.writeFields(aVar);
            }
            t95 t95Var4 = this.f414949h;
            if (t95Var4 != null) {
                aVar.i(5, t95Var4.computeSize());
                this.f414949h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            h84 h84Var2 = this.f414945d;
            int i17 = h84Var2 != null ? 0 + gl5.a.i(1, h84Var2.computeSize()) : 0;
            t95 t95Var5 = this.f414946e;
            if (t95Var5 != null) {
                i17 += gl5.a.i(2, t95Var5.computeSize());
            }
            t95 t95Var6 = this.f414947f;
            if (t95Var6 != null) {
                i17 += gl5.a.i(3, t95Var6.computeSize());
            }
            t95 t95Var7 = this.f414948g;
            if (t95Var7 != null) {
                i17 += gl5.a.i(4, t95Var7.computeSize());
            }
            t95 t95Var8 = this.f414949h;
            return t95Var8 != null ? i17 + gl5.a.i(5, t95Var8.computeSize()) : i17;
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
        y60 y60Var = (y60) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                h84 h84Var3 = new h84();
                if (bArr != null && bArr.length > 0) {
                    h84Var3.parseFrom(bArr);
                }
                y60Var.f414945d = h84Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                t95 t95Var9 = new t95();
                if (bArr2 != null && bArr2.length > 0) {
                    t95Var9.parseFrom(bArr2);
                }
                y60Var.f414946e = t95Var9;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                t95 t95Var10 = new t95();
                if (bArr3 != null && bArr3.length > 0) {
                    t95Var10.parseFrom(bArr3);
                }
                y60Var.f414947f = t95Var10;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                t95 t95Var11 = new t95();
                if (bArr4 != null && bArr4.length > 0) {
                    t95Var11.parseFrom(bArr4);
                }
                y60Var.f414948g = t95Var11;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            t95 t95Var12 = new t95();
            if (bArr5 != null && bArr5.length > 0) {
                t95Var12.parseFrom(bArr5);
            }
            y60Var.f414949h = t95Var12;
        }
        return 0;
    }
}
