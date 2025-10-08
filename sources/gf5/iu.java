package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes4.dex */
public class iu extends yf5 {

    /* renamed from: h, reason: collision with root package name */
    public static final iu f241103h = new iu();

    /* renamed from: e, reason: collision with root package name */
    public String f241105e;

    /* renamed from: f, reason: collision with root package name */
    public x5 f241106f;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f241104d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241107g = new boolean[5];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iu)) {
            return false;
        }
        iu iuVar = (iu) fVar;
        return oy0.f.a(this.BaseResponse, iuVar.BaseResponse) && oy0.f.a(this.f241104d, iuVar.f241104d) && oy0.f.a(this.f241105e, iuVar.f241105e) && oy0.f.a(this.f241106f, iuVar.f241106f);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f241107g[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new iu();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241104d;
        boolean[] zArr = this.f241107g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f241105e;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            x5 x5Var = this.f241106f;
            if (x5Var != null && zArr[4]) {
                aVar.i(4, x5Var.computeSize());
                this.f241106f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            String str2 = this.f241105e;
            if (str2 != null && zArr[3]) {
                iG += gl5.a.j(3, str2);
            }
            x5 x5Var2 = this.f241106f;
            return (x5Var2 == null || !zArr[4]) ? iG : iG + gl5.a.i(4, x5Var2.computeSize());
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
        if (iIntValue == 1) {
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
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                hu huVar = new hu();
                if (bArr2 != null && bArr2.length > 0) {
                    huVar.parseFrom(bArr2);
                }
                linkedList.add(huVar);
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241105e = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            x5 x5Var3 = new x5();
            if (bArr3 != null && bArr3.length > 0) {
                x5Var3.parseFrom(bArr3);
            }
            this.f241106f = x5Var3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (iu) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f241107g[1] = true;
        return this;
    }
}
