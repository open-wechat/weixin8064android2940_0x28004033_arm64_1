package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ze extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f246640d;

    /* renamed from: e */
    public hh f246641e;

    /* renamed from: f */
    public lg f246642f;

    /* renamed from: g */
    public xe f246643g;

    /* renamed from: h */
    public final boolean[] f246644h = new boolean[5];

    static {
        new ze();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ze parseFrom(byte[] bArr) {
        return (ze) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ze)) {
            return false;
        }
        ze zeVar = (ze) fVar;
        return oy0.f.a(Integer.valueOf(this.f246640d), Integer.valueOf(zeVar.f246640d)) && oy0.f.a(this.f246641e, zeVar.f246641e) && oy0.f.a(this.f246642f, zeVar.f246642f) && oy0.f.a(this.f246643g, zeVar.f246643g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ze();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246644h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246640d);
            }
            hh hhVar = this.f246641e;
            if (hhVar != null && zArr[2]) {
                aVar.i(2, hhVar.computeSize());
                this.f246641e.writeFields(aVar);
            }
            lg lgVar = this.f246642f;
            if (lgVar != null && zArr[3]) {
                aVar.i(3, lgVar.computeSize());
                this.f246642f.writeFields(aVar);
            }
            xe xeVar = this.f246643g;
            if (xeVar != null && zArr[4]) {
                aVar.i(4, xeVar.computeSize());
                this.f246643g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246640d) : 0;
            hh hhVar2 = this.f246641e;
            if (hhVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, hhVar2.computeSize());
            }
            lg lgVar2 = this.f246642f;
            if (lgVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, lgVar2.computeSize());
            }
            xe xeVar2 = this.f246643g;
            return (xeVar2 == null || !zArr[4]) ? iE : iE + gl5.a.i(4, xeVar2.computeSize());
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
            this.f246640d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                hh hhVar3 = new hh();
                if (bArr != null && bArr.length > 0) {
                    hhVar3.parseFrom(bArr);
                }
                this.f246641e = hhVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                lg lgVar3 = new lg();
                if (bArr2 != null && bArr2.length > 0) {
                    lgVar3.parseFrom(bArr2);
                }
                this.f246642f = lgVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            xe xeVar3 = new xe();
            if (bArr3 != null && bArr3.length > 0) {
                xeVar3.parseFrom(bArr3);
            }
            this.f246643g = xeVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
