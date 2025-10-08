package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wv extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413760d;

    /* renamed from: e, reason: collision with root package name */
    public String f413761e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f413762f;

    /* renamed from: g, reason: collision with root package name */
    public int f413763g;

    /* renamed from: h, reason: collision with root package name */
    public String f413764h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wv)) {
            return false;
        }
        wv wvVar = (wv) fVar;
        return oy0.f.a(this.BaseRequest, wvVar.BaseRequest) && oy0.f.a(this.f413760d, wvVar.f413760d) && oy0.f.a(this.f413761e, wvVar.f413761e) && oy0.f.a(Boolean.valueOf(this.f413762f), Boolean.valueOf(wvVar.f413762f)) && oy0.f.a(Integer.valueOf(this.f413763g), Integer.valueOf(wvVar.f413763g)) && oy0.f.a(this.f413764h, wvVar.f413764h);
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
            String str = this.f413760d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413761e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f413762f);
            aVar.e(5, this.f413763g);
            String str3 = this.f413764h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f413760d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f413761e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iA = i17 + gl5.a.a(4, this.f413762f) + gl5.a.e(5, this.f413763g);
            String str6 = this.f413764h;
            return str6 != null ? iA + gl5.a.j(6, str6) : iA;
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
        wv wvVar = (wv) objArr[1];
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
                    wvVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                wvVar.f413760d = aVar3.k(iIntValue);
                return 0;
            case 3:
                wvVar.f413761e = aVar3.k(iIntValue);
                return 0;
            case 4:
                wvVar.f413762f = aVar3.c(iIntValue);
                return 0;
            case 5:
                wvVar.f413763g = aVar3.g(iIntValue);
                return 0;
            case 6:
                wvVar.f413764h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
