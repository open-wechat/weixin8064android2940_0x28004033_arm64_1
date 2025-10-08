package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class fa3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398918d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f398919e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f398920f;

    /* renamed from: g, reason: collision with root package name */
    public int f398921g;

    /* renamed from: h, reason: collision with root package name */
    public int f398922h;

    static {
        new fa3();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fa3)) {
            return false;
        }
        fa3 fa3Var = (fa3) fVar;
        return oy0.f.a(this.BaseResponse, fa3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f398918d), Integer.valueOf(fa3Var.f398918d)) && oy0.f.a(this.f398919e, fa3Var.f398919e) && oy0.f.a(this.f398920f, fa3Var.f398920f) && oy0.f.a(Integer.valueOf(this.f398921g), Integer.valueOf(fa3Var.f398921g)) && oy0.f.a(Integer.valueOf(this.f398922h), Integer.valueOf(fa3Var.f398922h));
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fa3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398919e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f398918d);
            aVar.g(3, 8, linkedList);
            String str = this.f398920f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f398921g);
            aVar.e(6, this.f398922h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398918d) + gl5.a.g(3, 8, linkedList);
            String str2 = this.f398920f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.e(5, this.f398921g) + gl5.a.e(6, this.f398922h);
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
                    this.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                this.f398918d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    hn4 hn4Var = new hn4();
                    if (bArr2 != null && bArr2.length > 0) {
                        hn4Var.parseFrom(bArr2);
                    }
                    linkedList.add(hn4Var);
                }
                return 0;
            case 4:
                this.f398920f = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f398921g = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f398922h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (fa3) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
