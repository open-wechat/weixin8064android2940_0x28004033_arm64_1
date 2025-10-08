package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class at extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public f9 f238379d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f238380e;

    /* renamed from: f */
    public String f238381f;

    /* renamed from: g */
    public String f238382g;

    /* renamed from: h */
    public int f238383h;

    /* renamed from: i */
    public int f238384i;

    /* renamed from: m */
    public final boolean[] f238385m = new boolean[7];

    static {
        new at();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public at parseFrom(byte[] bArr) {
        return (at) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof at)) {
            return false;
        }
        at atVar = (at) fVar;
        return oy0.f.a(this.f238379d, atVar.f238379d) && oy0.f.a(this.f238380e, atVar.f238380e) && oy0.f.a(this.f238381f, atVar.f238381f) && oy0.f.a(this.f238382g, atVar.f238382g) && oy0.f.a(Integer.valueOf(this.f238383h), Integer.valueOf(atVar.f238383h)) && oy0.f.a(Integer.valueOf(this.f238384i), Integer.valueOf(atVar.f238384i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new at();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f238385m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f9 f9Var = this.f238379d;
            if (f9Var != null && zArr[1]) {
                aVar.i(1, f9Var.computeSize());
                this.f238379d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f238380e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            String str = this.f238381f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f238382g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f238383h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f238384i);
            }
            return 0;
        }
        if (i16 == 1) {
            f9 f9Var2 = this.f238379d;
            if (f9Var2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, f9Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238380e;
            if (gVar2 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar2);
            }
            String str3 = this.f238381f;
            if (str3 != null && zArr[3]) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f238382g;
            if (str4 != null && zArr[4]) {
                iE += gl5.a.j(4, str4);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f238383h);
            }
            return zArr[6] ? iE + gl5.a.e(6, this.f238384i) : iE;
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f9 f9Var3 = new f9();
                    if (bArr != null && bArr.length > 0) {
                        f9Var3.parseFrom(bArr);
                    }
                    this.f238379d = f9Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f238380e = aVar3.d(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238381f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238382g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238383h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238384i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
