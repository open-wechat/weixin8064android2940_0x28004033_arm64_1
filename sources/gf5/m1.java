package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes8.dex */
public class m1 extends df5 {

    /* renamed from: d */
    public int f242143d;

    /* renamed from: f */
    public String f242145f;

    /* renamed from: g */
    public String f242146g;

    /* renamed from: h */
    public int f242147h;

    /* renamed from: i */
    public long f242148i;

    /* renamed from: m */
    public String f242149m;

    /* renamed from: e */
    public LinkedList f242144e = new LinkedList();

    /* renamed from: n */
    public final boolean[] f242150n = new boolean[9];

    static {
        new m1();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) fVar;
        return oy0.f.a(this.BaseRequest, m1Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f242143d), Integer.valueOf(m1Var.f242143d)) && oy0.f.a(this.f242144e, m1Var.f242144e) && oy0.f.a(this.f242145f, m1Var.f242145f) && oy0.f.a(this.f242146g, m1Var.f242146g) && oy0.f.a(Integer.valueOf(this.f242147h), Integer.valueOf(m1Var.f242147h)) && oy0.f.a(Long.valueOf(this.f242148i), Long.valueOf(m1Var.f242148i)) && oy0.f.a(this.f242149m, m1Var.f242149m);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f242150n[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f242150n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242143d);
            }
            aVar.g(3, 8, this.f242144e);
            String str = this.f242145f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f242146g;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            if (zArr[6]) {
                aVar.e(6, this.f242147h);
            }
            if (zArr[7]) {
                aVar.h(7, this.f242148i);
            }
            String str3 = this.f242149m;
            if (str3 != null && zArr[8]) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242143d);
            }
            int iG = iE + gl5.a.g(3, 8, this.f242144e);
            String str4 = this.f242145f;
            if (str4 != null && zArr[4]) {
                iG += gl5.a.j(4, str4);
            }
            String str5 = this.f242146g;
            if (str5 != null && zArr[5]) {
                iG += gl5.a.j(5, str5);
            }
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f242147h);
            }
            if (zArr[7]) {
                iG += gl5.a.h(7, this.f242148i);
            }
            String str6 = this.f242149m;
            return (str6 == null || !zArr[8]) ? iG : iG + gl5.a.j(8, str6);
        }
        if (i16 == 2) {
            this.f242144e.clear();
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
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wq4.jd jdVar3 = new wq4.jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    this.BaseRequest = jdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f242143d = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    k3 k3Var = new k3();
                    if (bArr2 != null && bArr2.length > 0) {
                        k3Var.parseFrom(bArr2);
                    }
                    this.f242144e.add(k3Var);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f242145f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242146g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242147h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242148i = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242149m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (m1) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f242150n[1] = true;
        return this;
    }
}
