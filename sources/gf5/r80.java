package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243937d;

    /* renamed from: e, reason: collision with root package name */
    public float f243938e;

    /* renamed from: f, reason: collision with root package name */
    public long f243939f;

    /* renamed from: g, reason: collision with root package name */
    public long f243940g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f243941h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243942i = new boolean[6];

    static {
        new r80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r80 parseFrom(byte[] bArr) {
        return (r80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r80)) {
            return false;
        }
        r80 r80Var = (r80) fVar;
        return oy0.f.a(this.f243937d, r80Var.f243937d) && oy0.f.a(Float.valueOf(this.f243938e), Float.valueOf(r80Var.f243938e)) && oy0.f.a(Long.valueOf(this.f243939f), Long.valueOf(r80Var.f243939f)) && oy0.f.a(Long.valueOf(this.f243940g), Long.valueOf(r80Var.f243940g)) && oy0.f.a(this.f243941h, r80Var.f243941h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243941h;
        int iH = 0;
        boolean[] zArr = this.f243942i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243937d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.d(2, this.f243938e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f243939f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f243940g);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f243937d;
            if (str2 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iH += gl5.a.d(2, this.f243938e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f243939f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f243940g);
            }
            return iH + gl5.a.g(5, 8, linkedList);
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
            this.f243937d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243938e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243939f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f243940g = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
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
        zArr[5] = true;
        return 0;
    }
}
