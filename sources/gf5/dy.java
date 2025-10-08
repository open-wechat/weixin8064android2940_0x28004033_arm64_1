package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239430d;

    /* renamed from: e, reason: collision with root package name */
    public int f239431e;

    /* renamed from: f, reason: collision with root package name */
    public int f239432f;

    /* renamed from: g, reason: collision with root package name */
    public int f239433g;

    /* renamed from: h, reason: collision with root package name */
    public int f239434h;

    /* renamed from: m, reason: collision with root package name */
    public String f239436m;

    /* renamed from: n, reason: collision with root package name */
    public String f239437n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f239438o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f239439p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f239440q;

    /* renamed from: r, reason: collision with root package name */
    public String f239441r;

    /* renamed from: s, reason: collision with root package name */
    public String f239442s;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f239435i = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final ArrayMap f239443t = new ArrayMap();

    static {
        new dy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dy parseFrom(byte[] bArr) {
        return (dy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dy)) {
            return false;
        }
        dy dyVar = (dy) fVar;
        return oy0.f.a(Integer.valueOf(this.f239430d), Integer.valueOf(dyVar.f239430d)) && oy0.f.a(Integer.valueOf(this.f239431e), Integer.valueOf(dyVar.f239431e)) && oy0.f.a(Integer.valueOf(this.f239432f), Integer.valueOf(dyVar.f239432f)) && oy0.f.a(Integer.valueOf(this.f239433g), Integer.valueOf(dyVar.f239433g)) && oy0.f.a(Integer.valueOf(this.f239434h), Integer.valueOf(dyVar.f239434h)) && oy0.f.a(this.f239435i, dyVar.f239435i) && oy0.f.a(this.f239436m, dyVar.f239436m) && oy0.f.a(this.f239437n, dyVar.f239437n) && oy0.f.a(Boolean.valueOf(this.f239438o), Boolean.valueOf(dyVar.f239438o)) && oy0.f.a(Boolean.valueOf(this.f239439p), Boolean.valueOf(dyVar.f239439p)) && oy0.f.a(Boolean.valueOf(this.f239440q), Boolean.valueOf(dyVar.f239440q)) && oy0.f.a(this.f239441r, dyVar.f239441r) && oy0.f.a(this.f239442s, dyVar.f239442s);
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f239443t.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239435i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(1)) {
                aVar.e(1, this.f239430d);
            }
            if (hasFieldNumber(2)) {
                aVar.e(2, this.f239431e);
            }
            if (hasFieldNumber(3)) {
                aVar.e(3, this.f239432f);
            }
            if (hasFieldNumber(4)) {
                aVar.e(4, this.f239433g);
            }
            if (hasFieldNumber(5)) {
                aVar.e(5, this.f239434h);
            }
            aVar.g(6, 8, linkedList);
            if (this.f239436m != null && hasFieldNumber(7)) {
                aVar.j(7, this.f239436m);
            }
            if (this.f239437n != null && hasFieldNumber(8)) {
                aVar.j(8, this.f239437n);
            }
            if (hasFieldNumber(9)) {
                aVar.a(9, this.f239438o);
            }
            if (hasFieldNumber(10)) {
                aVar.a(10, this.f239439p);
            }
            if (hasFieldNumber(11)) {
                aVar.a(11, this.f239440q);
            }
            if (this.f239441r != null && hasFieldNumber(101)) {
                aVar.j(101, this.f239441r);
            }
            if (this.f239442s != null && hasFieldNumber(102)) {
                aVar.j(102, this.f239442s);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = hasFieldNumber(1) ? gl5.a.e(1, this.f239430d) + 0 : 0;
            if (hasFieldNumber(2)) {
                iE += gl5.a.e(2, this.f239431e);
            }
            if (hasFieldNumber(3)) {
                iE += gl5.a.e(3, this.f239432f);
            }
            if (hasFieldNumber(4)) {
                iE += gl5.a.e(4, this.f239433g);
            }
            if (hasFieldNumber(5)) {
                iE += gl5.a.e(5, this.f239434h);
            }
            int iG = iE + gl5.a.g(6, 8, linkedList);
            if (this.f239436m != null && hasFieldNumber(7)) {
                iG += gl5.a.j(7, this.f239436m);
            }
            if (this.f239437n != null && hasFieldNumber(8)) {
                iG += gl5.a.j(8, this.f239437n);
            }
            if (hasFieldNumber(9)) {
                iG += gl5.a.a(9, this.f239438o);
            }
            if (hasFieldNumber(10)) {
                iG += gl5.a.a(10, this.f239439p);
            }
            if (hasFieldNumber(11)) {
                iG += gl5.a.a(11, this.f239440q);
            }
            if (this.f239441r != null && hasFieldNumber(101)) {
                iG += gl5.a.j(101, this.f239441r);
            }
            return (this.f239442s == null || !hasFieldNumber(102)) ? iG : iG + gl5.a.j(102, this.f239442s);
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
        ArrayMap arrayMap = this.f239443t;
        if (iIntValue == 101) {
            this.f239441r = aVar3.k(iIntValue);
            arrayMap.put(101, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 102) {
            this.f239442s = aVar3.k(iIntValue);
            arrayMap.put(102, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f239430d = aVar3.g(iIntValue);
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f239431e = aVar3.g(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                this.f239432f = aVar3.g(iIntValue);
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                this.f239433g = aVar3.g(iIntValue);
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                this.f239434h = aVar3.g(iIntValue);
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    cy cyVar = new cy();
                    if (bArr != null && bArr.length > 0) {
                        cyVar.parseFrom(bArr);
                    }
                    linkedList.add(cyVar);
                }
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            case 7:
                this.f239436m = aVar3.k(iIntValue);
                arrayMap.put(7, Boolean.TRUE);
                return 0;
            case 8:
                this.f239437n = aVar3.k(iIntValue);
                arrayMap.put(8, Boolean.TRUE);
                return 0;
            case 9:
                this.f239438o = aVar3.c(iIntValue);
                arrayMap.put(9, Boolean.TRUE);
                return 0;
            case 10:
                this.f239439p = aVar3.c(iIntValue);
                arrayMap.put(10, Boolean.TRUE);
                return 0;
            case 11:
                this.f239440q = aVar3.c(iIntValue);
                arrayMap.put(11, Boolean.TRUE);
                return 0;
            default:
                return -1;
        }
    }
}
