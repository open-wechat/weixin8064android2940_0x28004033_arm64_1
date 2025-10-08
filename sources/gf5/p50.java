package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class p50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243263d;

    /* renamed from: e, reason: collision with root package name */
    public fk f243264e;

    /* renamed from: f, reason: collision with root package name */
    public String f243265f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243266g = new boolean[4];

    static {
        new p50();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p50 parseFrom(byte[] bArr) {
        return (p50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p50)) {
            return false;
        }
        p50 p50Var = (p50) fVar;
        return oy0.f.a(Integer.valueOf(this.f243263d), Integer.valueOf(p50Var.f243263d)) && oy0.f.a(this.f243264e, p50Var.f243264e) && oy0.f.a(this.f243265f, p50Var.f243265f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243266g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243263d);
            }
            fk fkVar = this.f243264e;
            if (fkVar != null && zArr[2]) {
                aVar.i(2, fkVar.computeSize());
                this.f243264e.writeFields(aVar);
            }
            String str = this.f243265f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243263d) : 0;
            fk fkVar2 = this.f243264e;
            if (fkVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, fkVar2.computeSize());
            }
            String str2 = this.f243265f;
            return (str2 == null || !zArr[3]) ? iE : iE + gl5.a.j(3, str2);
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
            this.f243263d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f243265f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            fk fkVar3 = new fk();
            if (bArr != null && bArr.length > 0) {
                fkVar3.parseFrom(bArr);
            }
            this.f243264e = fkVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
