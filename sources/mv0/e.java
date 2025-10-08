package mv0;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public String f307202e;

    /* renamed from: f, reason: collision with root package name */
    public int f307203f;

    /* renamed from: g, reason: collision with root package name */
    public int f307204g;

    /* renamed from: h, reason: collision with root package name */
    public int f307205h;

    /* renamed from: i, reason: collision with root package name */
    public int f307206i;

    /* renamed from: m, reason: collision with root package name */
    public String f307207m;

    /* renamed from: n, reason: collision with root package name */
    public int f307208n;

    /* renamed from: o, reason: collision with root package name */
    public d0 f307209o;

    /* renamed from: q, reason: collision with root package name */
    public int f307211q;

    /* renamed from: r, reason: collision with root package name */
    public d f307212r;

    /* renamed from: s, reason: collision with root package name */
    public i f307213s;

    /* renamed from: t, reason: collision with root package name */
    public int f307214t;

    /* renamed from: u, reason: collision with root package name */
    public String f307215u;

    /* renamed from: v, reason: collision with root package name */
    public h f307216v;

    /* renamed from: w, reason: collision with root package name */
    public l f307217w;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f307201d = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f307210p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f307201d, eVar.f307201d) && oy0.f.a(this.f307202e, eVar.f307202e) && oy0.f.a(Integer.valueOf(this.f307203f), Integer.valueOf(eVar.f307203f)) && oy0.f.a(Integer.valueOf(this.f307204g), Integer.valueOf(eVar.f307204g)) && oy0.f.a(Integer.valueOf(this.f307205h), Integer.valueOf(eVar.f307205h)) && oy0.f.a(Integer.valueOf(this.f307206i), Integer.valueOf(eVar.f307206i)) && oy0.f.a(this.f307207m, eVar.f307207m) && oy0.f.a(Integer.valueOf(this.f307208n), Integer.valueOf(eVar.f307208n)) && oy0.f.a(this.f307209o, eVar.f307209o) && oy0.f.a(this.f307210p, eVar.f307210p) && oy0.f.a(Integer.valueOf(this.f307211q), Integer.valueOf(eVar.f307211q)) && oy0.f.a(this.f307212r, eVar.f307212r) && oy0.f.a(this.f307213s, eVar.f307213s) && oy0.f.a(Integer.valueOf(this.f307214t), Integer.valueOf(eVar.f307214t)) && oy0.f.a(this.f307215u, eVar.f307215u) && oy0.f.a(this.f307216v, eVar.f307216v) && oy0.f.a(this.f307217w, eVar.f307217w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f307210p;
        LinkedList linkedList2 = this.f307201d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            String str = this.f307202e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f307203f);
            aVar.e(4, this.f307204g);
            aVar.e(5, this.f307205h);
            aVar.e(6, this.f307206i);
            String str2 = this.f307207m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f307208n);
            d0 d0Var = this.f307209o;
            if (d0Var != null) {
                aVar.i(9, d0Var.computeSize());
                this.f307209o.writeFields(aVar);
            }
            aVar.g(10, 8, linkedList);
            aVar.e(11, this.f307211q);
            d dVar = this.f307212r;
            if (dVar != null) {
                aVar.i(12, dVar.computeSize());
                this.f307212r.writeFields(aVar);
            }
            i iVar = this.f307213s;
            if (iVar != null) {
                aVar.i(13, iVar.computeSize());
                this.f307213s.writeFields(aVar);
            }
            aVar.e(14, this.f307214t);
            String str3 = this.f307215u;
            if (str3 != null) {
                aVar.j(15, str3);
            }
            h hVar = this.f307216v;
            if (hVar != null) {
                aVar.i(16, hVar.computeSize());
                this.f307216v.writeFields(aVar);
            }
            l lVar = this.f307217w;
            if (lVar != null) {
                aVar.i(17, lVar.computeSize());
                this.f307217w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0;
            String str4 = this.f307202e;
            if (str4 != null) {
                iG += gl5.a.j(2, str4);
            }
            int iE = iG + gl5.a.e(3, this.f307203f) + gl5.a.e(4, this.f307204g) + gl5.a.e(5, this.f307205h) + gl5.a.e(6, this.f307206i);
            String str5 = this.f307207m;
            if (str5 != null) {
                iE += gl5.a.j(7, str5);
            }
            int iE2 = iE + gl5.a.e(8, this.f307208n);
            d0 d0Var2 = this.f307209o;
            if (d0Var2 != null) {
                iE2 += gl5.a.i(9, d0Var2.computeSize());
            }
            int iG2 = iE2 + gl5.a.g(10, 8, linkedList) + gl5.a.e(11, this.f307211q);
            d dVar2 = this.f307212r;
            if (dVar2 != null) {
                iG2 += gl5.a.i(12, dVar2.computeSize());
            }
            i iVar2 = this.f307213s;
            if (iVar2 != null) {
                iG2 += gl5.a.i(13, iVar2.computeSize());
            }
            int iE3 = iG2 + gl5.a.e(14, this.f307214t);
            String str6 = this.f307215u;
            if (str6 != null) {
                iE3 += gl5.a.j(15, str6);
            }
            h hVar2 = this.f307216v;
            if (hVar2 != null) {
                iE3 += gl5.a.i(16, hVar2.computeSize());
            }
            l lVar2 = this.f307217w;
            return lVar2 != null ? iE3 + gl5.a.i(17, lVar2.computeSize()) : iE3;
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    f fVar = new f();
                    if (bArr2 != null && bArr2.length > 0) {
                        fVar.parseFrom(bArr2);
                    }
                    eVar.f307201d.add(fVar);
                }
                return 0;
            case 2:
                eVar.f307202e = aVar3.k(iIntValue);
                return 0;
            case 3:
                eVar.f307203f = aVar3.g(iIntValue);
                return 0;
            case 4:
                eVar.f307204g = aVar3.g(iIntValue);
                return 0;
            case 5:
                eVar.f307205h = aVar3.g(iIntValue);
                return 0;
            case 6:
                eVar.f307206i = aVar3.g(iIntValue);
                return 0;
            case 7:
                eVar.f307207m = aVar3.k(iIntValue);
                return 0;
            case 8:
                eVar.f307208n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    d0 d0Var3 = new d0();
                    if (bArr3 != null && bArr3.length > 0) {
                        d0Var3.parseFrom(bArr3);
                    }
                    eVar.f307209o = d0Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    h0 h0Var = new h0();
                    if (bArr4 != null && bArr4.length > 0) {
                        h0Var.parseFrom(bArr4);
                    }
                    eVar.f307210p.add(h0Var);
                }
                return 0;
            case 11:
                eVar.f307211q = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    d dVar3 = new d();
                    if (bArr5 != null && bArr5.length > 0) {
                        dVar3.parseFrom(bArr5);
                    }
                    eVar.f307212r = dVar3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    i iVar3 = new i();
                    if (bArr6 != null && bArr6.length > 0) {
                        iVar3.parseFrom(bArr6);
                    }
                    eVar.f307213s = iVar3;
                }
                return 0;
            case 14:
                eVar.f307214t = aVar3.g(iIntValue);
                return 0;
            case 15:
                eVar.f307215u = aVar3.k(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    h hVar3 = new h();
                    if (bArr7 != null && bArr7.length > 0) {
                        hVar3.parseFrom(bArr7);
                    }
                    eVar.f307216v = hVar3;
                }
                return 0;
            case 17:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    l lVar3 = new l();
                    if (bArr8 != null && bArr8.length > 0) {
                        lVar3.parseFrom(bArr8);
                    }
                    eVar.f307217w = lVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
