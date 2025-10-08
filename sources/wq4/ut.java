package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ut extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411935d;

    /* renamed from: e, reason: collision with root package name */
    public String f411936e;

    /* renamed from: f, reason: collision with root package name */
    public String f411937f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f411938g;

    /* renamed from: h, reason: collision with root package name */
    public String f411939h;

    /* renamed from: i, reason: collision with root package name */
    public int f411940i;

    /* renamed from: m, reason: collision with root package name */
    public long f411941m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ut)) {
            return false;
        }
        ut utVar = (ut) fVar;
        return oy0.f.a(this.BaseRequest, utVar.BaseRequest) && oy0.f.a(this.f411935d, utVar.f411935d) && oy0.f.a(this.f411936e, utVar.f411936e) && oy0.f.a(this.f411937f, utVar.f411937f) && oy0.f.a(Boolean.valueOf(this.f411938g), Boolean.valueOf(utVar.f411938g)) && oy0.f.a(this.f411939h, utVar.f411939h) && oy0.f.a(Integer.valueOf(this.f411940i), Integer.valueOf(utVar.f411940i)) && oy0.f.a(Long.valueOf(this.f411941m), Long.valueOf(utVar.f411941m));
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
            String str = this.f411935d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f411936e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f411937f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.a(5, this.f411938g);
            String str4 = this.f411939h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f411940i);
            aVar.h(8, this.f411941m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f411935d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f411936e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f411937f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            int iA = i17 + gl5.a.a(5, this.f411938g);
            String str8 = this.f411939h;
            if (str8 != null) {
                iA += gl5.a.j(6, str8);
            }
            return iA + gl5.a.e(7, this.f411940i) + gl5.a.h(8, this.f411941m);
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
        ut utVar = (ut) objArr[1];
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
                    utVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                utVar.f411935d = aVar3.k(iIntValue);
                return 0;
            case 3:
                utVar.f411936e = aVar3.k(iIntValue);
                return 0;
            case 4:
                utVar.f411937f = aVar3.k(iIntValue);
                return 0;
            case 5:
                utVar.f411938g = aVar3.c(iIntValue);
                return 0;
            case 6:
                utVar.f411939h = aVar3.k(iIntValue);
                return 0;
            case 7:
                utVar.f411940i = aVar3.g(iIntValue);
                return 0;
            case 8:
                utVar.f411941m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
