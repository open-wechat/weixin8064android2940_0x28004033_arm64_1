package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ph0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407371d;

    /* renamed from: e, reason: collision with root package name */
    public String f407372e;

    /* renamed from: f, reason: collision with root package name */
    public int f407373f;

    /* renamed from: g, reason: collision with root package name */
    public int f407374g;

    /* renamed from: h, reason: collision with root package name */
    public int f407375h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f407376i;

    static {
        new ph0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ph0)) {
            return false;
        }
        ph0 ph0Var = (ph0) fVar;
        return oy0.f.a(this.BaseRequest, ph0Var.BaseRequest) && oy0.f.a(this.f407371d, ph0Var.f407371d) && oy0.f.a(this.f407372e, ph0Var.f407372e) && oy0.f.a(Integer.valueOf(this.f407373f), Integer.valueOf(ph0Var.f407373f)) && oy0.f.a(Integer.valueOf(this.f407374g), Integer.valueOf(ph0Var.f407374g)) && oy0.f.a(Integer.valueOf(this.f407375h), Integer.valueOf(ph0Var.f407375h)) && oy0.f.a(this.f407376i, ph0Var.f407376i);
    }

    @Override // wq4.df5, wq4.lo3
    public jd getBaseRequest() {
        return this.BaseRequest;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ph0();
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
            String str = this.f407371d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407372e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f407373f);
            aVar.e(5, this.f407374g);
            aVar.e(6, this.f407375h);
            nh5 nh5Var = this.f407376i;
            if (nh5Var != null) {
                aVar.i(7, nh5Var.computeSize());
                this.f407376i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f407371d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f407372e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f407373f) + gl5.a.e(5, this.f407374g) + gl5.a.e(6, this.f407375h);
            nh5 nh5Var2 = this.f407376i;
            return nh5Var2 != null ? iE + gl5.a.i(7, nh5Var2.computeSize()) : iE;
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
                this.f407371d = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f407372e = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f407373f = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f407374g = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f407375h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    this.f407376i = nh5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ph0) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        this.BaseRequest = jdVar;
        return this;
    }
}
