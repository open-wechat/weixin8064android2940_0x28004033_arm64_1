package gf5;

import android.util.ArrayMap;

/* loaded from: classes2.dex */
public class fy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240140d;

    /* renamed from: e, reason: collision with root package name */
    public int f240141e;

    /* renamed from: f, reason: collision with root package name */
    public int f240142f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayMap f240143g = new ArrayMap();

    static {
        new fy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fy parseFrom(byte[] bArr) {
        return (fy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fy)) {
            return false;
        }
        fy fyVar = (fy) fVar;
        return oy0.f.a(Integer.valueOf(this.f240140d), Integer.valueOf(fyVar.f240140d)) && oy0.f.a(Integer.valueOf(this.f240141e), Integer.valueOf(fyVar.f240141e)) && oy0.f.a(Integer.valueOf(this.f240142f), Integer.valueOf(fyVar.f240142f));
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f240143g.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(1)) {
                aVar.e(1, this.f240140d);
            }
            if (hasFieldNumber(2)) {
                aVar.e(2, this.f240141e);
            }
            if (hasFieldNumber(100)) {
                aVar.e(100, this.f240142f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = hasFieldNumber(1) ? 0 + gl5.a.e(1, this.f240140d) : 0;
            if (hasFieldNumber(2)) {
                iE += gl5.a.e(2, this.f240141e);
            }
            return hasFieldNumber(100) ? iE + gl5.a.e(100, this.f240142f) : iE;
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
        ArrayMap arrayMap = this.f240143g;
        if (iIntValue == 1) {
            this.f240140d = aVar3.g(iIntValue);
            arrayMap.put(1, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 2) {
            this.f240141e = aVar3.g(iIntValue);
            arrayMap.put(2, Boolean.TRUE);
            return 0;
        }
        if (iIntValue != 100) {
            return -1;
        }
        this.f240142f = aVar3.g(iIntValue);
        arrayMap.put(100, Boolean.TRUE);
        return 0;
    }
}
