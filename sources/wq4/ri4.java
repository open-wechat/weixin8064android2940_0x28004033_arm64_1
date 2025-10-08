package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ri4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409077d;

    /* renamed from: e, reason: collision with root package name */
    public int f409078e;

    /* renamed from: f, reason: collision with root package name */
    public String f409079f;

    static {
        new ri4();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ri4)) {
            return false;
        }
        ri4 ri4Var = (ri4) fVar;
        return oy0.f.a(this.BaseRequest, ri4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f409077d), Integer.valueOf(ri4Var.f409077d)) && oy0.f.a(Integer.valueOf(this.f409078e), Integer.valueOf(ri4Var.f409078e)) && oy0.f.a(this.f409079f, ri4Var.f409079f);
    }

    @Override // wq4.df5, wq4.lo3
    public jd getBaseRequest() {
        return this.BaseRequest;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ri4();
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
            aVar.e(2, this.f409077d);
            aVar.e(3, this.f409078e);
            String str = this.f409079f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409077d) + gl5.a.e(3, this.f409078e);
            String str2 = this.f409079f;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f409077d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                this.f409078e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f409079f = aVar3.k(iIntValue);
            return 0;
        }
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

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ri4) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        this.BaseRequest = jdVar;
        return this;
    }
}
