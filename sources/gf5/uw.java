package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class uw extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f245134d;

    /* renamed from: e */
    public int f245135e;

    /* renamed from: f */
    public tw f245136f;

    /* renamed from: g */
    public sw f245137g;

    /* renamed from: h */
    public int f245138h;

    /* renamed from: i */
    public rw f245139i;

    /* renamed from: m */
    public com.tencent.mm.protobuf.g f245140m;

    /* renamed from: n */
    public final boolean[] f245141n = new boolean[10];

    static {
        new uw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public uw parseFrom(byte[] bArr) {
        return (uw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uw)) {
            return false;
        }
        uw uwVar = (uw) fVar;
        return oy0.f.a(this.f245134d, uwVar.f245134d) && oy0.f.a(Integer.valueOf(this.f245135e), Integer.valueOf(uwVar.f245135e)) && oy0.f.a(this.f245136f, uwVar.f245136f) && oy0.f.a(this.f245137g, uwVar.f245137g) && oy0.f.a(Integer.valueOf(this.f245138h), Integer.valueOf(uwVar.f245138h)) && oy0.f.a(this.f245139i, uwVar.f245139i) && oy0.f.a(this.f245140m, uwVar.f245140m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f245141n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245134d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245135e);
            }
            tw twVar = this.f245136f;
            if (twVar != null && zArr[5]) {
                aVar.i(5, twVar.computeSize());
                this.f245136f.writeFields(aVar);
            }
            sw swVar = this.f245137g;
            if (swVar != null && zArr[6]) {
                aVar.i(6, swVar.computeSize());
                this.f245137g.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245138h);
            }
            rw rwVar = this.f245139i;
            if (rwVar != null && zArr[8]) {
                aVar.i(8, rwVar.computeSize());
                this.f245139i.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f245140m;
            if (gVar != null && zArr[9]) {
                aVar.b(9, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f245134d;
            if (str2 != null && zArr[2]) {
                i17 = 0 + gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                i17 += gl5.a.e(3, this.f245135e);
            }
            tw twVar2 = this.f245136f;
            if (twVar2 != null && zArr[5]) {
                i17 += gl5.a.i(5, twVar2.computeSize());
            }
            sw swVar2 = this.f245137g;
            if (swVar2 != null && zArr[6]) {
                i17 += gl5.a.i(6, swVar2.computeSize());
            }
            if (zArr[7]) {
                i17 += gl5.a.e(7, this.f245138h);
            }
            rw rwVar2 = this.f245139i;
            if (rwVar2 != null && zArr[8]) {
                i17 += gl5.a.i(8, rwVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f245140m;
            return (gVar2 == null || !zArr[9]) ? i17 : i17 + gl5.a.b(9, gVar2);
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
            case 2:
                this.f245134d = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245135e = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
            default:
                return -1;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    tw twVar3 = new tw();
                    if (bArr != null && bArr.length > 0) {
                        twVar3.parseFrom(bArr);
                    }
                    this.f245136f = twVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    sw swVar3 = new sw();
                    if (bArr2 != null && bArr2.length > 0) {
                        swVar3.parseFrom(bArr2);
                    }
                    this.f245137g = swVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f245138h = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    rw rwVar3 = new rw();
                    if (bArr3 != null && bArr3.length > 0) {
                        rwVar3.parseFrom(bArr3);
                    }
                    this.f245139i = rwVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f245140m = aVar3.d(iIntValue);
                zArr[9] = true;
                return 0;
        }
    }
}
