package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244711d;

    /* renamed from: f, reason: collision with root package name */
    public String f244713f;

    /* renamed from: g, reason: collision with root package name */
    public int f244714g;

    /* renamed from: h, reason: collision with root package name */
    public long f244715h;

    /* renamed from: i, reason: collision with root package name */
    public int f244716i;

    /* renamed from: m, reason: collision with root package name */
    public String f244717m;

    /* renamed from: n, reason: collision with root package name */
    public String f244718n;

    /* renamed from: o, reason: collision with root package name */
    public d70 f244719o;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f244712e = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f244720p = new boolean[10];

    static {
        new tj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tj parseFrom(byte[] bArr) {
        return (tj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tj)) {
            return false;
        }
        tj tjVar = (tj) fVar;
        return oy0.f.a(this.f244711d, tjVar.f244711d) && oy0.f.a(this.f244712e, tjVar.f244712e) && oy0.f.a(this.f244713f, tjVar.f244713f) && oy0.f.a(Integer.valueOf(this.f244714g), Integer.valueOf(tjVar.f244714g)) && oy0.f.a(Long.valueOf(this.f244715h), Long.valueOf(tjVar.f244715h)) && oy0.f.a(Integer.valueOf(this.f244716i), Integer.valueOf(tjVar.f244716i)) && oy0.f.a(this.f244717m, tjVar.f244717m) && oy0.f.a(this.f244718n, tjVar.f244718n) && oy0.f.a(this.f244719o, tjVar.f244719o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244712e;
        int iJ = 0;
        boolean[] zArr = this.f244720p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244711d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f244713f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f244714g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f244715h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244716i);
            }
            String str3 = this.f244717m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            String str4 = this.f244718n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            d70 d70Var = this.f244719o;
            if (d70Var != null && zArr[9]) {
                aVar.i(9, d70Var.computeSize());
                this.f244719o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f244711d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            String str6 = this.f244713f;
            if (str6 != null && zArr[3]) {
                iG += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f244714g);
            }
            if (zArr[5]) {
                iG += gl5.a.h(5, this.f244715h);
            }
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f244716i);
            }
            String str7 = this.f244717m;
            if (str7 != null && zArr[7]) {
                iG += gl5.a.j(7, str7);
            }
            String str8 = this.f244718n;
            if (str8 != null && zArr[8]) {
                iG += gl5.a.j(8, str8);
            }
            d70 d70Var2 = this.f244719o;
            return (d70Var2 == null || !zArr[9]) ? iG : iG + gl5.a.i(9, d70Var2.computeSize());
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
                this.f244711d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sl slVar = new sl();
                    if (bArr != null && bArr.length > 0) {
                        slVar.parseFrom(bArr);
                    }
                    linkedList.add(slVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f244713f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244714g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244715h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244716i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244717m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244718n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    d70 d70Var3 = new d70();
                    if (bArr2 != null && bArr2.length > 0) {
                        d70Var3.parseFrom(bArr2);
                    }
                    this.f244719o = d70Var3;
                }
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
