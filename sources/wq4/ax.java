package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ax extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f395145d;

    /* renamed from: e, reason: collision with root package name */
    public String f395146e;

    /* renamed from: f, reason: collision with root package name */
    public long f395147f;

    /* renamed from: g, reason: collision with root package name */
    public String f395148g;

    /* renamed from: h, reason: collision with root package name */
    public String f395149h;

    /* renamed from: i, reason: collision with root package name */
    public int f395150i;

    /* renamed from: m, reason: collision with root package name */
    public String f395151m;

    /* renamed from: n, reason: collision with root package name */
    public String f395152n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ax)) {
            return false;
        }
        ax axVar = (ax) fVar;
        return oy0.f.a(this.BaseRequest, axVar.BaseRequest) && oy0.f.a(this.f395145d, axVar.f395145d) && oy0.f.a(this.f395146e, axVar.f395146e) && oy0.f.a(Long.valueOf(this.f395147f), Long.valueOf(axVar.f395147f)) && oy0.f.a(this.f395148g, axVar.f395148g) && oy0.f.a(this.f395149h, axVar.f395149h) && oy0.f.a(Integer.valueOf(this.f395150i), Integer.valueOf(axVar.f395150i)) && oy0.f.a(this.f395151m, axVar.f395151m) && oy0.f.a(this.f395152n, axVar.f395152n);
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
            String str = this.f395145d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395146e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f395147f);
            String str3 = this.f395148g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f395149h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f395150i);
            String str5 = this.f395151m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f395152n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f395145d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f395146e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            int iH = i17 + gl5.a.h(4, this.f395147f);
            String str9 = this.f395148g;
            if (str9 != null) {
                iH += gl5.a.j(5, str9);
            }
            String str10 = this.f395149h;
            if (str10 != null) {
                iH += gl5.a.j(6, str10);
            }
            int iE = iH + gl5.a.e(7, this.f395150i);
            String str11 = this.f395151m;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f395152n;
            return str12 != null ? iE + gl5.a.j(9, str12) : iE;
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
        ax axVar = (ax) objArr[1];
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
                    axVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                axVar.f395145d = aVar3.k(iIntValue);
                return 0;
            case 3:
                axVar.f395146e = aVar3.k(iIntValue);
                return 0;
            case 4:
                axVar.f395147f = aVar3.i(iIntValue);
                return 0;
            case 5:
                axVar.f395148g = aVar3.k(iIntValue);
                return 0;
            case 6:
                axVar.f395149h = aVar3.k(iIntValue);
                return 0;
            case 7:
                axVar.f395150i = aVar3.g(iIntValue);
                return 0;
            case 8:
                axVar.f395151m = aVar3.k(iIntValue);
                return 0;
            case 9:
                axVar.f395152n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
