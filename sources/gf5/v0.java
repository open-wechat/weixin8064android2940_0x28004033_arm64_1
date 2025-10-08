package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v0 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public lu f245180e;

    /* renamed from: f, reason: collision with root package name */
    public t0 f245181f;

    /* renamed from: g, reason: collision with root package name */
    public t0 f245182g;

    /* renamed from: h, reason: collision with root package name */
    public u0 f245183h;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f245179d = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f245184i = new boolean[6];

    static {
        new v0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0 parseFrom(byte[] bArr) {
        return (v0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) fVar;
        return oy0.f.a(this.f245179d, v0Var.f245179d) && oy0.f.a(this.f245180e, v0Var.f245180e) && oy0.f.a(this.f245181f, v0Var.f245181f) && oy0.f.a(this.f245182g, v0Var.f245182g) && oy0.f.a(this.f245183h, v0Var.f245183h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245179d;
        boolean[] zArr = this.f245184i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            lu luVar = this.f245180e;
            if (luVar != null && zArr[2]) {
                aVar.i(2, luVar.computeSize());
                this.f245180e.writeFields(aVar);
            }
            t0 t0Var = this.f245181f;
            if (t0Var != null && zArr[3]) {
                aVar.i(3, t0Var.computeSize());
                this.f245181f.writeFields(aVar);
            }
            t0 t0Var2 = this.f245182g;
            if (t0Var2 != null && zArr[4]) {
                aVar.i(4, t0Var2.computeSize());
                this.f245182g.writeFields(aVar);
            }
            u0 u0Var = this.f245183h;
            if (u0Var != null && zArr[5]) {
                aVar.i(5, u0Var.computeSize());
                this.f245183h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            lu luVar2 = this.f245180e;
            if (luVar2 != null && zArr[2]) {
                iG += gl5.a.i(2, luVar2.computeSize());
            }
            t0 t0Var3 = this.f245181f;
            if (t0Var3 != null && zArr[3]) {
                iG += gl5.a.i(3, t0Var3.computeSize());
            }
            t0 t0Var4 = this.f245182g;
            if (t0Var4 != null && zArr[4]) {
                iG += gl5.a.i(4, t0Var4.computeSize());
            }
            u0 u0Var2 = this.f245183h;
            return (u0Var2 == null || !zArr[5]) ? iG : iG + gl5.a.i(5, u0Var2.computeSize());
        }
        if (i16 == 2) {
            linkedList.clear();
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
                hg hgVar = new hg();
                if (bArr != null && bArr.length > 0) {
                    hgVar.parseFrom(bArr);
                }
                linkedList.add(hgVar);
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                lu luVar3 = new lu();
                if (bArr2 != null && bArr2.length > 0) {
                    luVar3.parseFrom(bArr2);
                }
                this.f245180e = luVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                t0 t0Var5 = new t0();
                if (bArr3 != null && bArr3.length > 0) {
                    t0Var5.parseFrom(bArr3);
                }
                this.f245181f = t0Var5;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i26 = 0; i26 < size4; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                t0 t0Var6 = new t0();
                if (bArr4 != null && bArr4.length > 0) {
                    t0Var6.parseFrom(bArr4);
                }
                this.f245182g = t0Var6;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i27 = 0; i27 < size5; i27++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
            u0 u0Var3 = new u0();
            if (bArr5 != null && bArr5.length > 0) {
                u0Var3.parseFrom(bArr5);
            }
            this.f245183h = u0Var3;
        }
        zArr[5] = true;
        return 0;
    }
}
