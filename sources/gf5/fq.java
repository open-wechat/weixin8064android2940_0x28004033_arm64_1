package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240105d;

    /* renamed from: e, reason: collision with root package name */
    public pr f240106e;

    /* renamed from: f, reason: collision with root package name */
    public int f240107f;

    /* renamed from: g, reason: collision with root package name */
    public long f240108g;

    /* renamed from: h, reason: collision with root package name */
    public String f240109h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f240110i = new boolean[6];

    static {
        new fq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fq parseFrom(byte[] bArr) {
        return (fq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fq)) {
            return false;
        }
        fq fqVar = (fq) fVar;
        return oy0.f.a(Integer.valueOf(this.f240105d), Integer.valueOf(fqVar.f240105d)) && oy0.f.a(this.f240106e, fqVar.f240106e) && oy0.f.a(Integer.valueOf(this.f240107f), Integer.valueOf(fqVar.f240107f)) && oy0.f.a(Long.valueOf(this.f240108g), Long.valueOf(fqVar.f240108g)) && oy0.f.a(this.f240109h, fqVar.f240109h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240110i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240105d);
            }
            pr prVar = this.f240106e;
            if (prVar != null && zArr[2]) {
                aVar.i(2, prVar.computeSize());
                this.f240106e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240107f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f240108g);
            }
            String str = this.f240109h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240105d) : 0;
            pr prVar2 = this.f240106e;
            if (prVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, prVar2.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f240107f);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f240108g);
            }
            String str2 = this.f240109h;
            return (str2 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str2);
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
        if (iIntValue == 1) {
            this.f240105d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f240107f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f240108g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f240109h = aVar3.k(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            pr prVar3 = new pr();
            if (bArr != null && bArr.length > 0) {
                prVar3.parseFrom(bArr);
            }
            this.f240106e = prVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
