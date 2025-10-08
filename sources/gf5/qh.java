package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qh extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f243700d;

    /* renamed from: e, reason: collision with root package name */
    public int f243701e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f243702f;

    /* renamed from: g, reason: collision with root package name */
    public int f243703g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243704h;

    /* renamed from: i, reason: collision with root package name */
    public int f243705i;

    /* renamed from: m, reason: collision with root package name */
    public uh f243706m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f243707n = new boolean[8];

    static {
        new qh();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qh parseFrom(byte[] bArr) {
        return (qh) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qh)) {
            return false;
        }
        qh qhVar = (qh) fVar;
        return oy0.f.a(Boolean.valueOf(this.f243700d), Boolean.valueOf(qhVar.f243700d)) && oy0.f.a(Integer.valueOf(this.f243701e), Integer.valueOf(qhVar.f243701e)) && oy0.f.a(Boolean.valueOf(this.f243702f), Boolean.valueOf(qhVar.f243702f)) && oy0.f.a(Integer.valueOf(this.f243703g), Integer.valueOf(qhVar.f243703g)) && oy0.f.a(this.f243704h, qhVar.f243704h) && oy0.f.a(Integer.valueOf(this.f243705i), Integer.valueOf(qhVar.f243705i)) && oy0.f.a(this.f243706m, qhVar.f243706m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qh();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243707n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f243700d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243701e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f243702f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243703g);
            }
            com.tencent.mm.protobuf.g gVar = this.f243704h;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243705i);
            }
            uh uhVar = this.f243706m;
            if (uhVar != null && zArr[7]) {
                aVar.i(7, uhVar.computeSize());
                this.f243706m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f243700d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f243701e);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f243702f);
            }
            if (zArr[4]) {
                iA += gl5.a.e(4, this.f243703g);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243704h;
            if (gVar2 != null && zArr[5]) {
                iA += gl5.a.b(5, gVar2);
            }
            if (zArr[6]) {
                iA += gl5.a.e(6, this.f243705i);
            }
            uh uhVar2 = this.f243706m;
            return (uhVar2 == null || !zArr[7]) ? iA : iA + gl5.a.i(7, uhVar2.computeSize());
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
        switch (iIntValue) {
            case 1:
                this.f243700d = aVar3.c(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243701e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243702f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243703g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243704h = aVar3.d(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243705i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    uh uhVar3 = new uh();
                    if (bArr != null && bArr.length > 0) {
                        uhVar3.parseFrom(bArr);
                    }
                    this.f243706m = uhVar3;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
