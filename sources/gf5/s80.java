package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class s80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244204d;

    /* renamed from: e, reason: collision with root package name */
    public long f244205e;

    /* renamed from: f, reason: collision with root package name */
    public int f244206f;

    /* renamed from: g, reason: collision with root package name */
    public u80 f244207g;

    /* renamed from: h, reason: collision with root package name */
    public w90 f244208h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244209i = new boolean[6];

    static {
        new s80();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s80)) {
            return false;
        }
        s80 s80Var = (s80) fVar;
        return oy0.f.a(this.f244204d, s80Var.f244204d) && oy0.f.a(Long.valueOf(this.f244205e), Long.valueOf(s80Var.f244205e)) && oy0.f.a(Integer.valueOf(this.f244206f), Integer.valueOf(s80Var.f244206f)) && oy0.f.a(this.f244207g, s80Var.f244207g) && oy0.f.a(this.f244208h, s80Var.f244208h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f244209i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244204d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f244205e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244206f);
            }
            u80 u80Var = this.f244207g;
            if (u80Var != null && zArr[4]) {
                aVar.e(4, u80Var.f244954d);
            }
            w90 w90Var = this.f244208h;
            if (w90Var != null && zArr[5]) {
                aVar.i(5, w90Var.computeSize());
                this.f244208h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244204d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f244205e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f244206f);
            }
            u80 u80Var2 = this.f244207g;
            if (u80Var2 != null && zArr[4]) {
                iE += gl5.a.e(4, u80Var2.f244954d);
            }
            w90 w90Var2 = this.f244208h;
            return (w90Var2 == null || !zArr[5]) ? iE : iE + gl5.a.i(5, w90Var2.computeSize());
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
            this.f244204d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244205e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244206f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            int iG = aVar3.g(iIntValue);
            this.f244207g = iG != 0 ? iG != 1 ? null : u80.STATUS_THUMB : u80.STATUS_MEDIA;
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
            w90 w90Var3 = new w90();
            if (bArr != null && bArr.length > 0) {
                w90Var3.parseFrom(bArr);
            }
            this.f244208h = w90Var3;
        }
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (s80) super.parseFrom(bArr);
    }
}
