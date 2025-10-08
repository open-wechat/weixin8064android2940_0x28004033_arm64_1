package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class b9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f238522d;

    /* renamed from: e, reason: collision with root package name */
    public String f238523e;

    /* renamed from: f, reason: collision with root package name */
    public xd f238524f;

    /* renamed from: g, reason: collision with root package name */
    public int f238525g;

    /* renamed from: h, reason: collision with root package name */
    public String f238526h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238527i = new boolean[6];

    static {
        new b9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b9 parseFrom(byte[] bArr) {
        return (b9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b9)) {
            return false;
        }
        b9 b9Var = (b9) fVar;
        return oy0.f.a(Long.valueOf(this.f238522d), Long.valueOf(b9Var.f238522d)) && oy0.f.a(this.f238523e, b9Var.f238523e) && oy0.f.a(this.f238524f, b9Var.f238524f) && oy0.f.a(Integer.valueOf(this.f238525g), Integer.valueOf(b9Var.f238525g)) && oy0.f.a(this.f238526h, b9Var.f238526h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238527i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238522d);
            }
            String str = this.f238523e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            xd xdVar = this.f238524f;
            if (xdVar != null && zArr[3]) {
                aVar.i(3, xdVar.computeSize());
                this.f238524f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238525g);
            }
            String str2 = this.f238526h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f238522d) : 0;
            String str3 = this.f238523e;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            xd xdVar2 = this.f238524f;
            if (xdVar2 != null && zArr[3]) {
                iH += gl5.a.i(3, xdVar2.computeSize());
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f238525g);
            }
            String str4 = this.f238526h;
            return (str4 == null || !zArr[5]) ? iH : iH + gl5.a.j(5, str4);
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
            this.f238522d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238523e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f238525g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f238526h = aVar3.k(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            xd xdVar3 = new xd();
            if (bArr != null && bArr.length > 0) {
                xdVar3.parseFrom(bArr);
            }
            this.f238524f = xdVar3;
        }
        zArr[3] = true;
        return 0;
    }
}
