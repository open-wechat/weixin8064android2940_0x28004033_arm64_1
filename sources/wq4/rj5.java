package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class rj5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409100d;

    /* renamed from: e, reason: collision with root package name */
    public int f409101e;

    /* renamed from: f, reason: collision with root package name */
    public String f409102f;

    /* renamed from: g, reason: collision with root package name */
    public yb4 f409103g;

    /* renamed from: h, reason: collision with root package name */
    public s2 f409104h;

    /* renamed from: i, reason: collision with root package name */
    public tk3 f409105i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rj5)) {
            return false;
        }
        rj5 rj5Var = (rj5) fVar;
        return oy0.f.a(Integer.valueOf(this.f409100d), Integer.valueOf(rj5Var.f409100d)) && oy0.f.a(Integer.valueOf(this.f409101e), Integer.valueOf(rj5Var.f409101e)) && oy0.f.a(this.f409102f, rj5Var.f409102f) && oy0.f.a(this.f409103g, rj5Var.f409103g) && oy0.f.a(this.f409104h, rj5Var.f409104h) && oy0.f.a(this.f409105i, rj5Var.f409105i);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.rj5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409100d);
            aVar.e(2, this.f409101e);
            String str = this.f409102f;
            if (str != null) {
                aVar.j(3, str);
            }
            yb4 yb4Var = this.f409103g;
            if (yb4Var != null) {
                aVar.i(4, yb4Var.computeSize());
                this.f409103g.writeFields(aVar);
            }
            s2 s2Var = this.f409104h;
            if (s2Var != null) {
                aVar.i(5, s2Var.computeSize());
                this.f409104h.writeFields(aVar);
            }
            tk3 tk3Var = this.f409105i;
            if (tk3Var != null) {
                aVar.i(6, tk3Var.computeSize());
                this.f409105i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409100d) + 0 + gl5.a.e(2, this.f409101e);
            String str2 = this.f409102f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            yb4 yb4Var2 = this.f409103g;
            if (yb4Var2 != null) {
                iE += gl5.a.i(4, yb4Var2.computeSize());
            }
            s2 s2Var2 = this.f409104h;
            if (s2Var2 != null) {
                iE += gl5.a.i(5, s2Var2.computeSize());
            }
            tk3 tk3Var2 = this.f409105i;
            return tk3Var2 != null ? iE + gl5.a.i(6, tk3Var2.computeSize()) : iE;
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
        rj5 rj5Var = (rj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rj5Var.f409100d = aVar3.g(iIntValue);
                return 0;
            case 2:
                rj5Var.f409101e = aVar3.g(iIntValue);
                return 0;
            case 3:
                rj5Var.f409102f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    yb4 yb4Var3 = new yb4();
                    if (bArr != null && bArr.length > 0) {
                        yb4Var3.parseFrom(bArr);
                    }
                    rj5Var.f409103g = yb4Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    s2 s2Var3 = new s2();
                    if (bArr2 != null && bArr2.length > 0) {
                        s2Var3.parseFrom(bArr2);
                    }
                    rj5Var.f409104h = s2Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    tk3 tk3Var3 = new tk3();
                    if (bArr3 != null && bArr3.length > 0) {
                        tk3Var3.parseFrom(bArr3);
                    }
                    rj5Var.f409105i = tk3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
