package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x2 extends com.tencent.mm.protobuf.f {

    /* renamed from: g */
    public c3 f245979g;

    /* renamed from: h */
    public e3 f245980h;

    /* renamed from: d */
    public final LinkedList f245976d = new LinkedList();

    /* renamed from: e */
    public final LinkedList f245977e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f245978f = new LinkedList();

    /* renamed from: i */
    public final LinkedList f245981i = new LinkedList();

    /* renamed from: m */
    public final boolean[] f245982m = new boolean[7];

    static {
        new x2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public x2 parseFrom(byte[] bArr) {
        return (x2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x2)) {
            return false;
        }
        x2 x2Var = (x2) fVar;
        return oy0.f.a(this.f245976d, x2Var.f245976d) && oy0.f.a(this.f245977e, x2Var.f245977e) && oy0.f.a(this.f245978f, x2Var.f245978f) && oy0.f.a(this.f245979g, x2Var.f245979g) && oy0.f.a(this.f245980h, x2Var.f245980h) && oy0.f.a(this.f245981i, x2Var.f245981i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245981i;
        LinkedList linkedList2 = this.f245978f;
        LinkedList linkedList3 = this.f245977e;
        LinkedList linkedList4 = this.f245976d;
        boolean[] zArr = this.f245982m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList4);
            aVar.g(2, 8, linkedList3);
            aVar.g(3, 8, linkedList2);
            c3 c3Var = this.f245979g;
            if (c3Var != null && zArr[4]) {
                aVar.i(4, c3Var.computeSize());
                this.f245979g.writeFields(aVar);
            }
            e3 e3Var = this.f245980h;
            if (e3Var != null && zArr[5]) {
                aVar.i(5, e3Var.computeSize());
                this.f245980h.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList4) + 0 + gl5.a.g(2, 8, linkedList3) + gl5.a.g(3, 8, linkedList2);
            c3 c3Var2 = this.f245979g;
            if (c3Var2 != null && zArr[4]) {
                iG += gl5.a.i(4, c3Var2.computeSize());
            }
            e3 e3Var2 = this.f245980h;
            if (e3Var2 != null && zArr[5]) {
                iG += gl5.a.i(5, e3Var2.computeSize());
            }
            return iG + gl5.a.g(6, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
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
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    y2 y2Var = new y2();
                    if (bArr != null && bArr.length > 0) {
                        y2Var.parseFrom(bArr);
                    }
                    linkedList4.add(y2Var);
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    z2 z2Var = new z2();
                    if (bArr2 != null && bArr2.length > 0) {
                        z2Var.parseFrom(bArr2);
                    }
                    linkedList3.add(z2Var);
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    h3 h3Var = new h3();
                    if (bArr3 != null && bArr3.length > 0) {
                        h3Var.parseFrom(bArr3);
                    }
                    linkedList2.add(h3Var);
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    c3 c3Var3 = new c3();
                    if (bArr4 != null && bArr4.length > 0) {
                        c3Var3.parseFrom(bArr4);
                    }
                    this.f245979g = c3Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    e3 e3Var3 = new e3();
                    if (bArr5 != null && bArr5.length > 0) {
                        e3Var3.parseFrom(bArr5);
                    }
                    this.f245980h = e3Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    w2 w2Var = new w2();
                    if (bArr6 != null && bArr6.length > 0) {
                        w2Var.parseFrom(bArr6);
                    }
                    linkedList.add(w2Var);
                }
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
