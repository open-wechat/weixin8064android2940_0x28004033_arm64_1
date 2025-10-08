package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yz extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f246495d;

    /* renamed from: e */
    public long f246496e;

    /* renamed from: f */
    public boolean f246497f;

    /* renamed from: g */
    public String f246498g;

    /* renamed from: h */
    public long f246499h;

    /* renamed from: i */
    public boolean f246500i;

    /* renamed from: m */
    public long f246501m;

    /* renamed from: n */
    public xz f246502n;

    /* renamed from: o */
    public final boolean[] f246503o = new boolean[9];

    static {
        new yz();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yz)) {
            return false;
        }
        yz yzVar = (yz) fVar;
        return oy0.f.a(Integer.valueOf(this.f246495d), Integer.valueOf(yzVar.f246495d)) && oy0.f.a(Long.valueOf(this.f246496e), Long.valueOf(yzVar.f246496e)) && oy0.f.a(Boolean.valueOf(this.f246497f), Boolean.valueOf(yzVar.f246497f)) && oy0.f.a(this.f246498g, yzVar.f246498g) && oy0.f.a(Long.valueOf(this.f246499h), Long.valueOf(yzVar.f246499h)) && oy0.f.a(Boolean.valueOf(this.f246500i), Boolean.valueOf(yzVar.f246500i)) && oy0.f.a(Long.valueOf(this.f246501m), Long.valueOf(yzVar.f246501m)) && oy0.f.a(this.f246502n, yzVar.f246502n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246503o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246495d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f246496e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f246497f);
            }
            String str = this.f246498g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.h(5, this.f246499h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f246500i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f246501m);
            }
            xz xzVar = this.f246502n;
            if (xzVar != null && zArr[8]) {
                aVar.i(8, xzVar.computeSize());
                this.f246502n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246495d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f246496e);
            }
            if (zArr[3]) {
                iE += gl5.a.a(3, this.f246497f);
            }
            String str2 = this.f246498g;
            if (str2 != null && zArr[4]) {
                iE += gl5.a.j(4, str2);
            }
            if (zArr[5]) {
                iE += gl5.a.h(5, this.f246499h);
            }
            if (zArr[6]) {
                iE += gl5.a.a(6, this.f246500i);
            }
            if (zArr[7]) {
                iE += gl5.a.h(7, this.f246501m);
            }
            xz xzVar2 = this.f246502n;
            return (xzVar2 == null || !zArr[8]) ? iE : iE + gl5.a.i(8, xzVar2.computeSize());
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
                this.f246495d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246496e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246497f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246498g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246499h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246500i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246501m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    xz xzVar3 = new xz();
                    if (bArr != null && bArr.length > 0) {
                        xzVar3.parseFrom(bArr);
                    }
                    this.f246502n = xzVar3;
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (yz) super.parseFrom(bArr);
    }
}
