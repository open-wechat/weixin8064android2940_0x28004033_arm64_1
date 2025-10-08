package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class yb0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f415077d;

    /* renamed from: e, reason: collision with root package name */
    public int f415078e;

    /* renamed from: f, reason: collision with root package name */
    public int f415079f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f415080g;

    /* renamed from: h, reason: collision with root package name */
    public long f415081h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yb0)) {
            return false;
        }
        yb0 yb0Var = (yb0) fVar;
        return oy0.f.a(this.BaseResponse, yb0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f415077d), Integer.valueOf(yb0Var.f415077d)) && oy0.f.a(Integer.valueOf(this.f415078e), Integer.valueOf(yb0Var.f415078e)) && oy0.f.a(Integer.valueOf(this.f415079f), Integer.valueOf(yb0Var.f415079f)) && oy0.f.a(this.f415080g, yb0Var.f415080g) && oy0.f.a(Long.valueOf(this.f415081h), Long.valueOf(yb0Var.f415081h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f415077d);
            aVar.e(3, this.f415078e);
            aVar.e(4, this.f415079f);
            nh5 nh5Var = this.f415080g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f415080g.writeFields(aVar);
            }
            aVar.h(6, this.f415081h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f415077d) + gl5.a.e(3, this.f415078e) + gl5.a.e(4, this.f415079f);
            nh5 nh5Var2 = this.f415080g;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(5, nh5Var2.computeSize());
            }
            return i17 + gl5.a.h(6, this.f415081h);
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
        yb0 yb0Var = (yb0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    yb0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                yb0Var.f415077d = aVar3.g(iIntValue);
                return 0;
            case 3:
                yb0Var.f415078e = aVar3.g(iIntValue);
                return 0;
            case 4:
                yb0Var.f415079f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    yb0Var.f415080g = nh5Var3;
                }
                return 0;
            case 6:
                yb0Var.f415081h = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
