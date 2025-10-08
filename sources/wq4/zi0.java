package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zi0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f416033d;

    /* renamed from: e, reason: collision with root package name */
    public int f416034e;

    /* renamed from: f, reason: collision with root package name */
    public int f416035f;

    /* renamed from: g, reason: collision with root package name */
    public int f416036g;

    static {
        new zi0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zi0)) {
            return false;
        }
        zi0 zi0Var = (zi0) fVar;
        return oy0.f.a(this.BaseRequest, zi0Var.BaseRequest) && oy0.f.a(this.f416033d, zi0Var.f416033d) && oy0.f.a(Integer.valueOf(this.f416034e), Integer.valueOf(zi0Var.f416034e)) && oy0.f.a(Integer.valueOf(this.f416035f), Integer.valueOf(zi0Var.f416035f)) && oy0.f.a(Integer.valueOf(this.f416036g), Integer.valueOf(zi0Var.f416036g));
    }

    @Override // wq4.df5, wq4.lo3
    public jd getBaseRequest() {
        return this.BaseRequest;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zi0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f416033d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f416034e);
            aVar.e(4, this.f416035f);
            aVar.e(5, this.f416036g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f416033d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.e(3, this.f416034e) + gl5.a.e(4, this.f416035f) + gl5.a.e(5, this.f416036g);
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                this.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            this.f416033d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f416034e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f416035f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f416036g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (zi0) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        this.BaseRequest = jdVar;
        return this;
    }
}
