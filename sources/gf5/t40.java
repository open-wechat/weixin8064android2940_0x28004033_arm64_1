package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes4.dex */
public class t40 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f244522d;

    /* renamed from: e, reason: collision with root package name */
    public long f244523e;

    /* renamed from: f, reason: collision with root package name */
    public long f244524f;

    /* renamed from: g, reason: collision with root package name */
    public long f244525g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244526h = new boolean[6];

    static {
        new t40();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t40)) {
            return false;
        }
        t40 t40Var = (t40) fVar;
        return oy0.f.a(this.BaseRequest, t40Var.BaseRequest) && oy0.f.a(this.f244522d, t40Var.f244522d) && oy0.f.a(Long.valueOf(this.f244523e), Long.valueOf(t40Var.f244523e)) && oy0.f.a(Long.valueOf(this.f244524f), Long.valueOf(t40Var.f244524f)) && oy0.f.a(Long.valueOf(this.f244525g), Long.valueOf(t40Var.f244525g));
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f244526h[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f244526h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f244522d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.h(3, this.f244523e);
            }
            if (zArr[4]) {
                aVar.h(4, this.f244524f);
            }
            if (zArr[5]) {
                aVar.h(5, this.f244525g);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iH = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            String str2 = this.f244522d;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f244523e);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f244524f);
            }
            return zArr[5] ? iH + gl5.a.h(5, this.f244525g) : iH;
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
        }
        if (iIntValue == 2) {
            this.f244522d = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244523e = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f244524f = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f244525g = aVar3.i(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (t40) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f244526h[1] = true;
        return this;
    }
}
