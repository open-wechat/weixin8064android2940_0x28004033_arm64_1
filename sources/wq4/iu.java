package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class iu extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401869d;

    /* renamed from: e, reason: collision with root package name */
    public int f401870e;

    /* renamed from: f, reason: collision with root package name */
    public String f401871f;

    /* renamed from: g, reason: collision with root package name */
    public String f401872g;

    /* renamed from: h, reason: collision with root package name */
    public long f401873h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401874i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f401875m;

    /* renamed from: n, reason: collision with root package name */
    public String f401876n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iu)) {
            return false;
        }
        iu iuVar = (iu) fVar;
        return oy0.f.a(this.BaseRequest, iuVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f401869d), Integer.valueOf(iuVar.f401869d)) && oy0.f.a(Integer.valueOf(this.f401870e), Integer.valueOf(iuVar.f401870e)) && oy0.f.a(this.f401871f, iuVar.f401871f) && oy0.f.a(this.f401872g, iuVar.f401872g) && oy0.f.a(Long.valueOf(this.f401873h), Long.valueOf(iuVar.f401873h)) && oy0.f.a(this.f401874i, iuVar.f401874i) && oy0.f.a(Boolean.valueOf(this.f401875m), Boolean.valueOf(iuVar.f401875m)) && oy0.f.a(this.f401876n, iuVar.f401876n);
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
            aVar.e(2, this.f401869d);
            aVar.e(3, this.f401870e);
            String str = this.f401871f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f401872g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.h(6, this.f401873h);
            com.tencent.mm.protobuf.g gVar = this.f401874i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.a(8, this.f401875m);
            String str3 = this.f401876n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401869d) + gl5.a.e(3, this.f401870e);
            String str4 = this.f401871f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f401872g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            int iH = i17 + gl5.a.h(6, this.f401873h);
            com.tencent.mm.protobuf.g gVar2 = this.f401874i;
            if (gVar2 != null) {
                iH += gl5.a.b(7, gVar2);
            }
            int iA = iH + gl5.a.a(8, this.f401875m);
            String str6 = this.f401876n;
            return str6 != null ? iA + gl5.a.j(9, str6) : iA;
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
        iu iuVar = (iu) objArr[1];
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
                    iuVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                iuVar.f401869d = aVar3.g(iIntValue);
                return 0;
            case 3:
                iuVar.f401870e = aVar3.g(iIntValue);
                return 0;
            case 4:
                iuVar.f401871f = aVar3.k(iIntValue);
                return 0;
            case 5:
                iuVar.f401872g = aVar3.k(iIntValue);
                return 0;
            case 6:
                iuVar.f401873h = aVar3.i(iIntValue);
                return 0;
            case 7:
                iuVar.f401874i = aVar3.d(iIntValue);
                return 0;
            case 8:
                iuVar.f401875m = aVar3.c(iIntValue);
                return 0;
            case 9:
                iuVar.f401876n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
