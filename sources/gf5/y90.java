package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class y90 extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final y90 f246341m = new y90();

    /* renamed from: d, reason: collision with root package name */
    public boolean f246342d;

    /* renamed from: e, reason: collision with root package name */
    public int f246343e;

    /* renamed from: f, reason: collision with root package name */
    public String f246344f;

    /* renamed from: g, reason: collision with root package name */
    public jd0 f246345g;

    /* renamed from: h, reason: collision with root package name */
    public k90 f246346h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f246347i = new boolean[6];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y90)) {
            return false;
        }
        y90 y90Var = (y90) fVar;
        return oy0.f.a(Boolean.valueOf(this.f246342d), Boolean.valueOf(y90Var.f246342d)) && oy0.f.a(Integer.valueOf(this.f246343e), Integer.valueOf(y90Var.f246343e)) && oy0.f.a(this.f246344f, y90Var.f246344f) && oy0.f.a(this.f246345g, y90Var.f246345g) && oy0.f.a(this.f246346h, y90Var.f246346h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246347i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f246342d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246343e);
            }
            String str = this.f246344f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            jd0 jd0Var = this.f246345g;
            if (jd0Var != null && zArr[4]) {
                aVar.e(4, jd0Var.f241308d);
            }
            k90 k90Var = this.f246346h;
            if (k90Var != null && zArr[5]) {
                aVar.i(5, k90Var.computeSize());
                this.f246346h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f246342d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f246343e);
            }
            String str2 = this.f246344f;
            if (str2 != null && zArr[3]) {
                iA += gl5.a.j(3, str2);
            }
            jd0 jd0Var2 = this.f246345g;
            if (jd0Var2 != null && zArr[4]) {
                iA += gl5.a.e(4, jd0Var2.f241308d);
            }
            k90 k90Var2 = this.f246346h;
            return (k90Var2 == null || !zArr[5]) ? iA : iA + gl5.a.i(5, k90Var2.computeSize());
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
            this.f246342d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246343e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246344f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            int iG = aVar3.g(iIntValue);
            this.f246345g = iG != 0 ? iG != 1 ? iG != 2 ? null : jd0.StatusXmlDelete : jd0.StatusXmlUpdateExtInfo : jd0.StatusXmlUpdateNone;
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            k90 k90Var3 = new k90();
            if (bArr != null && bArr.length > 0) {
                k90Var3.parseFrom(bArr);
            }
            this.f246346h = k90Var3;
        }
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (y90) super.parseFrom(bArr);
    }
}
