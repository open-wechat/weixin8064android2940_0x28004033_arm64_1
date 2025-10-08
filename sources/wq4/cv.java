package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cv extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396783d;

    /* renamed from: e, reason: collision with root package name */
    public String f396784e;

    /* renamed from: f, reason: collision with root package name */
    public String f396785f;

    /* renamed from: g, reason: collision with root package name */
    public String f396786g;

    /* renamed from: h, reason: collision with root package name */
    public long f396787h;

    /* renamed from: i, reason: collision with root package name */
    public String f396788i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cv)) {
            return false;
        }
        cv cvVar = (cv) fVar;
        return oy0.f.a(this.BaseRequest, cvVar.BaseRequest) && oy0.f.a(this.f396783d, cvVar.f396783d) && oy0.f.a(this.f396784e, cvVar.f396784e) && oy0.f.a(this.f396785f, cvVar.f396785f) && oy0.f.a(this.f396786g, cvVar.f396786g) && oy0.f.a(Long.valueOf(this.f396787h), Long.valueOf(cvVar.f396787h)) && oy0.f.a(this.f396788i, cvVar.f396788i);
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
            String str = this.f396783d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f396784e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f396785f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f396786g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.h(6, this.f396787h);
            String str5 = this.f396788i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f396783d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f396784e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f396785f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f396786g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            int iH = i17 + gl5.a.h(6, this.f396787h);
            String str10 = this.f396788i;
            return str10 != null ? iH + gl5.a.j(7, str10) : iH;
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
        cv cvVar = (cv) objArr[1];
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
                    cvVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                cvVar.f396783d = aVar3.k(iIntValue);
                return 0;
            case 3:
                cvVar.f396784e = aVar3.k(iIntValue);
                return 0;
            case 4:
                cvVar.f396785f = aVar3.k(iIntValue);
                return 0;
            case 5:
                cvVar.f396786g = aVar3.k(iIntValue);
                return 0;
            case 6:
                cvVar.f396787h = aVar3.i(iIntValue);
                return 0;
            case 7:
                cvVar.f396788i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
