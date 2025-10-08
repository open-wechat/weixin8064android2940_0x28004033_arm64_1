package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ko extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xd f241714d;

    /* renamed from: e, reason: collision with root package name */
    public String f241715e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f241716f;

    /* renamed from: g, reason: collision with root package name */
    public String f241717g;

    /* renamed from: h, reason: collision with root package name */
    public int f241718h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f241719i = new boolean[6];

    static {
        new ko();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ko parseFrom(byte[] bArr) {
        return (ko) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ko)) {
            return false;
        }
        ko koVar = (ko) fVar;
        return oy0.f.a(this.f241714d, koVar.f241714d) && oy0.f.a(this.f241715e, koVar.f241715e) && oy0.f.a(Boolean.valueOf(this.f241716f), Boolean.valueOf(koVar.f241716f)) && oy0.f.a(this.f241717g, koVar.f241717g) && oy0.f.a(Integer.valueOf(this.f241718h), Integer.valueOf(koVar.f241718h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ko();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f241719i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xd xdVar = this.f241714d;
            if (xdVar != null && zArr[1]) {
                aVar.i(1, xdVar.computeSize());
                this.f241714d.writeFields(aVar);
            }
            String str = this.f241715e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f241716f);
            }
            String str2 = this.f241717g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f241718h);
            }
            return 0;
        }
        if (i16 == 1) {
            xd xdVar2 = this.f241714d;
            if (xdVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, xdVar2.computeSize());
            }
            String str3 = this.f241715e;
            if (str3 != null && zArr[2]) {
                iJ += gl5.a.j(2, str3);
            }
            if (zArr[3]) {
                iJ += gl5.a.a(3, this.f241716f);
            }
            String str4 = this.f241717g;
            if (str4 != null && zArr[4]) {
                iJ += gl5.a.j(4, str4);
            }
            return zArr[5] ? iJ + gl5.a.e(5, this.f241718h) : iJ;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                xd xdVar3 = new xd();
                if (bArr != null && bArr.length > 0) {
                    xdVar3.parseFrom(bArr);
                }
                this.f241714d = xdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241715e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241716f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f241717g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f241718h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
