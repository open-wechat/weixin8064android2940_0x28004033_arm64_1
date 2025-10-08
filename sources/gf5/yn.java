package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f246423d;

    /* renamed from: e, reason: collision with root package name */
    public int f246424e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f246425f;

    /* renamed from: g, reason: collision with root package name */
    public int f246426g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f246427h;

    /* renamed from: i, reason: collision with root package name */
    public eo f246428i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f246429m = new boolean[7];

    static {
        new yn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn parseFrom(byte[] bArr) {
        return (yn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yn)) {
            return false;
        }
        yn ynVar = (yn) fVar;
        return oy0.f.a(Boolean.valueOf(this.f246423d), Boolean.valueOf(ynVar.f246423d)) && oy0.f.a(Integer.valueOf(this.f246424e), Integer.valueOf(ynVar.f246424e)) && oy0.f.a(Boolean.valueOf(this.f246425f), Boolean.valueOf(ynVar.f246425f)) && oy0.f.a(Integer.valueOf(this.f246426g), Integer.valueOf(ynVar.f246426g)) && oy0.f.a(this.f246427h, ynVar.f246427h) && oy0.f.a(this.f246428i, ynVar.f246428i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246429m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f246423d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246424e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f246425f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246426g);
            }
            com.tencent.mm.protobuf.g gVar = this.f246427h;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            eo eoVar = this.f246428i;
            if (eoVar != null && zArr[6]) {
                aVar.i(6, eoVar.computeSize());
                this.f246428i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f246423d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f246424e);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f246425f);
            }
            if (zArr[4]) {
                iA += gl5.a.e(4, this.f246426g);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f246427h;
            if (gVar2 != null && zArr[5]) {
                iA += gl5.a.b(5, gVar2);
            }
            eo eoVar2 = this.f246428i;
            return (eoVar2 == null || !zArr[6]) ? iA : iA + gl5.a.i(6, eoVar2.computeSize());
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
        switch (iIntValue) {
            case 1:
                this.f246423d = aVar3.c(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246424e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246425f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246426g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246427h = aVar3.d(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    eo eoVar3 = new eo();
                    if (bArr != null && bArr.length > 0) {
                        eoVar3.parseFrom(bArr);
                    }
                    this.f246428i = eoVar3;
                }
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
