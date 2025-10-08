package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ay extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f238401d;

    /* renamed from: e */
    public int f238402e;

    /* renamed from: f */
    public String f238403f;

    /* renamed from: g */
    public String f238404g;

    /* renamed from: h */
    public e30 f238405h;

    /* renamed from: i */
    public a20 f238406i;

    /* renamed from: m */
    public int f238407m;

    /* renamed from: n */
    public int f238408n;

    /* renamed from: o */
    public String f238409o;

    /* renamed from: p */
    public int f238410p;

    /* renamed from: s */
    public oz f238413s;

    /* renamed from: t */
    public dy f238414t;

    /* renamed from: u */
    public fz f238415u;

    /* renamed from: v */
    public t20 f238416v;

    /* renamed from: w */
    public jx f238417w;

    /* renamed from: y */
    public fy f238419y;

    /* renamed from: q */
    public final LinkedList f238411q = new LinkedList();

    /* renamed from: r */
    public final LinkedList f238412r = new LinkedList();

    /* renamed from: x */
    public final LinkedList f238418x = new LinkedList();

    /* renamed from: z */
    public final ArrayMap f238420z = new ArrayMap();

    static {
        new ay();
    }

    public jx b() {
        return hasFieldNumber(103) ? this.f238417w : new jx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c */
    public ay parseFrom(byte[] bArr) {
        return (ay) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ay)) {
            return false;
        }
        ay ayVar = (ay) fVar;
        return oy0.f.a(this.f238401d, ayVar.f238401d) && oy0.f.a(Integer.valueOf(this.f238402e), Integer.valueOf(ayVar.f238402e)) && oy0.f.a(this.f238403f, ayVar.f238403f) && oy0.f.a(this.f238404g, ayVar.f238404g) && oy0.f.a(this.f238405h, ayVar.f238405h) && oy0.f.a(this.f238406i, ayVar.f238406i) && oy0.f.a(Integer.valueOf(this.f238407m), Integer.valueOf(ayVar.f238407m)) && oy0.f.a(Integer.valueOf(this.f238408n), Integer.valueOf(ayVar.f238408n)) && oy0.f.a(this.f238409o, ayVar.f238409o) && oy0.f.a(Integer.valueOf(this.f238410p), Integer.valueOf(ayVar.f238410p)) && oy0.f.a(this.f238411q, ayVar.f238411q) && oy0.f.a(this.f238412r, ayVar.f238412r) && oy0.f.a(this.f238413s, ayVar.f238413s) && oy0.f.a(this.f238414t, ayVar.f238414t) && oy0.f.a(this.f238415u, ayVar.f238415u) && oy0.f.a(this.f238416v, ayVar.f238416v) && oy0.f.a(this.f238417w, ayVar.f238417w) && oy0.f.a(this.f238418x, ayVar.f238418x) && oy0.f.a(this.f238419y, ayVar.f238419y);
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f238420z.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ay();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238418x;
        LinkedList linkedList2 = this.f238412r;
        LinkedList linkedList3 = this.f238411q;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.f238401d != null && hasFieldNumber(1)) {
                aVar.j(1, this.f238401d);
            }
            if (hasFieldNumber(2)) {
                aVar.e(2, this.f238402e);
            }
            if (this.f238403f != null && hasFieldNumber(3)) {
                aVar.j(3, this.f238403f);
            }
            if (this.f238404g != null && hasFieldNumber(4)) {
                aVar.j(4, this.f238404g);
            }
            if (this.f238405h != null && hasFieldNumber(5)) {
                aVar.i(5, this.f238405h.computeSize());
                this.f238405h.writeFields(aVar);
            }
            if (this.f238406i != null && hasFieldNumber(6)) {
                aVar.i(6, this.f238406i.computeSize());
                this.f238406i.writeFields(aVar);
            }
            if (hasFieldNumber(7)) {
                aVar.e(7, this.f238407m);
            }
            if (hasFieldNumber(8)) {
                aVar.e(8, this.f238408n);
            }
            if (this.f238409o != null && hasFieldNumber(9)) {
                aVar.j(9, this.f238409o);
            }
            if (hasFieldNumber(10)) {
                aVar.e(10, this.f238410p);
            }
            aVar.g(11, 1, linkedList3);
            aVar.g(12, 1, linkedList2);
            if (this.f238413s != null && hasFieldNumber(13)) {
                aVar.i(13, this.f238413s.computeSize());
                this.f238413s.writeFields(aVar);
            }
            if (this.f238414t != null && hasFieldNumber(14)) {
                aVar.i(14, this.f238414t.computeSize());
                this.f238414t.writeFields(aVar);
            }
            if (this.f238415u != null && hasFieldNumber(101)) {
                aVar.i(101, this.f238415u.computeSize());
                this.f238415u.writeFields(aVar);
            }
            if (this.f238416v != null && hasFieldNumber(102)) {
                aVar.i(102, this.f238416v.computeSize());
                this.f238416v.writeFields(aVar);
            }
            if (this.f238417w != null && hasFieldNumber(103)) {
                aVar.i(103, this.f238417w.computeSize());
                this.f238417w.writeFields(aVar);
            }
            aVar.g(104, 8, linkedList);
            if (this.f238419y != null && hasFieldNumber(107)) {
                aVar.i(107, this.f238419y.computeSize());
                this.f238419y.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            if (this.f238401d != null && hasFieldNumber(1)) {
                iE = gl5.a.j(1, this.f238401d) + 0;
            }
            if (hasFieldNumber(2)) {
                iE += gl5.a.e(2, this.f238402e);
            }
            if (this.f238403f != null && hasFieldNumber(3)) {
                iE += gl5.a.j(3, this.f238403f);
            }
            if (this.f238404g != null && hasFieldNumber(4)) {
                iE += gl5.a.j(4, this.f238404g);
            }
            if (this.f238405h != null && hasFieldNumber(5)) {
                iE += gl5.a.i(5, this.f238405h.computeSize());
            }
            if (this.f238406i != null && hasFieldNumber(6)) {
                iE += gl5.a.i(6, this.f238406i.computeSize());
            }
            if (hasFieldNumber(7)) {
                iE += gl5.a.e(7, this.f238407m);
            }
            if (hasFieldNumber(8)) {
                iE += gl5.a.e(8, this.f238408n);
            }
            if (this.f238409o != null && hasFieldNumber(9)) {
                iE += gl5.a.j(9, this.f238409o);
            }
            if (hasFieldNumber(10)) {
                iE += gl5.a.e(10, this.f238410p);
            }
            int iG = iE + gl5.a.g(11, 1, linkedList3) + gl5.a.g(12, 1, linkedList2);
            if (this.f238413s != null && hasFieldNumber(13)) {
                iG += gl5.a.i(13, this.f238413s.computeSize());
            }
            if (this.f238414t != null && hasFieldNumber(14)) {
                iG += gl5.a.i(14, this.f238414t.computeSize());
            }
            if (this.f238415u != null && hasFieldNumber(101)) {
                iG += gl5.a.i(101, this.f238415u.computeSize());
            }
            if (this.f238416v != null && hasFieldNumber(102)) {
                iG += gl5.a.i(102, this.f238416v.computeSize());
            }
            if (this.f238417w != null && hasFieldNumber(103)) {
                iG += gl5.a.i(103, this.f238417w.computeSize());
            }
            int iG2 = iG + gl5.a.g(104, 8, linkedList);
            return (this.f238419y == null || !hasFieldNumber(107)) ? iG2 : iG2 + gl5.a.i(107, this.f238419y.computeSize());
        }
        if (i16 == 2) {
            linkedList3.clear();
            linkedList2.clear();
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
        ArrayMap arrayMap = this.f238420z;
        if (iIntValue == 107) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                fy fyVar = new fy();
                if (bArr != null && bArr.length > 0) {
                    fyVar.parseFrom(bArr);
                }
                this.f238419y = fyVar;
            }
            arrayMap.put(107, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f238401d = aVar3.k(iIntValue);
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f238402e = aVar3.g(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                this.f238403f = aVar3.k(iIntValue);
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                this.f238404g = aVar3.k(iIntValue);
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    e30 e30Var = new e30();
                    if (bArr2 != null && bArr2.length > 0) {
                        e30Var.parseFrom(bArr2);
                    }
                    this.f238405h = e30Var;
                }
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    a20 a20Var = new a20();
                    if (bArr3 != null && bArr3.length > 0) {
                        a20Var.parseFrom(bArr3);
                    }
                    this.f238406i = a20Var;
                }
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            case 7:
                this.f238407m = aVar3.g(iIntValue);
                arrayMap.put(7, Boolean.TRUE);
                return 0;
            case 8:
                this.f238408n = aVar3.g(iIntValue);
                arrayMap.put(8, Boolean.TRUE);
                return 0;
            case 9:
                this.f238409o = aVar3.k(iIntValue);
                arrayMap.put(9, Boolean.TRUE);
                return 0;
            case 10:
                this.f238410p = aVar3.g(iIntValue);
                arrayMap.put(10, Boolean.TRUE);
                return 0;
            case 11:
                linkedList3.add(aVar3.k(iIntValue));
                arrayMap.put(11, Boolean.TRUE);
                return 0;
            case 12:
                linkedList2.add(aVar3.k(iIntValue));
                arrayMap.put(12, Boolean.TRUE);
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    oz ozVar = new oz();
                    if (bArr4 != null && bArr4.length > 0) {
                        ozVar.parseFrom(bArr4);
                    }
                    this.f238413s = ozVar;
                }
                arrayMap.put(13, Boolean.TRUE);
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    dy dyVar = new dy();
                    if (bArr5 != null && bArr5.length > 0) {
                        dyVar.parseFrom(bArr5);
                    }
                    this.f238414t = dyVar;
                }
                arrayMap.put(14, Boolean.TRUE);
                return 0;
            default:
                switch (iIntValue) {
                    case 101:
                        LinkedList linkedListJ6 = aVar3.j(iIntValue);
                        int size6 = linkedListJ6.size();
                        for (int i28 = 0; i28 < size6; i28++) {
                            byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                            fz fzVar = new fz();
                            if (bArr6 != null && bArr6.length > 0) {
                                fzVar.parseFrom(bArr6);
                            }
                            this.f238415u = fzVar;
                        }
                        arrayMap.put(101, Boolean.TRUE);
                        return 0;
                    case 102:
                        LinkedList linkedListJ7 = aVar3.j(iIntValue);
                        int size7 = linkedListJ7.size();
                        for (int i29 = 0; i29 < size7; i29++) {
                            byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                            t20 t20Var = new t20();
                            if (bArr7 != null && bArr7.length > 0) {
                                t20Var.parseFrom(bArr7);
                            }
                            this.f238416v = t20Var;
                        }
                        arrayMap.put(102, Boolean.TRUE);
                        return 0;
                    case 103:
                        LinkedList linkedListJ8 = aVar3.j(iIntValue);
                        int size8 = linkedListJ8.size();
                        for (int i36 = 0; i36 < size8; i36++) {
                            byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                            jx jxVar = new jx();
                            if (bArr8 != null && bArr8.length > 0) {
                                jxVar.parseFrom(bArr8);
                            }
                            this.f238417w = jxVar;
                        }
                        arrayMap.put(103, Boolean.TRUE);
                        return 0;
                    case 104:
                        LinkedList linkedListJ9 = aVar3.j(iIntValue);
                        int size9 = linkedListJ9.size();
                        for (int i37 = 0; i37 < size9; i37++) {
                            byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                            fz fzVar2 = new fz();
                            if (bArr9 != null && bArr9.length > 0) {
                                fzVar2.parseFrom(bArr9);
                            }
                            linkedList.add(fzVar2);
                        }
                        arrayMap.put(104, Boolean.TRUE);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
