package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class u30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244854d;

    /* renamed from: e, reason: collision with root package name */
    public String f244855e;

    /* renamed from: f, reason: collision with root package name */
    public long f244856f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f244857g;

    /* renamed from: h, reason: collision with root package name */
    public int f244858h;

    /* renamed from: i, reason: collision with root package name */
    public String f244859i;

    /* renamed from: m, reason: collision with root package name */
    public String f244860m;

    /* renamed from: n, reason: collision with root package name */
    public int f244861n;

    /* renamed from: o, reason: collision with root package name */
    public l30 f244862o;

    /* renamed from: p, reason: collision with root package name */
    public m30 f244863p;

    /* renamed from: q, reason: collision with root package name */
    public int f244864q;

    /* renamed from: r, reason: collision with root package name */
    public i30 f244865r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f244866s;

    /* renamed from: t, reason: collision with root package name */
    public int f244867t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f244868u;

    /* renamed from: v, reason: collision with root package name */
    public int f244869v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f244870w;

    /* renamed from: x, reason: collision with root package name */
    public t30 f244871x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayMap f244872y = new ArrayMap();

    static {
        new u30();
    }

    public l30 b() {
        return hasFieldNumber(101) ? this.f244862o : new l30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public u30 parseFrom(byte[] bArr) {
        return (u30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u30)) {
            return false;
        }
        u30 u30Var = (u30) fVar;
        return oy0.f.a(Integer.valueOf(this.f244854d), Integer.valueOf(u30Var.f244854d)) && oy0.f.a(this.f244855e, u30Var.f244855e) && oy0.f.a(Long.valueOf(this.f244856f), Long.valueOf(u30Var.f244856f)) && oy0.f.a(Boolean.valueOf(this.f244857g), Boolean.valueOf(u30Var.f244857g)) && oy0.f.a(Integer.valueOf(this.f244858h), Integer.valueOf(u30Var.f244858h)) && oy0.f.a(this.f244859i, u30Var.f244859i) && oy0.f.a(this.f244860m, u30Var.f244860m) && oy0.f.a(Integer.valueOf(this.f244861n), Integer.valueOf(u30Var.f244861n)) && oy0.f.a(this.f244862o, u30Var.f244862o) && oy0.f.a(this.f244863p, u30Var.f244863p) && oy0.f.a(Integer.valueOf(this.f244864q), Integer.valueOf(u30Var.f244864q)) && oy0.f.a(this.f244865r, u30Var.f244865r) && oy0.f.a(Boolean.valueOf(this.f244866s), Boolean.valueOf(u30Var.f244866s)) && oy0.f.a(Integer.valueOf(this.f244867t), Integer.valueOf(u30Var.f244867t)) && oy0.f.a(Boolean.valueOf(this.f244868u), Boolean.valueOf(u30Var.f244868u)) && oy0.f.a(Integer.valueOf(this.f244869v), Integer.valueOf(u30Var.f244869v)) && oy0.f.a(Boolean.valueOf(this.f244870w), Boolean.valueOf(u30Var.f244870w)) && oy0.f.a(this.f244871x, u30Var.f244871x);
    }

    public u30 d(int i16) {
        this.f244854d = i16;
        this.f244872y.put(1, Boolean.TRUE);
        return this;
    }

    public u30 e(l30 l30Var) {
        this.f244862o = l30Var;
        this.f244872y.put(101, Boolean.TRUE);
        return this;
    }

    public u30 f(String str) {
        this.f244855e = str;
        this.f244872y.put(2, Boolean.TRUE);
        return this;
    }

    public u30 g(int i16) {
        this.f244867t = i16;
        this.f244872y.put(2001, Boolean.TRUE);
        return this;
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f244872y.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(1)) {
                aVar.e(1, this.f244854d);
            }
            if (this.f244855e != null && hasFieldNumber(2)) {
                aVar.j(2, this.f244855e);
            }
            if (hasFieldNumber(3)) {
                aVar.h(3, this.f244856f);
            }
            if (hasFieldNumber(4)) {
                aVar.a(4, this.f244857g);
            }
            if (hasFieldNumber(50)) {
                aVar.e(50, this.f244858h);
            }
            if (this.f244859i != null && hasFieldNumber(51)) {
                aVar.j(51, this.f244859i);
            }
            if (this.f244860m != null && hasFieldNumber(99)) {
                aVar.j(99, this.f244860m);
            }
            if (hasFieldNumber(100)) {
                aVar.e(100, this.f244861n);
            }
            if (this.f244862o != null && hasFieldNumber(101)) {
                aVar.i(101, this.f244862o.computeSize());
                this.f244862o.writeFields(aVar);
            }
            if (this.f244863p != null && hasFieldNumber(102)) {
                aVar.i(102, this.f244863p.computeSize());
                this.f244863p.writeFields(aVar);
            }
            if (hasFieldNumber(201)) {
                aVar.e(201, this.f244864q);
            }
            if (this.f244865r != null && hasFieldNumber(202)) {
                aVar.i(202, this.f244865r.computeSize());
                this.f244865r.writeFields(aVar);
            }
            if (hasFieldNumber(2000)) {
                aVar.a(2000, this.f244866s);
            }
            if (hasFieldNumber(2001)) {
                aVar.e(2001, this.f244867t);
            }
            if (hasFieldNumber(2002)) {
                aVar.a(2002, this.f244868u);
            }
            if (hasFieldNumber(2003)) {
                aVar.e(2003, this.f244869v);
            }
            if (hasFieldNumber(3000)) {
                aVar.a(3000, this.f244870w);
            }
            if (this.f244871x != null && hasFieldNumber(3001)) {
                aVar.i(3001, this.f244871x.computeSize());
                this.f244871x.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = hasFieldNumber(1) ? gl5.a.e(1, this.f244854d) + 0 : 0;
            if (this.f244855e != null && hasFieldNumber(2)) {
                iE += gl5.a.j(2, this.f244855e);
            }
            if (hasFieldNumber(3)) {
                iE += gl5.a.h(3, this.f244856f);
            }
            if (hasFieldNumber(4)) {
                iE += gl5.a.a(4, this.f244857g);
            }
            if (hasFieldNumber(50)) {
                iE += gl5.a.e(50, this.f244858h);
            }
            if (this.f244859i != null && hasFieldNumber(51)) {
                iE += gl5.a.j(51, this.f244859i);
            }
            if (this.f244860m != null && hasFieldNumber(99)) {
                iE += gl5.a.j(99, this.f244860m);
            }
            if (hasFieldNumber(100)) {
                iE += gl5.a.e(100, this.f244861n);
            }
            if (this.f244862o != null && hasFieldNumber(101)) {
                iE += gl5.a.i(101, this.f244862o.computeSize());
            }
            if (this.f244863p != null && hasFieldNumber(102)) {
                iE += gl5.a.i(102, this.f244863p.computeSize());
            }
            if (hasFieldNumber(201)) {
                iE += gl5.a.e(201, this.f244864q);
            }
            if (this.f244865r != null && hasFieldNumber(202)) {
                iE += gl5.a.i(202, this.f244865r.computeSize());
            }
            if (hasFieldNumber(2000)) {
                iE += gl5.a.a(2000, this.f244866s);
            }
            if (hasFieldNumber(2001)) {
                iE += gl5.a.e(2001, this.f244867t);
            }
            if (hasFieldNumber(2002)) {
                iE += gl5.a.a(2002, this.f244868u);
            }
            if (hasFieldNumber(2003)) {
                iE += gl5.a.e(2003, this.f244869v);
            }
            if (hasFieldNumber(3000)) {
                iE += gl5.a.a(3000, this.f244870w);
            }
            return (this.f244871x == null || !hasFieldNumber(3001)) ? iE : iE + gl5.a.i(3001, this.f244871x.computeSize());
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
        ArrayMap arrayMap = this.f244872y;
        if (iIntValue == 1) {
            this.f244854d = aVar3.g(iIntValue);
            arrayMap.put(1, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 2) {
            this.f244855e = aVar3.k(iIntValue);
            arrayMap.put(2, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 3) {
            this.f244856f = aVar3.i(iIntValue);
            arrayMap.put(3, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 4) {
            this.f244857g = aVar3.c(iIntValue);
            arrayMap.put(4, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 50) {
            this.f244858h = aVar3.g(iIntValue);
            arrayMap.put(50, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 51) {
            this.f244859i = aVar3.k(iIntValue);
            arrayMap.put(51, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 201) {
            this.f244864q = aVar3.g(iIntValue);
            arrayMap.put(201, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 202) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                i30 i30Var = new i30();
                if (bArr != null && bArr.length > 0) {
                    i30Var.parseFrom(bArr);
                }
                this.f244865r = i30Var;
            }
            arrayMap.put(202, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 3000) {
            this.f244870w = aVar3.c(iIntValue);
            arrayMap.put(3000, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 3001) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                t30 t30Var = new t30();
                if (bArr2 != null && bArr2.length > 0) {
                    t30Var.parseFrom(bArr2);
                }
                this.f244871x = t30Var;
            }
            arrayMap.put(3001, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 99:
                this.f244860m = aVar3.k(iIntValue);
                arrayMap.put(99, Boolean.TRUE);
                return 0;
            case 100:
                this.f244861n = aVar3.g(iIntValue);
                arrayMap.put(100, Boolean.TRUE);
                return 0;
            case 101:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    l30 l30Var = new l30();
                    if (bArr3 != null && bArr3.length > 0) {
                        l30Var.parseFrom(bArr3);
                    }
                    this.f244862o = l30Var;
                }
                arrayMap.put(101, Boolean.TRUE);
                return 0;
            case 102:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    m30 m30Var = new m30();
                    if (bArr4 != null && bArr4.length > 0) {
                        m30Var.parseFrom(bArr4);
                    }
                    this.f244863p = m30Var;
                }
                arrayMap.put(102, Boolean.TRUE);
                return 0;
            default:
                switch (iIntValue) {
                    case 2000:
                        this.f244866s = aVar3.c(iIntValue);
                        arrayMap.put(2000, Boolean.TRUE);
                        return 0;
                    case 2001:
                        this.f244867t = aVar3.g(iIntValue);
                        arrayMap.put(2001, Boolean.TRUE);
                        return 0;
                    case 2002:
                        this.f244868u = aVar3.c(iIntValue);
                        arrayMap.put(2002, Boolean.TRUE);
                        return 0;
                    case 2003:
                        this.f244869v = aVar3.g(iIntValue);
                        arrayMap.put(2003, Boolean.TRUE);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
