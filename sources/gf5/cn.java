package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public il f239026d;

    /* renamed from: e, reason: collision with root package name */
    public int f239027e;

    /* renamed from: f, reason: collision with root package name */
    public int f239028f;

    /* renamed from: g, reason: collision with root package name */
    public int f239029g;

    /* renamed from: h, reason: collision with root package name */
    public jl f239030h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f239031i = new boolean[6];

    static {
        new cn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cn parseFrom(byte[] bArr) {
        return (cn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cn)) {
            return false;
        }
        cn cnVar = (cn) fVar;
        return oy0.f.a(this.f239026d, cnVar.f239026d) && oy0.f.a(Integer.valueOf(this.f239027e), Integer.valueOf(cnVar.f239027e)) && oy0.f.a(Integer.valueOf(this.f239028f), Integer.valueOf(cnVar.f239028f)) && oy0.f.a(Integer.valueOf(this.f239029g), Integer.valueOf(cnVar.f239029g)) && oy0.f.a(this.f239030h, cnVar.f239030h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f239031i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            il ilVar = this.f239026d;
            if (ilVar != null && zArr[1]) {
                aVar.i(1, ilVar.computeSize());
                this.f239026d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239027e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239028f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239029g);
            }
            jl jlVar = this.f239030h;
            if (jlVar != null && zArr[5]) {
                aVar.i(5, jlVar.computeSize());
                this.f239030h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            il ilVar2 = this.f239026d;
            if (ilVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, ilVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239027e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239028f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f239029g);
            }
            jl jlVar2 = this.f239030h;
            return (jlVar2 == null || !zArr[5]) ? iE : iE + gl5.a.i(5, jlVar2.computeSize());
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
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                il ilVar3 = new il();
                if (bArr != null && bArr.length > 0) {
                    ilVar3.parseFrom(bArr);
                }
                this.f239026d = ilVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239027e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239028f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239029g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            jl jlVar3 = new jl();
            if (bArr2 != null && bArr2.length > 0) {
                jlVar3.parseFrom(bArr2);
            }
            this.f239030h = jlVar3;
        }
        zArr[5] = true;
        return 0;
    }
}
