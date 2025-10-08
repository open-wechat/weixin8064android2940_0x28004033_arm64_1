package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f240562d;

    /* renamed from: e */
    public x5 f240563e;

    /* renamed from: f */
    public String f240564f;

    /* renamed from: g */
    public String f240565g;

    /* renamed from: h */
    public String f240566h;

    /* renamed from: i */
    public final boolean[] f240567i = new boolean[6];

    static {
        new h50();
    }

    public x5 b() {
        return this.f240567i[2] ? this.f240563e : new x5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c */
    public h50 parseFrom(byte[] bArr) {
        return (h50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h50)) {
            return false;
        }
        h50 h50Var = (h50) fVar;
        return oy0.f.a(Long.valueOf(this.f240562d), Long.valueOf(h50Var.f240562d)) && oy0.f.a(this.f240563e, h50Var.f240563e) && oy0.f.a(this.f240564f, h50Var.f240564f) && oy0.f.a(this.f240565g, h50Var.f240565g) && oy0.f.a(this.f240566h, h50Var.f240566h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240567i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f240562d);
            }
            x5 x5Var = this.f240563e;
            if (x5Var != null && zArr[2]) {
                aVar.i(2, x5Var.computeSize());
                this.f240563e.writeFields(aVar);
            }
            String str = this.f240564f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f240565g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f240566h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f240562d) : 0;
            x5 x5Var2 = this.f240563e;
            if (x5Var2 != null && zArr[2]) {
                iH += gl5.a.i(2, x5Var2.computeSize());
            }
            String str4 = this.f240564f;
            if (str4 != null && zArr[3]) {
                iH += gl5.a.j(3, str4);
            }
            String str5 = this.f240565g;
            if (str5 != null && zArr[4]) {
                iH += gl5.a.j(4, str5);
            }
            String str6 = this.f240566h;
            return (str6 == null || !zArr[5]) ? iH : iH + gl5.a.j(5, str6);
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
            this.f240562d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f240564f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f240565g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f240566h = aVar3.k(iIntValue);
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
            this.f240563e = x5Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
