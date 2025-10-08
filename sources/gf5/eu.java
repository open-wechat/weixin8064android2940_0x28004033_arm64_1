package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes4.dex */
public class eu extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f239719d;

    /* renamed from: e, reason: collision with root package name */
    public int f239720e;

    /* renamed from: f, reason: collision with root package name */
    public int f239721f;

    /* renamed from: g, reason: collision with root package name */
    public int f239722g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239723h = new boolean[6];

    static {
        new eu();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eu)) {
            return false;
        }
        eu euVar = (eu) fVar;
        return oy0.f.a(this.BaseRequest, euVar.BaseRequest) && oy0.f.a(this.f239719d, euVar.f239719d) && oy0.f.a(Integer.valueOf(this.f239720e), Integer.valueOf(euVar.f239720e)) && oy0.f.a(Integer.valueOf(this.f239721f), Integer.valueOf(euVar.f239721f)) && oy0.f.a(Integer.valueOf(this.f239722g), Integer.valueOf(euVar.f239722g));
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f239723h[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new eu();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f239723h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f239719d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239720e);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239721f);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239722g);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            String str2 = this.f239719d;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239720e);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f239721f);
            }
            return zArr[5] ? iE + gl5.a.e(5, this.f239722g) : iE;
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
            this.f239719d = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239720e = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239721f = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f239722g = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (eu) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f239723h[1] = true;
        return this;
    }
}
