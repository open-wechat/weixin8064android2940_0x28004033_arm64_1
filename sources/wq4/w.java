package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413019d;

    /* renamed from: e, reason: collision with root package name */
    public long f413020e;

    /* renamed from: f, reason: collision with root package name */
    public int f413021f;

    /* renamed from: g, reason: collision with root package name */
    public String f413022g;

    /* renamed from: h, reason: collision with root package name */
    public String f413023h;

    /* renamed from: i, reason: collision with root package name */
    public String f413024i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w)) {
            return false;
        }
        w wVar = (w) fVar;
        return oy0.f.a(this.BaseRequest, wVar.BaseRequest) && oy0.f.a(this.f413019d, wVar.f413019d) && oy0.f.a(Long.valueOf(this.f413020e), Long.valueOf(wVar.f413020e)) && oy0.f.a(Integer.valueOf(this.f413021f), Integer.valueOf(wVar.f413021f)) && oy0.f.a(this.f413022g, wVar.f413022g) && oy0.f.a(this.f413023h, wVar.f413023h) && oy0.f.a(this.f413024i, wVar.f413024i);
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
            String str = this.f413019d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f413020e);
            aVar.e(4, this.f413021f);
            String str2 = this.f413022g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f413023h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f413024i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f413019d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iH = i17 + gl5.a.h(3, this.f413020e) + gl5.a.e(4, this.f413021f);
            String str6 = this.f413022g;
            if (str6 != null) {
                iH += gl5.a.j(5, str6);
            }
            String str7 = this.f413023h;
            if (str7 != null) {
                iH += gl5.a.j(6, str7);
            }
            String str8 = this.f413024i;
            return str8 != null ? iH + gl5.a.j(7, str8) : iH;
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
        w wVar = (w) objArr[1];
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
                    wVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                wVar.f413019d = aVar3.k(iIntValue);
                return 0;
            case 3:
                wVar.f413020e = aVar3.i(iIntValue);
                return 0;
            case 4:
                wVar.f413021f = aVar3.g(iIntValue);
                return 0;
            case 5:
                wVar.f413022g = aVar3.k(iIntValue);
                return 0;
            case 6:
                wVar.f413023h = aVar3.k(iIntValue);
                return 0;
            case 7:
                wVar.f413024i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
