package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238528d;

    /* renamed from: e, reason: collision with root package name */
    public int f238529e;

    /* renamed from: g, reason: collision with root package name */
    public int f238531g;

    /* renamed from: h, reason: collision with root package name */
    public long f238532h;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f238530f = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238533i = new boolean[6];

    static {
        new b90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b90 parseFrom(byte[] bArr) {
        return (b90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b90)) {
            return false;
        }
        b90 b90Var = (b90) fVar;
        return oy0.f.a(this.f238528d, b90Var.f238528d) && oy0.f.a(Integer.valueOf(this.f238529e), Integer.valueOf(b90Var.f238529e)) && oy0.f.a(this.f238530f, b90Var.f238530f) && oy0.f.a(Integer.valueOf(this.f238531g), Integer.valueOf(b90Var.f238531g)) && oy0.f.a(Long.valueOf(this.f238532h), Long.valueOf(b90Var.f238532h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238530f;
        int iE = 0;
        boolean[] zArr = this.f238533i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238528d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238529e);
            }
            aVar.g(3, 8, linkedList);
            if (zArr[4]) {
                aVar.e(4, this.f238531g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f238532h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f238528d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f238529e);
            }
            int iG = iE + gl5.a.g(3, 8, linkedList);
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f238531g);
            }
            return zArr[5] ? iG + gl5.a.h(5, this.f238532h) : iG;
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
        if (iIntValue == 1) {
            this.f238528d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238529e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f238531g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f238532h = aVar3.i(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            c90 c90Var = new c90();
            if (bArr != null && bArr.length > 0) {
                c90Var.parseFrom(bArr);
            }
            linkedList.add(c90Var);
        }
        zArr[3] = true;
        return 0;
    }
}
