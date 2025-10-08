package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes4.dex */
public class x40 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f246002d;

    /* renamed from: e, reason: collision with root package name */
    public int f246003e;

    /* renamed from: f, reason: collision with root package name */
    public String f246004f;

    /* renamed from: g, reason: collision with root package name */
    public int f246005g;

    /* renamed from: h, reason: collision with root package name */
    public int f246006h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f246007i = new boolean[7];

    static {
        new x40();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x40)) {
            return false;
        }
        x40 x40Var = (x40) fVar;
        return oy0.f.a(this.BaseRequest, x40Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f246002d), Long.valueOf(x40Var.f246002d)) && oy0.f.a(Integer.valueOf(this.f246003e), Integer.valueOf(x40Var.f246003e)) && oy0.f.a(this.f246004f, x40Var.f246004f) && oy0.f.a(Integer.valueOf(this.f246005g), Integer.valueOf(x40Var.f246005g)) && oy0.f.a(Integer.valueOf(this.f246006h), Integer.valueOf(x40Var.f246006h));
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f246007i[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f246007i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f246002d);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246003e);
            }
            String str = this.f246004f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246005g);
            }
            if (zArr[6]) {
                aVar.e(6, this.f246006h);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f246002d);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246003e);
            }
            String str2 = this.f246004f;
            if (str2 != null && zArr[4]) {
                iE += gl5.a.j(4, str2);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f246005g);
            }
            return zArr[6] ? iE + gl5.a.e(6, this.f246006h) : iE;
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
                this.f246002d = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246003e = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246004f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246005g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246006h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (x40) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f246007i[1] = true;
        return this;
    }
}
