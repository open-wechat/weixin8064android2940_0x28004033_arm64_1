package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f416066d;

    /* renamed from: e, reason: collision with root package name */
    public double f416067e;

    /* renamed from: f, reason: collision with root package name */
    public String f416068f;

    /* renamed from: g, reason: collision with root package name */
    public vw3 f416069g;

    /* renamed from: h, reason: collision with root package name */
    public long f416070h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zj6)) {
            return false;
        }
        zj6 zj6Var = (zj6) fVar;
        return oy0.f.a(Long.valueOf(this.f416066d), Long.valueOf(zj6Var.f416066d)) && oy0.f.a(Double.valueOf(this.f416067e), Double.valueOf(zj6Var.f416067e)) && oy0.f.a(this.f416068f, zj6Var.f416068f) && oy0.f.a(this.f416069g, zj6Var.f416069g) && oy0.f.a(Long.valueOf(this.f416070h), Long.valueOf(zj6Var.f416070h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f416066d);
            aVar.c(2, this.f416067e);
            String str = this.f416068f;
            if (str != null) {
                aVar.j(3, str);
            }
            vw3 vw3Var = this.f416069g;
            if (vw3Var != null) {
                aVar.i(4, vw3Var.computeSize());
                this.f416069g.writeFields(aVar);
            }
            aVar.h(5, this.f416070h);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f416066d) + 0 + gl5.a.c(2, this.f416067e);
            String str2 = this.f416068f;
            if (str2 != null) {
                iH += gl5.a.j(3, str2);
            }
            vw3 vw3Var2 = this.f416069g;
            if (vw3Var2 != null) {
                iH += gl5.a.i(4, vw3Var2.computeSize());
            }
            return iH + gl5.a.h(5, this.f416070h);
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
        zj6 zj6Var = (zj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zj6Var.f416066d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            zj6Var.f416067e = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zj6Var.f416068f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            zj6Var.f416070h = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            vw3 vw3Var3 = new vw3();
            if (bArr != null && bArr.length > 0) {
                vw3Var3.parseFrom(bArr);
            }
            zj6Var.f416069g = vw3Var3;
        }
        return 0;
    }
}
