package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class y4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414881d;

    /* renamed from: e, reason: collision with root package name */
    public long f414882e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f414883f;

    /* renamed from: g, reason: collision with root package name */
    public x4 f414884g;

    /* renamed from: h, reason: collision with root package name */
    public int f414885h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y4)) {
            return false;
        }
        y4 y4Var = (y4) fVar;
        return oy0.f.a(Integer.valueOf(this.f414881d), Integer.valueOf(y4Var.f414881d)) && oy0.f.a(Long.valueOf(this.f414882e), Long.valueOf(y4Var.f414882e)) && oy0.f.a(this.f414883f, y4Var.f414883f) && oy0.f.a(this.f414884g, y4Var.f414884g) && oy0.f.a(Integer.valueOf(this.f414885h), Integer.valueOf(y4Var.f414885h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414881d);
            aVar.h(2, this.f414882e);
            nh5 nh5Var = this.f414883f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f414883f.writeFields(aVar);
            }
            x4 x4Var = this.f414884g;
            if (x4Var != null) {
                aVar.i(4, x4Var.computeSize());
                this.f414884g.writeFields(aVar);
            }
            aVar.e(5, this.f414885h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414881d) + 0 + gl5.a.h(2, this.f414882e);
            nh5 nh5Var2 = this.f414883f;
            if (nh5Var2 != null) {
                iE += gl5.a.i(3, nh5Var2.computeSize());
            }
            x4 x4Var2 = this.f414884g;
            if (x4Var2 != null) {
                iE += gl5.a.i(4, x4Var2.computeSize());
            }
            return iE + gl5.a.e(5, this.f414885h);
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
        y4 y4Var = (y4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y4Var.f414881d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            y4Var.f414882e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                nh5 nh5Var3 = new nh5();
                if (bArr != null && bArr.length > 0) {
                    nh5Var3.b(bArr);
                }
                y4Var.f414883f = nh5Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            y4Var.f414885h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            x4 x4Var3 = new x4();
            if (bArr2 != null && bArr2.length > 0) {
                x4Var3.parseFrom(bArr2);
            }
            y4Var.f414884g = x4Var3;
        }
        return 0;
    }
}
