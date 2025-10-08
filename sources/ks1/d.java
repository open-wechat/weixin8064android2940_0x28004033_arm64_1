package ks1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class d extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f293886d;

    /* renamed from: e, reason: collision with root package name */
    public String f293887e;

    /* renamed from: f, reason: collision with root package name */
    public String f293888f;

    /* renamed from: g, reason: collision with root package name */
    public String f293889g;

    /* renamed from: h, reason: collision with root package name */
    public int f293890h;

    /* renamed from: i, reason: collision with root package name */
    public int f293891i;

    /* renamed from: m, reason: collision with root package name */
    public h f293892m;

    /* renamed from: n, reason: collision with root package name */
    public String f293893n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(this.f293886d, dVar.f293886d) && oy0.f.a(this.f293887e, dVar.f293887e) && oy0.f.a(this.f293888f, dVar.f293888f) && oy0.f.a(this.f293889g, dVar.f293889g) && oy0.f.a(Integer.valueOf(this.f293890h), Integer.valueOf(dVar.f293890h)) && oy0.f.a(Integer.valueOf(this.f293891i), Integer.valueOf(dVar.f293891i)) && oy0.f.a(this.f293892m, dVar.f293892m) && oy0.f.a(this.f293893n, dVar.f293893n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f293886d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f293887e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f293888f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f293889g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f293890h);
            aVar.e(6, this.f293891i);
            h hVar = this.f293892m;
            if (hVar != null) {
                aVar.i(7, hVar.computeSize());
                this.f293892m.writeFields(aVar);
            }
            String str5 = this.f293893n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f293886d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f293887e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f293888f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f293889g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f293890h) + gl5.a.e(6, this.f293891i);
            h hVar2 = this.f293892m;
            if (hVar2 != null) {
                iE += gl5.a.i(7, hVar2.computeSize());
            }
            String str10 = this.f293893n;
            return str10 != null ? iE + gl5.a.j(8, str10) : iE;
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
        d dVar = (d) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                dVar.f293886d = aVar3.k(iIntValue);
                return 0;
            case 2:
                dVar.f293887e = aVar3.k(iIntValue);
                return 0;
            case 3:
                dVar.f293888f = aVar3.k(iIntValue);
                return 0;
            case 4:
                dVar.f293889g = aVar3.k(iIntValue);
                return 0;
            case 5:
                dVar.f293890h = aVar3.g(iIntValue);
                return 0;
            case 6:
                dVar.f293891i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    h hVar3 = new h();
                    if (bArr != null && bArr.length > 0) {
                        hVar3.parseFrom(bArr);
                    }
                    dVar.f293892m = hVar3;
                }
                return 0;
            case 8:
                dVar.f293893n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
