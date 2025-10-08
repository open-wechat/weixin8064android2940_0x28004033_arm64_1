package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ua0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f244966d;

    /* renamed from: e */
    public kb0 f244967e;

    /* renamed from: f */
    public hc0 f244968f;

    /* renamed from: g */
    public String f244969g;

    /* renamed from: h */
    public final boolean[] f244970h = new boolean[5];

    static {
        new ua0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ua0)) {
            return false;
        }
        ua0 ua0Var = (ua0) fVar;
        return oy0.f.a(Integer.valueOf(this.f244966d), Integer.valueOf(ua0Var.f244966d)) && oy0.f.a(this.f244967e, ua0Var.f244967e) && oy0.f.a(this.f244968f, ua0Var.f244968f) && oy0.f.a(this.f244969g, ua0Var.f244969g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ua0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244970h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244966d);
            }
            kb0 kb0Var = this.f244967e;
            if (kb0Var != null && zArr[2]) {
                aVar.i(2, kb0Var.computeSize());
                this.f244967e.writeFields(aVar);
            }
            hc0 hc0Var = this.f244968f;
            if (hc0Var != null && zArr[3]) {
                aVar.i(3, hc0Var.computeSize());
                this.f244968f.writeFields(aVar);
            }
            String str = this.f244969g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244966d) : 0;
            kb0 kb0Var2 = this.f244967e;
            if (kb0Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, kb0Var2.computeSize());
            }
            hc0 hc0Var2 = this.f244968f;
            if (hc0Var2 != null && zArr[3]) {
                iE += gl5.a.i(3, hc0Var2.computeSize());
            }
            String str2 = this.f244969g;
            return (str2 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str2);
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
            this.f244966d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                kb0 kb0Var3 = new kb0();
                if (bArr != null && bArr.length > 0) {
                    kb0Var3.parseFrom(bArr);
                }
                this.f244967e = kb0Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            this.f244969g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            hc0 hc0Var3 = new hc0();
            if (bArr2 != null && bArr2.length > 0) {
                hc0Var3.parseFrom(bArr2);
            }
            this.f244968f = hc0Var3;
        }
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ua0) super.parseFrom(bArr);
    }
}
