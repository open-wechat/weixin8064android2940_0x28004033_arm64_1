package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes4.dex */
public class v40 extends df5 {

    /* renamed from: d */
    public String f245248d;

    /* renamed from: e */
    public String f245249e;

    /* renamed from: f */
    public long f245250f;

    /* renamed from: g */
    public long f245251g;

    /* renamed from: h */
    public final boolean[] f245252h = new boolean[7];

    /* renamed from: q2 */
    public int f245253q2;

    static {
        new v40();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v40)) {
            return false;
        }
        v40 v40Var = (v40) fVar;
        return oy0.f.a(this.BaseRequest, v40Var.BaseRequest) && oy0.f.a(this.f245248d, v40Var.f245248d) && oy0.f.a(this.f245249e, v40Var.f245249e) && oy0.f.a(Long.valueOf(this.f245250f), Long.valueOf(v40Var.f245250f)) && oy0.f.a(Long.valueOf(this.f245251g), Long.valueOf(v40Var.f245251g)) && oy0.f.a(Integer.valueOf(this.f245253q2), Integer.valueOf(v40Var.f245253q2));
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f245252h[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f245252h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f245248d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f245249e;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.h(4, this.f245250f);
            }
            if (zArr[5]) {
                aVar.h(5, this.f245251g);
            }
            if (zArr[6]) {
                aVar.e(6, this.f245253q2);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iH = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            String str3 = this.f245248d;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f245249e;
            if (str4 != null && zArr[3]) {
                iH += gl5.a.j(3, str4);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f245250f);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f245251g);
            }
            return zArr[6] ? iH + gl5.a.e(6, this.f245253q2) : iH;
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
                this.f245248d = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245249e = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245250f = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245251g = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245253q2 = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (v40) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f245252h[1] = true;
        return this;
    }
}
