package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes8.dex */
public class ms extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public zr f242518d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f242519e;

    /* renamed from: g, reason: collision with root package name */
    public String f242521g;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f242520f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f242522h = new boolean[6];

    static {
        new ms();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ms)) {
            return false;
        }
        ms msVar = (ms) fVar;
        return oy0.f.a(this.BaseRequest, msVar.BaseRequest) && oy0.f.a(this.f242518d, msVar.f242518d) && oy0.f.a(Boolean.valueOf(this.f242519e), Boolean.valueOf(msVar.f242519e)) && oy0.f.a(this.f242520f, msVar.f242520f) && oy0.f.a(this.f242521g, msVar.f242521g);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f242522h[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ms();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242522h;
        int iA = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            zr zrVar = this.f242518d;
            if (zrVar != null && zArr[2]) {
                aVar.i(2, zrVar.computeSize());
                this.f242518d.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.a(3, this.f242519e);
            }
            aVar.g(4, 1, this.f242520f);
            String str = this.f242521g;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iA = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            zr zrVar2 = this.f242518d;
            if (zrVar2 != null && zArr[2]) {
                iA += gl5.a.i(2, zrVar2.computeSize());
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f242519e);
            }
            int iG = iA + gl5.a.g(4, 1, this.f242520f);
            String str2 = this.f242521g;
            return (str2 == null || !zArr[5]) ? iG : iG + gl5.a.j(5, str2);
        }
        if (i16 == 2) {
            this.f242520f.clear();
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
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f242519e = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f242520f.add(aVar3.k(iIntValue));
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f242521g = aVar3.k(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            zr zrVar3 = new zr();
            if (bArr2 != null && bArr2.length > 0) {
                zrVar3.parseFrom(bArr2);
            }
            this.f242518d = zrVar3;
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ms) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f242522h[1] = true;
        return this;
    }
}
