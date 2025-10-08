package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ry extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409391d;

    /* renamed from: e, reason: collision with root package name */
    public int f409392e;

    /* renamed from: f, reason: collision with root package name */
    public int f409393f;

    /* renamed from: g, reason: collision with root package name */
    public int f409394g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ry)) {
            return false;
        }
        ry ryVar = (ry) fVar;
        return oy0.f.a(this.BaseResponse, ryVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409391d), Integer.valueOf(ryVar.f409391d)) && oy0.f.a(Integer.valueOf(this.f409392e), Integer.valueOf(ryVar.f409392e)) && oy0.f.a(Integer.valueOf(this.f409393f), Integer.valueOf(ryVar.f409393f)) && oy0.f.a(Integer.valueOf(this.f409394g), Integer.valueOf(ryVar.f409394g));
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
            aVar.e(2, this.f409391d);
            aVar.e(3, this.f409392e);
            aVar.e(4, this.f409393f);
            aVar.e(5, this.f409394g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409391d) + gl5.a.e(3, this.f409392e) + gl5.a.e(4, this.f409393f) + gl5.a.e(5, this.f409394g);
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
        ry ryVar = (ry) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                ryVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ryVar.f409391d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ryVar.f409392e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ryVar.f409393f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        ryVar.f409394g = aVar3.g(iIntValue);
        return 0;
    }
}
