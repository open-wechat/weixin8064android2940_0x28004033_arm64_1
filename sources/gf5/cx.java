package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes9.dex */
public class cx extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239094d;

    /* renamed from: e, reason: collision with root package name */
    public d1 f239095e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f239097g;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f239096f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239098h = new boolean[7];

    static {
        new cx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cx parseFrom(byte[] bArr) {
        return (cx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cx)) {
            return false;
        }
        cx cxVar = (cx) fVar;
        return oy0.f.a(this.BaseResponse, cxVar.BaseResponse) && oy0.f.a(this.f239094d, cxVar.f239094d) && oy0.f.a(this.f239095e, cxVar.f239095e) && oy0.f.a(this.f239096f, cxVar.f239096f) && oy0.f.a(Boolean.valueOf(this.f239097g), Boolean.valueOf(cxVar.f239097g));
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f239098h[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239096f;
        boolean[] zArr = this.f239098h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f239094d;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            d1 d1Var = this.f239095e;
            if (d1Var != null && zArr[4]) {
                aVar.i(4, d1Var.computeSize());
                this.f239095e.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList);
            if (zArr[6]) {
                aVar.a(6, this.f239097g);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239094d;
            if (gVar2 != null && zArr[2]) {
                i17 += gl5.a.b(2, gVar2);
            }
            d1 d1Var2 = this.f239095e;
            if (d1Var2 != null && zArr[4]) {
                i17 += gl5.a.i(4, d1Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(5, 8, linkedList);
            return zArr[6] ? iG + gl5.a.a(6, this.f239097g) : iG;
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
            this.f239094d = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                d1 d1Var3 = new d1();
                if (bArr2 != null && bArr2.length > 0) {
                    d1Var3.parseFrom(bArr2);
                }
                this.f239095e = d1Var3;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            if (iIntValue != 6) {
                return -1;
            }
            this.f239097g = aVar3.c(iIntValue);
            zArr[6] = true;
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            e1 e1Var = new e1();
            if (bArr3 != null && bArr3.length > 0) {
                e1Var.parseFrom(bArr3);
            }
            linkedList.add(e1Var);
        }
        zArr[5] = true;
        return 0;
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f239098h[1] = true;
        return this;
    }
}
