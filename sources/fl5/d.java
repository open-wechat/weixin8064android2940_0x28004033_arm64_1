package fl5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class d extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f231581d;

    /* renamed from: e, reason: collision with root package name */
    public String f231582e;

    /* renamed from: f, reason: collision with root package name */
    public String f231583f;

    /* renamed from: g, reason: collision with root package name */
    public String f231584g;

    /* renamed from: h, reason: collision with root package name */
    public long f231585h;

    /* renamed from: i, reason: collision with root package name */
    public String f231586i;

    /* renamed from: m, reason: collision with root package name */
    public int f231587m;

    /* renamed from: n, reason: collision with root package name */
    public h f231588n;

    /* renamed from: o, reason: collision with root package name */
    public String f231589o;

    /* renamed from: p, reason: collision with root package name */
    public String f231590p;

    /* renamed from: q, reason: collision with root package name */
    public String f231591q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(Integer.valueOf(this.f231581d), Integer.valueOf(dVar.f231581d)) && oy0.f.a(this.f231582e, dVar.f231582e) && oy0.f.a(this.f231583f, dVar.f231583f) && oy0.f.a(this.f231584g, dVar.f231584g) && oy0.f.a(Long.valueOf(this.f231585h), Long.valueOf(dVar.f231585h)) && oy0.f.a(this.f231586i, dVar.f231586i) && oy0.f.a(Integer.valueOf(this.f231587m), Integer.valueOf(dVar.f231587m)) && oy0.f.a(this.f231588n, dVar.f231588n) && oy0.f.a(this.f231589o, dVar.f231589o) && oy0.f.a(this.f231590p, dVar.f231590p) && oy0.f.a(this.f231591q, dVar.f231591q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f231581d);
            String str = this.f231582e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f231583f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f231584g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.h(6, this.f231585h);
            String str4 = this.f231586i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f231587m);
            h hVar = this.f231588n;
            if (hVar != null) {
                aVar.i(9, hVar.computeSize());
                this.f231588n.writeFields(aVar);
            }
            String str5 = this.f231589o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f231590p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f231591q;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f231581d) + 0;
            String str8 = this.f231582e;
            if (str8 != null) {
                iE += gl5.a.j(2, str8);
            }
            String str9 = this.f231583f;
            if (str9 != null) {
                iE += gl5.a.j(3, str9);
            }
            String str10 = this.f231584g;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            int iH = iE + gl5.a.h(6, this.f231585h);
            String str11 = this.f231586i;
            if (str11 != null) {
                iH += gl5.a.j(7, str11);
            }
            int iE2 = iH + gl5.a.e(8, this.f231587m);
            h hVar2 = this.f231588n;
            if (hVar2 != null) {
                iE2 += gl5.a.i(9, hVar2.computeSize());
            }
            String str12 = this.f231589o;
            if (str12 != null) {
                iE2 += gl5.a.j(10, str12);
            }
            String str13 = this.f231590p;
            if (str13 != null) {
                iE2 += gl5.a.j(11, str13);
            }
            String str14 = this.f231591q;
            return str14 != null ? iE2 + gl5.a.j(12, str14) : iE2;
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
                dVar.f231581d = aVar3.g(iIntValue);
                return 0;
            case 2:
                dVar.f231582e = aVar3.k(iIntValue);
                return 0;
            case 3:
                dVar.f231583f = aVar3.k(iIntValue);
                return 0;
            case 4:
            default:
                return -1;
            case 5:
                dVar.f231584g = aVar3.k(iIntValue);
                return 0;
            case 6:
                dVar.f231585h = aVar3.i(iIntValue);
                return 0;
            case 7:
                dVar.f231586i = aVar3.k(iIntValue);
                return 0;
            case 8:
                dVar.f231587m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    h hVar3 = new h();
                    if (bArr != null && bArr.length > 0) {
                        hVar3.parseFrom(bArr);
                    }
                    dVar.f231588n = hVar3;
                }
                return 0;
            case 10:
                dVar.f231589o = aVar3.k(iIntValue);
                return 0;
            case 11:
                dVar.f231590p = aVar3.k(iIntValue);
                return 0;
            case 12:
                dVar.f231591q = aVar3.k(iIntValue);
                return 0;
        }
    }
}
