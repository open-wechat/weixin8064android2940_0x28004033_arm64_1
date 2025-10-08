package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class wz4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413859d;

    /* renamed from: e, reason: collision with root package name */
    public String f413860e;

    /* renamed from: f, reason: collision with root package name */
    public String f413861f;

    /* renamed from: g, reason: collision with root package name */
    public int f413862g;

    /* renamed from: h, reason: collision with root package name */
    public String f413863h;

    /* renamed from: i, reason: collision with root package name */
    public int f413864i;

    static {
        new wz4();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wz4)) {
            return false;
        }
        wz4 wz4Var = (wz4) fVar;
        return oy0.f.a(this.BaseRequest, wz4Var.BaseRequest) && oy0.f.a(this.f413859d, wz4Var.f413859d) && oy0.f.a(this.f413860e, wz4Var.f413860e) && oy0.f.a(this.f413861f, wz4Var.f413861f) && oy0.f.a(Integer.valueOf(this.f413862g), Integer.valueOf(wz4Var.f413862g)) && oy0.f.a(this.f413863h, wz4Var.f413863h) && oy0.f.a(Integer.valueOf(this.f413864i), Integer.valueOf(wz4Var.f413864i));
    }

    @Override // wq4.df5, wq4.lo3
    public jd getBaseRequest() {
        return this.BaseRequest;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wz4();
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
            String str = this.f413859d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413860e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413861f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f413862g);
            String str4 = this.f413863h;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f413864i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f413859d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f413860e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f413861f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            int iE = i17 + gl5.a.e(5, this.f413862g);
            String str8 = this.f413863h;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            return iE + gl5.a.e(8, this.f413864i);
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
        switch (iIntValue) {
            case 1:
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
            case 2:
                this.f413859d = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f413860e = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f413861f = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f413862g = aVar3.g(iIntValue);
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                this.f413863h = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f413864i = aVar3.g(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (wz4) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        this.BaseRequest = jdVar;
        return this;
    }
}
