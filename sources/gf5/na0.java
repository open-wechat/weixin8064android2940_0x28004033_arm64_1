package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class na0 extends yf5 {

    /* renamed from: g, reason: collision with root package name */
    public static final na0 f242712g = new na0();

    /* renamed from: e, reason: collision with root package name */
    public String f242714e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f242713d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242715f = new boolean[4];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof na0)) {
            return false;
        }
        na0 na0Var = (na0) fVar;
        return oy0.f.a(this.BaseResponse, na0Var.BaseResponse) && oy0.f.a(this.f242713d, na0Var.f242713d) && oy0.f.a(this.f242714e, na0Var.f242714e);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f242715f[1] ? this.BaseResponse : new wq4.kd();
    }

    public String getText() {
        return this.f242715f[3] ? this.f242714e : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new na0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242713d;
        boolean[] zArr = this.f242715f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            String str = this.f242714e;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 1, linkedList);
            String str2 = this.f242714e;
            return (str2 == null || !zArr[3]) ? iG : iG + gl5.a.j(3, str2);
        }
        if (i16 == 2) {
            linkedList.clear();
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                linkedList.add(aVar3.k(iIntValue));
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f242714e = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            wq4.kd kdVar3 = new wq4.kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            this.BaseResponse = kdVar3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (na0) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f242715f[1] = true;
        return this;
    }
}
