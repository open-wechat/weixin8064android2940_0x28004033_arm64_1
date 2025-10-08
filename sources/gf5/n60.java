package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f242661d;

    /* renamed from: e, reason: collision with root package name */
    public String f242662e;

    /* renamed from: f, reason: collision with root package name */
    public String f242663f;

    /* renamed from: g, reason: collision with root package name */
    public x5 f242664g;

    /* renamed from: h, reason: collision with root package name */
    public int f242665h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f242666i = new boolean[6];

    static {
        new n60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n60 parseFrom(byte[] bArr) {
        return (n60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) fVar;
        return oy0.f.a(Long.valueOf(this.f242661d), Long.valueOf(n60Var.f242661d)) && oy0.f.a(this.f242662e, n60Var.f242662e) && oy0.f.a(this.f242663f, n60Var.f242663f) && oy0.f.a(this.f242664g, n60Var.f242664g) && oy0.f.a(Integer.valueOf(this.f242665h), Integer.valueOf(n60Var.f242665h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242666i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f242661d);
            }
            String str = this.f242662e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f242663f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            x5 x5Var = this.f242664g;
            if (x5Var != null && zArr[4]) {
                aVar.i(4, x5Var.computeSize());
                this.f242664g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f242665h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f242661d) : 0;
            String str3 = this.f242662e;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f242663f;
            if (str4 != null && zArr[3]) {
                iH += gl5.a.j(3, str4);
            }
            x5 x5Var2 = this.f242664g;
            if (x5Var2 != null && zArr[4]) {
                iH += gl5.a.i(4, x5Var2.computeSize());
            }
            return zArr[5] ? iH + gl5.a.e(5, this.f242665h) : iH;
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
            this.f242661d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242662e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242663f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            this.f242665h = aVar3.g(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            x5 x5Var3 = new x5();
            if (bArr != null && bArr.length > 0) {
                x5Var3.parseFrom(bArr);
            }
            this.f242664g = x5Var3;
        }
        zArr[4] = true;
        return 0;
    }
}
