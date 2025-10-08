package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f241741d;

    /* renamed from: e, reason: collision with root package name */
    public String f241742e;

    /* renamed from: f, reason: collision with root package name */
    public String f241743f;

    /* renamed from: g, reason: collision with root package name */
    public mt f241744g;

    /* renamed from: h, reason: collision with root package name */
    public gt f241745h;

    /* renamed from: i, reason: collision with root package name */
    public ut f241746i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f241747m = new boolean[8];

    static {
        new kt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public kt parseFrom(byte[] bArr) {
        return (kt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kt)) {
            return false;
        }
        kt ktVar = (kt) fVar;
        return oy0.f.a(Boolean.valueOf(this.f241741d), Boolean.valueOf(ktVar.f241741d)) && oy0.f.a(this.f241742e, ktVar.f241742e) && oy0.f.a(this.f241743f, ktVar.f241743f) && oy0.f.a(this.f241744g, ktVar.f241744g) && oy0.f.a(this.f241745h, ktVar.f241745h) && oy0.f.a(this.f241746i, ktVar.f241746i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241747m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f241741d);
            }
            String str = this.f241742e;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f241743f;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            mt mtVar = this.f241744g;
            if (mtVar != null && zArr[5]) {
                aVar.e(5, mtVar.f242528d);
            }
            gt gtVar = this.f241745h;
            if (gtVar != null && zArr[6]) {
                aVar.i(6, gtVar.computeSize());
                this.f241745h.writeFields(aVar);
            }
            ut utVar = this.f241746i;
            if (utVar != null && zArr[7]) {
                aVar.i(7, utVar.computeSize());
                this.f241746i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f241741d) : 0;
            String str3 = this.f241742e;
            if (str3 != null && zArr[3]) {
                iA += gl5.a.j(3, str3);
            }
            String str4 = this.f241743f;
            if (str4 != null && zArr[4]) {
                iA += gl5.a.j(4, str4);
            }
            mt mtVar2 = this.f241744g;
            if (mtVar2 != null && zArr[5]) {
                iA += gl5.a.e(5, mtVar2.f242528d);
            }
            gt gtVar2 = this.f241745h;
            if (gtVar2 != null && zArr[6]) {
                iA += gl5.a.i(6, gtVar2.computeSize());
            }
            ut utVar2 = this.f241746i;
            return (utVar2 == null || !zArr[7]) ? iA : iA + gl5.a.i(7, utVar2.computeSize());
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
            this.f241741d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241742e = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f241743f = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue == 5) {
            this.f241744g = mt.a(aVar3.g(iIntValue));
            zArr[5] = true;
            return 0;
        }
        if (iIntValue == 6) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                gt gtVar3 = new gt();
                if (bArr != null && bArr.length > 0) {
                    gtVar3.parseFrom(bArr);
                }
                this.f241745h = gtVar3;
            }
            zArr[6] = true;
            return 0;
        }
        if (iIntValue != 7) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ut utVar3 = new ut();
            if (bArr2 != null && bArr2.length > 0) {
                utVar3.parseFrom(bArr2);
            }
            this.f241746i = utVar3;
        }
        zArr[7] = true;
        return 0;
    }
}
