package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class c30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238773d;

    /* renamed from: e, reason: collision with root package name */
    public String f238774e;

    /* renamed from: f, reason: collision with root package name */
    public String f238775f;

    /* renamed from: g, reason: collision with root package name */
    public long f238776g;

    /* renamed from: h, reason: collision with root package name */
    public String f238777h;

    /* renamed from: i, reason: collision with root package name */
    public long f238778i;

    /* renamed from: m, reason: collision with root package name */
    public int f238779m;

    /* renamed from: n, reason: collision with root package name */
    public int f238780n;

    /* renamed from: o, reason: collision with root package name */
    public a30 f238781o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238782p;

    /* renamed from: q, reason: collision with root package name */
    public b30 f238783q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayMap f238784r = new ArrayMap();

    static {
        new c30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c30 parseFrom(byte[] bArr) {
        return (c30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c30)) {
            return false;
        }
        c30 c30Var = (c30) fVar;
        return oy0.f.a(Integer.valueOf(this.f238773d), Integer.valueOf(c30Var.f238773d)) && oy0.f.a(this.f238774e, c30Var.f238774e) && oy0.f.a(this.f238775f, c30Var.f238775f) && oy0.f.a(Long.valueOf(this.f238776g), Long.valueOf(c30Var.f238776g)) && oy0.f.a(this.f238777h, c30Var.f238777h) && oy0.f.a(Long.valueOf(this.f238778i), Long.valueOf(c30Var.f238778i)) && oy0.f.a(Integer.valueOf(this.f238779m), Integer.valueOf(c30Var.f238779m)) && oy0.f.a(Integer.valueOf(this.f238780n), Integer.valueOf(c30Var.f238780n)) && oy0.f.a(this.f238781o, c30Var.f238781o) && oy0.f.a(this.f238782p, c30Var.f238782p) && oy0.f.a(this.f238783q, c30Var.f238783q);
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f238784r.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(5)) {
                aVar.e(5, this.f238773d);
            }
            if (this.f238774e != null && hasFieldNumber(1)) {
                aVar.j(1, this.f238774e);
            }
            if (this.f238775f != null && hasFieldNumber(4)) {
                aVar.j(4, this.f238775f);
            }
            if (hasFieldNumber(2)) {
                aVar.h(2, this.f238776g);
            }
            if (this.f238777h != null && hasFieldNumber(3)) {
                aVar.j(3, this.f238777h);
            }
            if (hasFieldNumber(6)) {
                aVar.h(6, this.f238778i);
            }
            if (hasFieldNumber(7)) {
                aVar.e(7, this.f238779m);
            }
            if (hasFieldNumber(8)) {
                aVar.e(8, this.f238780n);
            }
            if (this.f238781o != null && hasFieldNumber(100)) {
                aVar.i(100, this.f238781o.computeSize());
                this.f238781o.writeFields(aVar);
            }
            if (this.f238782p != null && hasFieldNumber(101)) {
                aVar.b(101, this.f238782p);
            }
            if (this.f238783q != null && hasFieldNumber(200)) {
                aVar.i(200, this.f238783q.computeSize());
                this.f238783q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = hasFieldNumber(5) ? 0 + gl5.a.e(5, this.f238773d) : 0;
            if (this.f238774e != null && hasFieldNumber(1)) {
                iE += gl5.a.j(1, this.f238774e);
            }
            if (this.f238775f != null && hasFieldNumber(4)) {
                iE += gl5.a.j(4, this.f238775f);
            }
            if (hasFieldNumber(2)) {
                iE += gl5.a.h(2, this.f238776g);
            }
            if (this.f238777h != null && hasFieldNumber(3)) {
                iE += gl5.a.j(3, this.f238777h);
            }
            if (hasFieldNumber(6)) {
                iE += gl5.a.h(6, this.f238778i);
            }
            if (hasFieldNumber(7)) {
                iE += gl5.a.e(7, this.f238779m);
            }
            if (hasFieldNumber(8)) {
                iE += gl5.a.e(8, this.f238780n);
            }
            if (this.f238781o != null && hasFieldNumber(100)) {
                iE += gl5.a.i(100, this.f238781o.computeSize());
            }
            if (this.f238782p != null && hasFieldNumber(101)) {
                iE += gl5.a.b(101, this.f238782p);
            }
            return (this.f238783q == null || !hasFieldNumber(200)) ? iE : iE + gl5.a.i(200, this.f238783q.computeSize());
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
        ArrayMap arrayMap = this.f238784r;
        if (iIntValue == 100) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                a30 a30Var = new a30();
                if (bArr != null && bArr.length > 0) {
                    a30Var.parseFrom(bArr);
                }
                this.f238781o = a30Var;
            }
            arrayMap.put(100, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 101) {
            this.f238782p = aVar3.d(iIntValue);
            arrayMap.put(101, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 200) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                b30 b30Var = new b30();
                if (bArr2 != null && bArr2.length > 0) {
                    b30Var.parseFrom(bArr2);
                }
                this.f238783q = b30Var;
            }
            arrayMap.put(200, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f238774e = aVar3.k(iIntValue);
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f238776g = aVar3.i(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                this.f238777h = aVar3.k(iIntValue);
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                this.f238775f = aVar3.k(iIntValue);
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                this.f238773d = aVar3.g(iIntValue);
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                this.f238778i = aVar3.i(iIntValue);
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            case 7:
                this.f238779m = aVar3.g(iIntValue);
                arrayMap.put(7, Boolean.TRUE);
                return 0;
            case 8:
                this.f238780n = aVar3.g(iIntValue);
                arrayMap.put(8, Boolean.TRUE);
                return 0;
            default:
                return -1;
        }
    }
}
