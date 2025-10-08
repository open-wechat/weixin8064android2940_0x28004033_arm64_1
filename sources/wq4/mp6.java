package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class mp6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405095d;

    /* renamed from: e, reason: collision with root package name */
    public long f405096e;

    /* renamed from: f, reason: collision with root package name */
    public int f405097f;

    /* renamed from: g, reason: collision with root package name */
    public int f405098g;

    /* renamed from: h, reason: collision with root package name */
    public int f405099h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mp6)) {
            return false;
        }
        mp6 mp6Var = (mp6) fVar;
        return oy0.f.a(this.BaseResponse, mp6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405095d), Integer.valueOf(mp6Var.f405095d)) && oy0.f.a(Long.valueOf(this.f405096e), Long.valueOf(mp6Var.f405096e)) && oy0.f.a(Integer.valueOf(this.f405097f), Integer.valueOf(mp6Var.f405097f)) && oy0.f.a(Integer.valueOf(this.f405098g), Integer.valueOf(mp6Var.f405098g)) && oy0.f.a(Integer.valueOf(this.f405099h), Integer.valueOf(mp6Var.f405099h));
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
            aVar.e(2, this.f405095d);
            aVar.h(3, this.f405096e);
            aVar.e(4, this.f405097f);
            aVar.e(5, this.f405098g);
            aVar.e(6, this.f405099h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405095d) + gl5.a.h(3, this.f405096e) + gl5.a.e(4, this.f405097f) + gl5.a.e(5, this.f405098g) + gl5.a.e(6, this.f405099h);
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
        mp6 mp6Var = (mp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    mp6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                mp6Var.f405095d = aVar3.g(iIntValue);
                return 0;
            case 3:
                mp6Var.f405096e = aVar3.i(iIntValue);
                return 0;
            case 4:
                mp6Var.f405097f = aVar3.g(iIntValue);
                return 0;
            case 5:
                mp6Var.f405098g = aVar3.g(iIntValue);
                return 0;
            case 6:
                mp6Var.f405099h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
