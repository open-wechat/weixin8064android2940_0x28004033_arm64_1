package if5;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public f f269797d = f.comment;

    /* renamed from: e, reason: collision with root package name */
    public String f269798e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f269799f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f269800g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f269801h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f269802i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f269803m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f269804n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f269805o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f269806p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f269807q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f269808r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f269809s = 0;

    /* renamed from: t, reason: collision with root package name */
    public String f269810t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f269811u = "";

    /* renamed from: v, reason: collision with root package name */
    public String f269812v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f269813w = "";

    /* renamed from: x, reason: collision with root package name */
    public int f269814x = 0;

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f269815y = new LinkedList();

    static {
        new b();
    }

    public b b(e eVar) {
        this.f269815y.add(eVar);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public b parseFrom(byte[] bArr) {
        return (b) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f269797d, bVar.f269797d) && oy0.f.a(this.f269798e, bVar.f269798e) && oy0.f.a(Integer.valueOf(this.f269799f), Integer.valueOf(bVar.f269799f)) && oy0.f.a(Integer.valueOf(this.f269800g), Integer.valueOf(bVar.f269800g)) && oy0.f.a(this.f269801h, bVar.f269801h) && oy0.f.a(this.f269802i, bVar.f269802i) && oy0.f.a(this.f269803m, bVar.f269803m) && oy0.f.a(Integer.valueOf(this.f269804n), Integer.valueOf(bVar.f269804n)) && oy0.f.a(Integer.valueOf(this.f269805o), Integer.valueOf(bVar.f269805o)) && oy0.f.a(Integer.valueOf(this.f269806p), Integer.valueOf(bVar.f269806p)) && oy0.f.a(Integer.valueOf(this.f269807q), Integer.valueOf(bVar.f269807q)) && oy0.f.a(Integer.valueOf(this.f269808r), Integer.valueOf(bVar.f269808r)) && oy0.f.a(Integer.valueOf(this.f269809s), Integer.valueOf(bVar.f269809s)) && oy0.f.a(this.f269810t, bVar.f269810t) && oy0.f.a(this.f269811u, bVar.f269811u) && oy0.f.a(this.f269812v, bVar.f269812v) && oy0.f.a(this.f269813w, bVar.f269813w) && oy0.f.a(Integer.valueOf(this.f269814x), Integer.valueOf(bVar.f269814x)) && oy0.f.a(this.f269815y, bVar.f269815y);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f269815y;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f269797d.f269832d);
            String str = this.f269798e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f269799f);
            aVar.e(4, this.f269800g);
            String str2 = this.f269801h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f269802i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f269803m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f269804n);
            aVar.e(9, this.f269805o);
            aVar.e(10, this.f269806p);
            aVar.e(11, this.f269807q);
            aVar.e(12, this.f269808r);
            aVar.e(13, this.f269809s);
            String str5 = this.f269810t;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            String str6 = this.f269811u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            String str7 = this.f269812v;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            String str8 = this.f269813w;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            aVar.e(18, this.f269814x);
            aVar.g(19, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f269797d.f269832d) + 0;
            String str9 = this.f269798e;
            if (str9 != null) {
                iE += gl5.a.j(2, str9);
            }
            int iE2 = iE + gl5.a.e(3, this.f269799f) + gl5.a.e(4, this.f269800g);
            String str10 = this.f269801h;
            if (str10 != null) {
                iE2 += gl5.a.j(5, str10);
            }
            String str11 = this.f269802i;
            if (str11 != null) {
                iE2 += gl5.a.j(6, str11);
            }
            String str12 = this.f269803m;
            if (str12 != null) {
                iE2 += gl5.a.j(7, str12);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f269804n) + gl5.a.e(9, this.f269805o) + gl5.a.e(10, this.f269806p) + gl5.a.e(11, this.f269807q) + gl5.a.e(12, this.f269808r) + gl5.a.e(13, this.f269809s);
            String str13 = this.f269810t;
            if (str13 != null) {
                iE3 += gl5.a.j(14, str13);
            }
            String str14 = this.f269811u;
            if (str14 != null) {
                iE3 += gl5.a.j(15, str14);
            }
            String str15 = this.f269812v;
            if (str15 != null) {
                iE3 += gl5.a.j(16, str15);
            }
            String str16 = this.f269813w;
            if (str16 != null) {
                iE3 += gl5.a.j(17, str16);
            }
            return iE3 + gl5.a.e(18, this.f269814x) + gl5.a.g(19, 8, linkedList);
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
                int iG = aVar3.g(iIntValue);
                this.f269797d = iG != 0 ? iG != 1 ? null : f.reply : f.comment;
                return 0;
            case 2:
                this.f269798e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f269799f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f269800g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f269801h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f269802i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f269803m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f269804n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f269805o = aVar3.g(iIntValue);
                return 0;
            case 10:
                this.f269806p = aVar3.g(iIntValue);
                return 0;
            case 11:
                this.f269807q = aVar3.g(iIntValue);
                return 0;
            case 12:
                this.f269808r = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f269809s = aVar3.g(iIntValue);
                return 0;
            case 14:
                this.f269810t = aVar3.k(iIntValue);
                return 0;
            case 15:
                this.f269811u = aVar3.k(iIntValue);
                return 0;
            case 16:
                this.f269812v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f269813w = aVar3.k(iIntValue);
                return 0;
            case 18:
                this.f269814x = aVar3.g(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e eVar = new e();
                    if (bArr != null && bArr.length > 0) {
                        eVar.parseFrom(bArr);
                    }
                    linkedList.add(eVar);
                }
                return 0;
            default:
                return -1;
        }
    }
}
