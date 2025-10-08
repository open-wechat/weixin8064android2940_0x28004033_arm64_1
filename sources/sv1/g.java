package sv1;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class g extends j {

    /* renamed from: e, reason: collision with root package name */
    public int f359326e;

    /* renamed from: f, reason: collision with root package name */
    public int f359327f;

    /* renamed from: g, reason: collision with root package name */
    public int f359328g;

    /* renamed from: h, reason: collision with root package name */
    public int f359329h;

    /* renamed from: i, reason: collision with root package name */
    public int f359330i;

    /* renamed from: m, reason: collision with root package name */
    public String f359331m;

    /* renamed from: n, reason: collision with root package name */
    public int f359332n;

    /* renamed from: o, reason: collision with root package name */
    public String f359333o;

    /* renamed from: p, reason: collision with root package name */
    public String f359334p;

    /* renamed from: q, reason: collision with root package name */
    public int f359335q;

    /* renamed from: r, reason: collision with root package name */
    public int f359336r;

    /* renamed from: s, reason: collision with root package name */
    public String f359337s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f359342d, gVar.f359342d) && oy0.f.a(Integer.valueOf(this.f359326e), Integer.valueOf(gVar.f359326e)) && oy0.f.a(Integer.valueOf(this.f359327f), Integer.valueOf(gVar.f359327f)) && oy0.f.a(Integer.valueOf(this.f359328g), Integer.valueOf(gVar.f359328g)) && oy0.f.a(Integer.valueOf(this.f359329h), Integer.valueOf(gVar.f359329h)) && oy0.f.a(Integer.valueOf(this.f359330i), Integer.valueOf(gVar.f359330i)) && oy0.f.a(this.f359331m, gVar.f359331m) && oy0.f.a(Integer.valueOf(this.f359332n), Integer.valueOf(gVar.f359332n)) && oy0.f.a(this.f359333o, gVar.f359333o) && oy0.f.a(this.f359334p, gVar.f359334p) && oy0.f.a(Integer.valueOf(this.f359335q), Integer.valueOf(gVar.f359335q)) && oy0.f.a(Integer.valueOf(this.f359336r), Integer.valueOf(gVar.f359336r)) && oy0.f.a(this.f359337s, gVar.f359337s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            e eVar = this.f359342d;
            if (eVar != null) {
                aVar.i(1, eVar.computeSize());
                this.f359342d.writeFields(aVar);
            }
            aVar.e(2, this.f359326e);
            aVar.e(3, this.f359327f);
            aVar.e(4, this.f359328g);
            aVar.e(5, this.f359329h);
            aVar.e(6, this.f359330i);
            String str = this.f359331m;
            if (str != null) {
                aVar.j(11, str);
            }
            aVar.e(12, this.f359332n);
            String str2 = this.f359333o;
            if (str2 != null) {
                aVar.j(13, str2);
            }
            String str3 = this.f359334p;
            if (str3 != null) {
                aVar.j(14, str3);
            }
            aVar.e(15, this.f359335q);
            aVar.e(16, this.f359336r);
            String str4 = this.f359337s;
            if (str4 == null) {
                return 0;
            }
            aVar.j(17, str4);
            return 0;
        }
        if (i16 == 1) {
            e eVar2 = this.f359342d;
            int i17 = (eVar2 != null ? 0 + gl5.a.i(1, eVar2.computeSize()) : 0) + gl5.a.e(2, this.f359326e) + gl5.a.e(3, this.f359327f) + gl5.a.e(4, this.f359328g) + gl5.a.e(5, this.f359329h) + gl5.a.e(6, this.f359330i);
            String str5 = this.f359331m;
            if (str5 != null) {
                i17 += gl5.a.j(11, str5);
            }
            int iE = i17 + gl5.a.e(12, this.f359332n);
            String str6 = this.f359333o;
            if (str6 != null) {
                iE += gl5.a.j(13, str6);
            }
            String str7 = this.f359334p;
            if (str7 != null) {
                iE += gl5.a.j(14, str7);
            }
            int iE2 = iE + gl5.a.e(15, this.f359335q) + gl5.a.e(16, this.f359336r);
            String str8 = this.f359337s;
            return str8 != null ? iE2 + gl5.a.j(17, str8) : iE2;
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
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    e eVar3 = new e();
                    if (bArr != null && bArr.length > 0) {
                        eVar3.parseFrom(bArr);
                    }
                    gVar.f359342d = eVar3;
                }
                return 0;
            case 2:
                gVar.f359326e = aVar3.g(iIntValue);
                return 0;
            case 3:
                gVar.f359327f = aVar3.g(iIntValue);
                return 0;
            case 4:
                gVar.f359328g = aVar3.g(iIntValue);
                return 0;
            case 5:
                gVar.f359329h = aVar3.g(iIntValue);
                return 0;
            case 6:
                gVar.f359330i = aVar3.g(iIntValue);
                return 0;
            case 7:
            case 8:
            case 9:
            case 10:
            default:
                return -1;
            case 11:
                gVar.f359331m = aVar3.k(iIntValue);
                return 0;
            case 12:
                gVar.f359332n = aVar3.g(iIntValue);
                return 0;
            case 13:
                gVar.f359333o = aVar3.k(iIntValue);
                return 0;
            case 14:
                gVar.f359334p = aVar3.k(iIntValue);
                return 0;
            case 15:
                gVar.f359335q = aVar3.g(iIntValue);
                return 0;
            case 16:
                gVar.f359336r = aVar3.g(iIntValue);
                return 0;
            case 17:
                gVar.f359337s = aVar3.k(iIntValue);
                return 0;
        }
    }
}
