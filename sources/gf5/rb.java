package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243968d;

    /* renamed from: e, reason: collision with root package name */
    public int f243969e;

    /* renamed from: f, reason: collision with root package name */
    public int f243970f;

    /* renamed from: g, reason: collision with root package name */
    public qb f243971g;

    /* renamed from: h, reason: collision with root package name */
    public String f243972h;

    /* renamed from: i, reason: collision with root package name */
    public int f243973i;

    /* renamed from: m, reason: collision with root package name */
    public int f243974m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f243975n = new boolean[8];

    static {
        new rb();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rb parseFrom(byte[] bArr) {
        return (rb) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rb)) {
            return false;
        }
        rb rbVar = (rb) fVar;
        return oy0.f.a(Integer.valueOf(this.f243968d), Integer.valueOf(rbVar.f243968d)) && oy0.f.a(Integer.valueOf(this.f243969e), Integer.valueOf(rbVar.f243969e)) && oy0.f.a(Integer.valueOf(this.f243970f), Integer.valueOf(rbVar.f243970f)) && oy0.f.a(this.f243971g, rbVar.f243971g) && oy0.f.a(this.f243972h, rbVar.f243972h) && oy0.f.a(Integer.valueOf(this.f243973i), Integer.valueOf(rbVar.f243973i)) && oy0.f.a(Integer.valueOf(this.f243974m), Integer.valueOf(rbVar.f243974m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243975n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243968d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243969e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243970f);
            }
            qb qbVar = this.f243971g;
            if (qbVar != null && zArr[4]) {
                aVar.i(4, qbVar.computeSize());
                this.f243971g.writeFields(aVar);
            }
            String str = this.f243972h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243973i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243974m);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243968d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243969e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f243970f);
            }
            qb qbVar2 = this.f243971g;
            if (qbVar2 != null && zArr[4]) {
                iE += gl5.a.i(4, qbVar2.computeSize());
            }
            String str2 = this.f243972h;
            if (str2 != null && zArr[5]) {
                iE += gl5.a.j(5, str2);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f243973i);
            }
            return zArr[7] ? iE + gl5.a.e(7, this.f243974m) : iE;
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
                this.f243968d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243969e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243970f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qb qbVar3 = new qb();
                    if (bArr != null && bArr.length > 0) {
                        qbVar3.parseFrom(bArr);
                    }
                    this.f243971g = qbVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f243972h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243973i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243974m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
