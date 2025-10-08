package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h20 extends com.tencent.mm.protobuf.f {

    /* renamed from: e */
    public f20 f240512e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f240513f;

    /* renamed from: g */
    public g20 f240514g;

    /* renamed from: h */
    public q20 f240515h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f240516i;

    /* renamed from: d */
    public final LinkedList f240511d = new LinkedList();

    /* renamed from: m */
    public final boolean[] f240517m = new boolean[7];

    static {
        new h20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public h20 parseFrom(byte[] bArr) {
        return (h20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h20)) {
            return false;
        }
        h20 h20Var = (h20) fVar;
        return oy0.f.a(this.f240511d, h20Var.f240511d) && oy0.f.a(this.f240512e, h20Var.f240512e) && oy0.f.a(this.f240513f, h20Var.f240513f) && oy0.f.a(this.f240514g, h20Var.f240514g) && oy0.f.a(this.f240515h, h20Var.f240515h) && oy0.f.a(this.f240516i, h20Var.f240516i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240511d;
        boolean[] zArr = this.f240517m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            f20 f20Var = this.f240512e;
            if (f20Var != null && zArr[2]) {
                aVar.i(2, f20Var.computeSize());
                this.f240512e.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f240513f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            g20 g20Var = this.f240514g;
            if (g20Var != null && zArr[4]) {
                aVar.i(4, g20Var.computeSize());
                this.f240514g.writeFields(aVar);
            }
            q20 q20Var = this.f240515h;
            if (q20Var != null && zArr[5]) {
                aVar.i(5, q20Var.computeSize());
                this.f240515h.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240516i;
            if (gVar2 != null && zArr[6]) {
                aVar.b(6, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            f20 f20Var2 = this.f240512e;
            if (f20Var2 != null && zArr[2]) {
                iG += gl5.a.i(2, f20Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar3 = this.f240513f;
            if (gVar3 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar3);
            }
            g20 g20Var2 = this.f240514g;
            if (g20Var2 != null && zArr[4]) {
                iG += gl5.a.i(4, g20Var2.computeSize());
            }
            q20 q20Var2 = this.f240515h;
            if (q20Var2 != null && zArr[5]) {
                iG += gl5.a.i(5, q20Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f240516i;
            return (gVar4 == null || !zArr[6]) ? iG : iG + gl5.a.b(6, gVar4);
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
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    d20 d20Var = new d20();
                    if (bArr != null && bArr.length > 0) {
                        d20Var.parseFrom(bArr);
                    }
                    linkedList.add(d20Var);
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    f20 f20Var3 = new f20();
                    if (bArr2 != null && bArr2.length > 0) {
                        f20Var3.parseFrom(bArr2);
                    }
                    this.f240512e = f20Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f240513f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    g20 g20Var3 = new g20();
                    if (bArr3 != null && bArr3.length > 0) {
                        g20Var3.parseFrom(bArr3);
                    }
                    this.f240514g = g20Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    q20 q20Var3 = new q20();
                    if (bArr4 != null && bArr4.length > 0) {
                        q20Var3.parseFrom(bArr4);
                    }
                    this.f240515h = q20Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f240516i = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
