package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bl extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f238641d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f238642e;

    /* renamed from: f */
    public f9 f238643f;

    /* renamed from: g */
    public long f238644g;

    /* renamed from: h */
    public String f238645h;

    /* renamed from: i */
    public String f238646i;

    /* renamed from: m */
    public final boolean[] f238647m = new boolean[7];

    static {
        new bl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public bl parseFrom(byte[] bArr) {
        return (bl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bl)) {
            return false;
        }
        bl blVar = (bl) fVar;
        return oy0.f.a(Long.valueOf(this.f238641d), Long.valueOf(blVar.f238641d)) && oy0.f.a(this.f238642e, blVar.f238642e) && oy0.f.a(this.f238643f, blVar.f238643f) && oy0.f.a(Long.valueOf(this.f238644g), Long.valueOf(blVar.f238644g)) && oy0.f.a(this.f238645h, blVar.f238645h) && oy0.f.a(this.f238646i, blVar.f238646i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238647m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238641d);
            }
            com.tencent.mm.protobuf.g gVar = this.f238642e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            f9 f9Var = this.f238643f;
            if (f9Var != null && zArr[3]) {
                aVar.i(3, f9Var.computeSize());
                this.f238643f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.h(4, this.f238644g);
            }
            String str = this.f238645h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            String str2 = this.f238646i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f238641d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f238642e;
            if (gVar2 != null && zArr[2]) {
                iH += gl5.a.b(2, gVar2);
            }
            f9 f9Var2 = this.f238643f;
            if (f9Var2 != null && zArr[3]) {
                iH += gl5.a.i(3, f9Var2.computeSize());
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f238644g);
            }
            String str3 = this.f238645h;
            if (str3 != null && zArr[5]) {
                iH += gl5.a.j(5, str3);
            }
            String str4 = this.f238646i;
            return (str4 == null || !zArr[6]) ? iH : iH + gl5.a.j(6, str4);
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
                this.f238641d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238642e = aVar3.d(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f9 f9Var3 = new f9();
                    if (bArr != null && bArr.length > 0) {
                        f9Var3.parseFrom(bArr);
                    }
                    this.f238643f = f9Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f238644g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238645h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238646i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
