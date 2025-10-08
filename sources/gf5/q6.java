package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class q6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243583d;

    /* renamed from: e, reason: collision with root package name */
    public String f243584e;

    /* renamed from: f, reason: collision with root package name */
    public String f243585f;

    /* renamed from: g, reason: collision with root package name */
    public int f243586g;

    /* renamed from: h, reason: collision with root package name */
    public x5 f243587h;

    /* renamed from: i, reason: collision with root package name */
    public p6 f243588i;

    /* renamed from: m, reason: collision with root package name */
    public long f243589m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayMap f243590n = new ArrayMap();

    static {
        new q6();
    }

    public String b() {
        return hasFieldNumber(2) ? this.f243584e : "";
    }

    public p6 c() {
        return hasFieldNumber(6) ? this.f243588i : new p6();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q6)) {
            return false;
        }
        q6 q6Var = (q6) fVar;
        return oy0.f.a(this.f243583d, q6Var.f243583d) && oy0.f.a(this.f243584e, q6Var.f243584e) && oy0.f.a(this.f243585f, q6Var.f243585f) && oy0.f.a(Integer.valueOf(this.f243586g), Integer.valueOf(q6Var.f243586g)) && oy0.f.a(this.f243587h, q6Var.f243587h) && oy0.f.a(this.f243588i, q6Var.f243588i) && oy0.f.a(Long.valueOf(this.f243589m), Long.valueOf(q6Var.f243589m));
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public q6 parseFrom(byte[] bArr) {
        return (q6) super.parseFrom(bArr);
    }

    public String getAppid() {
        return hasFieldNumber(1) ? this.f243583d : "";
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f243590n.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.f243583d != null && hasFieldNumber(1)) {
                aVar.j(1, this.f243583d);
            }
            if (this.f243584e != null && hasFieldNumber(2)) {
                aVar.j(2, this.f243584e);
            }
            if (this.f243585f != null && hasFieldNumber(3)) {
                aVar.j(3, this.f243585f);
            }
            if (hasFieldNumber(4)) {
                aVar.e(4, this.f243586g);
            }
            if (this.f243587h != null && hasFieldNumber(5)) {
                aVar.i(5, this.f243587h.computeSize());
                this.f243587h.writeFields(aVar);
            }
            if (this.f243588i != null && hasFieldNumber(6)) {
                aVar.i(6, this.f243588i.computeSize());
                this.f243588i.writeFields(aVar);
            }
            if (hasFieldNumber(100)) {
                aVar.h(100, this.f243589m);
            }
            return 0;
        }
        if (i16 == 1) {
            if (this.f243583d != null && hasFieldNumber(1)) {
                i17 = 0 + gl5.a.j(1, this.f243583d);
            }
            if (this.f243584e != null && hasFieldNumber(2)) {
                i17 += gl5.a.j(2, this.f243584e);
            }
            if (this.f243585f != null && hasFieldNumber(3)) {
                i17 += gl5.a.j(3, this.f243585f);
            }
            if (hasFieldNumber(4)) {
                i17 += gl5.a.e(4, this.f243586g);
            }
            if (this.f243587h != null && hasFieldNumber(5)) {
                i17 += gl5.a.i(5, this.f243587h.computeSize());
            }
            if (this.f243588i != null && hasFieldNumber(6)) {
                i17 += gl5.a.i(6, this.f243588i.computeSize());
            }
            return hasFieldNumber(100) ? i17 + gl5.a.h(100, this.f243589m) : i17;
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
        ArrayMap arrayMap = this.f243590n;
        if (iIntValue == 100) {
            this.f243589m = aVar3.i(iIntValue);
            arrayMap.put(100, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f243583d = aVar3.k(iIntValue);
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f243584e = aVar3.k(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                this.f243585f = aVar3.k(iIntValue);
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                this.f243586g = aVar3.g(iIntValue);
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    x5 x5Var = new x5();
                    if (bArr != null && bArr.length > 0) {
                        x5Var.parseFrom(bArr);
                    }
                    this.f243587h = x5Var;
                }
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    p6 p6Var = new p6();
                    if (bArr2 != null && bArr2.length > 0) {
                        p6Var.parseFrom(bArr2);
                    }
                    this.f243588i = p6Var;
                }
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            default:
                return -1;
        }
    }
}
