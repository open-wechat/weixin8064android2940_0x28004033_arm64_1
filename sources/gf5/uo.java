package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class uo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245099d;

    /* renamed from: e, reason: collision with root package name */
    public int f245100e;

    /* renamed from: f, reason: collision with root package name */
    public String f245101f;

    /* renamed from: g, reason: collision with root package name */
    public String f245102g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f245103h;

    /* renamed from: i, reason: collision with root package name */
    public String f245104i;

    /* renamed from: m, reason: collision with root package name */
    public ca f245105m;

    /* renamed from: n, reason: collision with root package name */
    public long f245106n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f245107o = new boolean[9];

    static {
        new uo();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public uo parseFrom(byte[] bArr) {
        return (uo) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uo)) {
            return false;
        }
        uo uoVar = (uo) fVar;
        return oy0.f.a(this.f245099d, uoVar.f245099d) && oy0.f.a(Integer.valueOf(this.f245100e), Integer.valueOf(uoVar.f245100e)) && oy0.f.a(this.f245101f, uoVar.f245101f) && oy0.f.a(this.f245102g, uoVar.f245102g) && oy0.f.a(this.f245103h, uoVar.f245103h) && oy0.f.a(this.f245104i, uoVar.f245104i) && oy0.f.a(this.f245105m, uoVar.f245105m) && oy0.f.a(Long.valueOf(this.f245106n), Long.valueOf(uoVar.f245106n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f245107o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245099d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245100e);
            }
            String str2 = this.f245101f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f245102g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f245103h;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            String str4 = this.f245104i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            ca caVar = this.f245105m;
            if (caVar != null && zArr[7]) {
                aVar.i(7, caVar.computeSize());
                this.f245105m.writeFields(aVar);
            }
            if (zArr[8]) {
                aVar.h(8, this.f245106n);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f245099d;
            if (str5 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str5);
            }
            if (zArr[2]) {
                i17 += gl5.a.e(2, this.f245100e);
            }
            String str6 = this.f245101f;
            if (str6 != null && zArr[3]) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f245102g;
            if (str7 != null && zArr[4]) {
                i17 += gl5.a.j(4, str7);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f245103h;
            if (gVar2 != null && zArr[5]) {
                i17 += gl5.a.b(5, gVar2);
            }
            String str8 = this.f245104i;
            if (str8 != null && zArr[6]) {
                i17 += gl5.a.j(6, str8);
            }
            ca caVar2 = this.f245105m;
            if (caVar2 != null && zArr[7]) {
                i17 += gl5.a.i(7, caVar2.computeSize());
            }
            return zArr[8] ? i17 + gl5.a.h(8, this.f245106n) : i17;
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
                this.f245099d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245100e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245101f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245102g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245103h = aVar3.d(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245104i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    ca caVar3 = new ca();
                    if (bArr != null && bArr.length > 0) {
                        caVar3.parseFrom(bArr);
                    }
                    this.f245105m = caVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f245106n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
