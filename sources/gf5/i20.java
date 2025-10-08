package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public l20 f240861d;

    /* renamed from: e, reason: collision with root package name */
    public m20 f240862e;

    /* renamed from: f, reason: collision with root package name */
    public fz f240863f;

    /* renamed from: g, reason: collision with root package name */
    public a20 f240864g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240865h = new boolean[5];

    static {
        new i20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i20 parseFrom(byte[] bArr) {
        return (i20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i20)) {
            return false;
        }
        i20 i20Var = (i20) fVar;
        return oy0.f.a(this.f240861d, i20Var.f240861d) && oy0.f.a(this.f240862e, i20Var.f240862e) && oy0.f.a(this.f240863f, i20Var.f240863f) && oy0.f.a(this.f240864g, i20Var.f240864g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240865h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            l20 l20Var = this.f240861d;
            if (l20Var != null && zArr[1]) {
                aVar.i(1, l20Var.computeSize());
                this.f240861d.writeFields(aVar);
            }
            m20 m20Var = this.f240862e;
            if (m20Var != null && zArr[2]) {
                aVar.i(2, m20Var.computeSize());
                this.f240862e.writeFields(aVar);
            }
            fz fzVar = this.f240863f;
            if (fzVar != null && zArr[3]) {
                aVar.i(3, fzVar.computeSize());
                this.f240863f.writeFields(aVar);
            }
            a20 a20Var = this.f240864g;
            if (a20Var != null && zArr[4]) {
                aVar.i(4, a20Var.computeSize());
                this.f240864g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            l20 l20Var2 = this.f240861d;
            if (l20Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, l20Var2.computeSize());
            }
            m20 m20Var2 = this.f240862e;
            if (m20Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, m20Var2.computeSize());
            }
            fz fzVar2 = this.f240863f;
            if (fzVar2 != null && zArr[3]) {
                i17 += gl5.a.i(3, fzVar2.computeSize());
            }
            a20 a20Var2 = this.f240864g;
            return (a20Var2 == null || !zArr[4]) ? i17 : i17 + gl5.a.i(4, a20Var2.computeSize());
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
                l20 l20Var3 = new l20();
                if (bArr != null && bArr.length > 0) {
                    l20Var3.parseFrom(bArr);
                }
                this.f240861d = l20Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                m20 m20Var3 = new m20();
                if (bArr2 != null && bArr2.length > 0) {
                    m20Var3.parseFrom(bArr2);
                }
                this.f240862e = m20Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                fz fzVar3 = new fz();
                if (bArr3 != null && bArr3.length > 0) {
                    fzVar3.parseFrom(bArr3);
                }
                this.f240863f = fzVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            a20 a20Var3 = new a20();
            if (bArr4 != null && bArr4.length > 0) {
                a20Var3.parseFrom(bArr4);
            }
            this.f240864g = a20Var3;
        }
        zArr[4] = true;
        return 0;
    }
}
