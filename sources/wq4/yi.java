package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class yi extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f415206d;

    /* renamed from: e */
    public int f415207e;

    /* renamed from: f */
    public int f415208f;

    /* renamed from: g */
    public int f415209g;

    /* renamed from: h */
    public int f415210h;

    /* renamed from: i */
    public long f415211i;

    /* renamed from: m */
    public long f415212m;

    /* renamed from: n */
    public int f415213n;

    /* renamed from: o */
    public boolean f415214o;

    /* renamed from: p */
    public int f415215p;

    /* renamed from: q */
    public boolean f415216q;

    /* renamed from: r */
    public wc f415217r;

    /* renamed from: s */
    public boolean f415218s;

    /* renamed from: t */
    public aw f415219t;

    /* renamed from: v */
    public boolean f415221v;

    /* renamed from: x */
    public String f415223x;

    /* renamed from: y */
    public String f415224y;

    /* renamed from: u */
    public final LinkedList f415220u = new LinkedList();

    /* renamed from: w */
    public final LinkedList f415222w = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yi)) {
            return false;
        }
        yi yiVar = (yi) fVar;
        return oy0.f.a(this.f415206d, yiVar.f415206d) && oy0.f.a(Integer.valueOf(this.f415207e), Integer.valueOf(yiVar.f415207e)) && oy0.f.a(Integer.valueOf(this.f415208f), Integer.valueOf(yiVar.f415208f)) && oy0.f.a(Integer.valueOf(this.f415209g), Integer.valueOf(yiVar.f415209g)) && oy0.f.a(Integer.valueOf(this.f415210h), Integer.valueOf(yiVar.f415210h)) && oy0.f.a(Long.valueOf(this.f415211i), Long.valueOf(yiVar.f415211i)) && oy0.f.a(Long.valueOf(this.f415212m), Long.valueOf(yiVar.f415212m)) && oy0.f.a(Integer.valueOf(this.f415213n), Integer.valueOf(yiVar.f415213n)) && oy0.f.a(Boolean.valueOf(this.f415214o), Boolean.valueOf(yiVar.f415214o)) && oy0.f.a(Integer.valueOf(this.f415215p), Integer.valueOf(yiVar.f415215p)) && oy0.f.a(Boolean.valueOf(this.f415216q), Boolean.valueOf(yiVar.f415216q)) && oy0.f.a(this.f415217r, yiVar.f415217r) && oy0.f.a(Boolean.valueOf(this.f415218s), Boolean.valueOf(yiVar.f415218s)) && oy0.f.a(this.f415219t, yiVar.f415219t) && oy0.f.a(this.f415220u, yiVar.f415220u) && oy0.f.a(Boolean.valueOf(this.f415221v), Boolean.valueOf(yiVar.f415221v)) && oy0.f.a(this.f415222w, yiVar.f415222w) && oy0.f.a(this.f415223x, yiVar.f415223x) && oy0.f.a(this.f415224y, yiVar.f415224y);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415222w;
        LinkedList linkedList2 = this.f415220u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415206d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415207e);
            aVar.e(3, this.f415208f);
            aVar.e(4, this.f415209g);
            aVar.e(5, this.f415210h);
            aVar.h(6, this.f415211i);
            aVar.h(7, this.f415212m);
            aVar.e(8, this.f415213n);
            aVar.a(9, this.f415214o);
            aVar.e(10, this.f415215p);
            aVar.a(11, this.f415216q);
            wc wcVar = this.f415217r;
            if (wcVar != null) {
                aVar.i(12, wcVar.computeSize());
                this.f415217r.writeFields(aVar);
            }
            aVar.a(13, this.f415218s);
            aw awVar = this.f415219t;
            if (awVar != null) {
                aVar.i(14, awVar.computeSize());
                this.f415219t.writeFields(aVar);
            }
            aVar.g(15, 8, linkedList2);
            aVar.a(16, this.f415221v);
            aVar.g(17, 1, linkedList);
            String str2 = this.f415223x;
            if (str2 != null) {
                aVar.j(18, str2);
            }
            String str3 = this.f415224y;
            if (str3 != null) {
                aVar.j(19, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f415206d;
            int iJ = (str4 != null ? gl5.a.j(1, str4) + 0 : 0) + gl5.a.e(2, this.f415207e) + gl5.a.e(3, this.f415208f) + gl5.a.e(4, this.f415209g) + gl5.a.e(5, this.f415210h) + gl5.a.h(6, this.f415211i) + gl5.a.h(7, this.f415212m) + gl5.a.e(8, this.f415213n) + gl5.a.a(9, this.f415214o) + gl5.a.e(10, this.f415215p) + gl5.a.a(11, this.f415216q);
            wc wcVar2 = this.f415217r;
            if (wcVar2 != null) {
                iJ += gl5.a.i(12, wcVar2.computeSize());
            }
            int iA = iJ + gl5.a.a(13, this.f415218s);
            aw awVar2 = this.f415219t;
            if (awVar2 != null) {
                iA += gl5.a.i(14, awVar2.computeSize());
            }
            int iG = iA + gl5.a.g(15, 8, linkedList2) + gl5.a.a(16, this.f415221v) + gl5.a.g(17, 1, linkedList);
            String str5 = this.f415223x;
            if (str5 != null) {
                iG += gl5.a.j(18, str5);
            }
            String str6 = this.f415224y;
            return str6 != null ? iG + gl5.a.j(19, str6) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        yi yiVar = (yi) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yiVar.f415206d = aVar3.k(iIntValue);
                return 0;
            case 2:
                yiVar.f415207e = aVar3.g(iIntValue);
                return 0;
            case 3:
                yiVar.f415208f = aVar3.g(iIntValue);
                return 0;
            case 4:
                yiVar.f415209g = aVar3.g(iIntValue);
                return 0;
            case 5:
                yiVar.f415210h = aVar3.g(iIntValue);
                return 0;
            case 6:
                yiVar.f415211i = aVar3.i(iIntValue);
                return 0;
            case 7:
                yiVar.f415212m = aVar3.i(iIntValue);
                return 0;
            case 8:
                yiVar.f415213n = aVar3.g(iIntValue);
                return 0;
            case 9:
                yiVar.f415214o = aVar3.c(iIntValue);
                return 0;
            case 10:
                yiVar.f415215p = aVar3.g(iIntValue);
                return 0;
            case 11:
                yiVar.f415216q = aVar3.c(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    wc wcVar3 = new wc();
                    if (bArr2 != null && bArr2.length > 0) {
                        wcVar3.parseFrom(bArr2);
                    }
                    yiVar.f415217r = wcVar3;
                }
                return 0;
            case 13:
                yiVar.f415218s = aVar3.c(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    aw awVar3 = new aw();
                    if (bArr3 != null && bArr3.length > 0) {
                        awVar3.parseFrom(bArr3);
                    }
                    yiVar.f415219t = awVar3;
                }
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    at6 at6Var = new at6();
                    if (bArr4 != null && bArr4.length > 0) {
                        at6Var.parseFrom(bArr4);
                    }
                    yiVar.f415220u.add(at6Var);
                }
                return 0;
            case 16:
                yiVar.f415221v = aVar3.c(iIntValue);
                return 0;
            case 17:
                yiVar.f415222w.add(aVar3.k(iIntValue));
                return 0;
            case 18:
                yiVar.f415223x = aVar3.k(iIntValue);
                return 0;
            case 19:
                yiVar.f415224y = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
