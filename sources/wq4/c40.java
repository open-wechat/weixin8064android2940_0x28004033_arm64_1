package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class c40 extends com.tencent.mm.protobuf.f {

    /* renamed from: e */
    public long f396127e;

    /* renamed from: f */
    public long f396128f;

    /* renamed from: g */
    public boolean f396129g;

    /* renamed from: h */
    public String f396130h;

    /* renamed from: i */
    public d40 f396131i;

    /* renamed from: m */
    public boolean f396132m;

    /* renamed from: n */
    public b40 f396133n;

    /* renamed from: p */
    public im6 f396135p;

    /* renamed from: q */
    public boolean f396136q;

    /* renamed from: s */
    public String f396138s;

    /* renamed from: t */
    public boolean f396139t;

    /* renamed from: v */
    public boolean f396141v;

    /* renamed from: d */
    public final LinkedList f396126d = new LinkedList();

    /* renamed from: o */
    public final LinkedList f396134o = new LinkedList();

    /* renamed from: r */
    public LinkedList f396137r = new LinkedList();

    /* renamed from: u */
    public final LinkedList f396140u = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c40)) {
            return false;
        }
        c40 c40Var = (c40) fVar;
        return oy0.f.a(this.f396126d, c40Var.f396126d) && oy0.f.a(Long.valueOf(this.f396127e), Long.valueOf(c40Var.f396127e)) && oy0.f.a(Long.valueOf(this.f396128f), Long.valueOf(c40Var.f396128f)) && oy0.f.a(Boolean.valueOf(this.f396129g), Boolean.valueOf(c40Var.f396129g)) && oy0.f.a(this.f396130h, c40Var.f396130h) && oy0.f.a(this.f396131i, c40Var.f396131i) && oy0.f.a(Boolean.valueOf(this.f396132m), Boolean.valueOf(c40Var.f396132m)) && oy0.f.a(this.f396133n, c40Var.f396133n) && oy0.f.a(this.f396134o, c40Var.f396134o) && oy0.f.a(this.f396135p, c40Var.f396135p) && oy0.f.a(Boolean.valueOf(this.f396136q), Boolean.valueOf(c40Var.f396136q)) && oy0.f.a(this.f396137r, c40Var.f396137r) && oy0.f.a(this.f396138s, c40Var.f396138s) && oy0.f.a(Boolean.valueOf(this.f396139t), Boolean.valueOf(c40Var.f396139t)) && oy0.f.a(this.f396140u, c40Var.f396140u) && oy0.f.a(Boolean.valueOf(this.f396141v), Boolean.valueOf(c40Var.f396141v));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396140u;
        LinkedList linkedList2 = this.f396134o;
        LinkedList linkedList3 = this.f396126d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList3);
            aVar.h(2, this.f396127e);
            aVar.h(3, this.f396128f);
            aVar.a(4, this.f396129g);
            String str = this.f396130h;
            if (str != null) {
                aVar.j(5, str);
            }
            d40 d40Var = this.f396131i;
            if (d40Var != null) {
                aVar.i(6, d40Var.computeSize());
                this.f396131i.writeFields(aVar);
            }
            aVar.a(7, this.f396132m);
            b40 b40Var = this.f396133n;
            if (b40Var != null) {
                aVar.i(8, b40Var.computeSize());
                this.f396133n.writeFields(aVar);
            }
            aVar.g(9, 8, linkedList2);
            im6 im6Var = this.f396135p;
            if (im6Var != null) {
                aVar.i(10, im6Var.computeSize());
                this.f396135p.writeFields(aVar);
            }
            aVar.a(11, this.f396136q);
            aVar.g(12, 8, this.f396137r);
            String str2 = this.f396138s;
            if (str2 != null) {
                aVar.j(13, str2);
            }
            aVar.a(14, this.f396139t);
            aVar.g(15, 8, linkedList);
            aVar.a(16, this.f396141v);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList3) + 0 + gl5.a.h(2, this.f396127e) + gl5.a.h(3, this.f396128f) + gl5.a.a(4, this.f396129g);
            String str3 = this.f396130h;
            if (str3 != null) {
                iG += gl5.a.j(5, str3);
            }
            d40 d40Var2 = this.f396131i;
            if (d40Var2 != null) {
                iG += gl5.a.i(6, d40Var2.computeSize());
            }
            int iA = iG + gl5.a.a(7, this.f396132m);
            b40 b40Var2 = this.f396133n;
            if (b40Var2 != null) {
                iA += gl5.a.i(8, b40Var2.computeSize());
            }
            int iG2 = iA + gl5.a.g(9, 8, linkedList2);
            im6 im6Var2 = this.f396135p;
            if (im6Var2 != null) {
                iG2 += gl5.a.i(10, im6Var2.computeSize());
            }
            int iA2 = iG2 + gl5.a.a(11, this.f396136q) + gl5.a.g(12, 8, this.f396137r);
            String str4 = this.f396138s;
            if (str4 != null) {
                iA2 += gl5.a.j(13, str4);
            }
            return iA2 + gl5.a.a(14, this.f396139t) + gl5.a.g(15, 8, linkedList) + gl5.a.a(16, this.f396141v);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
            this.f396137r.clear();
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
        c40 c40Var = (c40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    wa6 wa6Var = new wa6();
                    if (bArr2 != null && bArr2.length > 0) {
                        wa6Var.parseFrom(bArr2);
                    }
                    c40Var.f396126d.add(wa6Var);
                }
                return 0;
            case 2:
                c40Var.f396127e = aVar3.i(iIntValue);
                return 0;
            case 3:
                c40Var.f396128f = aVar3.i(iIntValue);
                return 0;
            case 4:
                c40Var.f396129g = aVar3.c(iIntValue);
                return 0;
            case 5:
                c40Var.f396130h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    d40 d40Var3 = new d40();
                    if (bArr3 != null && bArr3.length > 0) {
                        d40Var3.parseFrom(bArr3);
                    }
                    c40Var.f396131i = d40Var3;
                }
                return 0;
            case 7:
                c40Var.f396132m = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    b40 b40Var3 = new b40();
                    if (bArr4 != null && bArr4.length > 0) {
                        b40Var3.parseFrom(bArr4);
                    }
                    c40Var.f396133n = b40Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    l74 l74Var = new l74();
                    if (bArr5 != null && bArr5.length > 0) {
                        l74Var.parseFrom(bArr5);
                    }
                    c40Var.f396134o.add(l74Var);
                }
                return 0;
            case 10:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    im6 im6Var3 = new im6();
                    if (bArr6 != null && bArr6.length > 0) {
                        im6Var3.parseFrom(bArr6);
                    }
                    c40Var.f396135p = im6Var3;
                }
                return 0;
            case 11:
                c40Var.f396136q = aVar3.c(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    e40 e40Var = new e40();
                    if (bArr7 != null && bArr7.length > 0) {
                        e40Var.parseFrom(bArr7);
                    }
                    c40Var.f396137r.add(e40Var);
                }
                return 0;
            case 13:
                c40Var.f396138s = aVar3.k(iIntValue);
                return 0;
            case 14:
                c40Var.f396139t = aVar3.c(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    f16 f16Var = new f16();
                    if (bArr8 != null && bArr8.length > 0) {
                        f16Var.parseFrom(bArr8);
                    }
                    c40Var.f396140u.add(f16Var);
                }
                return 0;
            case 16:
                c40Var.f396141v = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
