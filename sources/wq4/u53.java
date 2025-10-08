package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u53 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f411336d;

    /* renamed from: e, reason: collision with root package name */
    public int f411337e;

    /* renamed from: f, reason: collision with root package name */
    public int f411338f;

    /* renamed from: g, reason: collision with root package name */
    public int f411339g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f411340h;

    /* renamed from: i, reason: collision with root package name */
    public String f411341i;

    /* renamed from: m, reason: collision with root package name */
    public long f411342m;

    static {
        new u53();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u53)) {
            return false;
        }
        u53 u53Var = (u53) fVar;
        return oy0.f.a(this.BaseRequest, u53Var.BaseRequest) && oy0.f.a(this.f411336d, u53Var.f411336d) && oy0.f.a(Integer.valueOf(this.f411337e), Integer.valueOf(u53Var.f411337e)) && oy0.f.a(Integer.valueOf(this.f411338f), Integer.valueOf(u53Var.f411338f)) && oy0.f.a(Integer.valueOf(this.f411339g), Integer.valueOf(u53Var.f411339g)) && oy0.f.a(this.f411340h, u53Var.f411340h) && oy0.f.a(this.f411341i, u53Var.f411341i) && oy0.f.a(Long.valueOf(this.f411342m), Long.valueOf(u53Var.f411342m));
    }

    @Override // wq4.df5, wq4.lo3
    public jd getBaseRequest() {
        return this.BaseRequest;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u53();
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
            nh5 nh5Var = this.f411336d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f411336d.writeFields(aVar);
            }
            aVar.e(3, this.f411337e);
            aVar.e(4, this.f411338f);
            aVar.e(5, this.f411339g);
            nh5 nh5Var2 = this.f411340h;
            if (nh5Var2 != null) {
                aVar.i(6, nh5Var2.computeSize());
                this.f411340h.writeFields(aVar);
            }
            String str = this.f411341i;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.h(8, this.f411342m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var3 = this.f411336d;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(2, nh5Var3.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f411337e) + gl5.a.e(4, this.f411338f) + gl5.a.e(5, this.f411339g);
            nh5 nh5Var4 = this.f411340h;
            if (nh5Var4 != null) {
                iE += gl5.a.i(6, nh5Var4.computeSize());
            }
            String str2 = this.f411341i;
            if (str2 != null) {
                iE += gl5.a.j(7, str2);
            }
            return iE + gl5.a.h(8, this.f411342m);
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
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    this.f411336d = nh5Var5;
                }
                return 0;
            case 3:
                this.f411337e = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f411338f = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f411339g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    this.f411340h = nh5Var6;
                }
                return 0;
            case 7:
                this.f411341i = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f411342m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (u53) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        this.BaseRequest = jdVar;
        return this;
    }
}
