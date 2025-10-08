package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class iw extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f241112d;

    /* renamed from: e, reason: collision with root package name */
    public fz f241113e;

    /* renamed from: f, reason: collision with root package name */
    public String f241114f;

    /* renamed from: g, reason: collision with root package name */
    public String f241115g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f241116h;

    /* renamed from: i, reason: collision with root package name */
    public xy f241117i;

    /* renamed from: m, reason: collision with root package name */
    public long f241118m;

    /* renamed from: n, reason: collision with root package name */
    public nw f241119n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f241120o = new boolean[10];

    static {
        new iw();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iw)) {
            return false;
        }
        iw iwVar = (iw) fVar;
        return oy0.f.a(this.BaseRequest, iwVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f241112d), Integer.valueOf(iwVar.f241112d)) && oy0.f.a(this.f241113e, iwVar.f241113e) && oy0.f.a(this.f241114f, iwVar.f241114f) && oy0.f.a(this.f241115g, iwVar.f241115g) && oy0.f.a(Boolean.valueOf(this.f241116h), Boolean.valueOf(iwVar.f241116h)) && oy0.f.a(this.f241117i, iwVar.f241117i) && oy0.f.a(Long.valueOf(this.f241118m), Long.valueOf(iwVar.f241118m)) && oy0.f.a(this.f241119n, iwVar.f241119n);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f241120o[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new iw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f241120o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.e(7, this.f241112d);
            }
            fz fzVar = this.f241113e;
            if (fzVar != null && zArr[2]) {
                aVar.i(2, fzVar.computeSize());
                this.f241113e.writeFields(aVar);
            }
            String str = this.f241114f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f241115g;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            if (zArr[4]) {
                aVar.a(4, this.f241116h);
            }
            xy xyVar = this.f241117i;
            if (xyVar != null && zArr[5]) {
                aVar.i(5, xyVar.computeSize());
                this.f241117i.writeFields(aVar);
            }
            if (zArr[8]) {
                aVar.h(8, this.f241118m);
            }
            nw nwVar = this.f241119n;
            if (nwVar != null && zArr[9]) {
                aVar.i(9, nwVar.computeSize());
                this.f241119n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iH = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f241112d);
            }
            fz fzVar2 = this.f241113e;
            if (fzVar2 != null && zArr[2]) {
                iH += gl5.a.i(2, fzVar2.computeSize());
            }
            String str3 = this.f241114f;
            if (str3 != null && zArr[3]) {
                iH += gl5.a.j(3, str3);
            }
            String str4 = this.f241115g;
            if (str4 != null && zArr[6]) {
                iH += gl5.a.j(6, str4);
            }
            if (zArr[4]) {
                iH += gl5.a.a(4, this.f241116h);
            }
            xy xyVar2 = this.f241117i;
            if (xyVar2 != null && zArr[5]) {
                iH += gl5.a.i(5, xyVar2.computeSize());
            }
            if (zArr[8]) {
                iH += gl5.a.h(8, this.f241118m);
            }
            nw nwVar2 = this.f241119n;
            return (nwVar2 == null || !zArr[9]) ? iH : iH + gl5.a.i(9, nwVar2.computeSize());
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
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    fz fzVar3 = new fz();
                    if (bArr2 != null && bArr2.length > 0) {
                        fzVar3.parseFrom(bArr2);
                    }
                    this.f241113e = fzVar3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f241114f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241116h = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    xy xyVar3 = new xy();
                    if (bArr3 != null && bArr3.length > 0) {
                        xyVar3.parseFrom(bArr3);
                    }
                    this.f241117i = xyVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f241115g = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241112d = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241118m = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    nw nwVar3 = new nw();
                    if (bArr4 != null && bArr4.length > 0) {
                        nwVar3.parseFrom(bArr4);
                    }
                    this.f241119n = nwVar3;
                }
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (iw) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f241120o[1] = true;
        return this;
    }
}
