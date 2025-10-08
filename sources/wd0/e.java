package wd0;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes7.dex */
public class e extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f390568d;

    /* renamed from: e, reason: collision with root package name */
    public int f390569e;

    /* renamed from: f, reason: collision with root package name */
    public int f390570f;

    /* renamed from: g, reason: collision with root package name */
    public int f390571g;

    /* renamed from: h, reason: collision with root package name */
    public String f390572h;

    /* renamed from: i, reason: collision with root package name */
    public String f390573i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.BaseRequest, eVar.BaseRequest) && oy0.f.a(this.f390568d, eVar.f390568d) && oy0.f.a(Integer.valueOf(this.f390569e), Integer.valueOf(eVar.f390569e)) && oy0.f.a(Integer.valueOf(this.f390570f), Integer.valueOf(eVar.f390570f)) && oy0.f.a(Integer.valueOf(this.f390571g), Integer.valueOf(eVar.f390571g)) && oy0.f.a(this.f390572h, eVar.f390572h) && oy0.f.a(this.f390573i, eVar.f390573i);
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
            String str = this.f390568d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f390569e);
            aVar.e(4, this.f390570f);
            aVar.e(5, this.f390571g);
            String str2 = this.f390572h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f390573i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f390568d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f390569e) + gl5.a.e(4, this.f390570f) + gl5.a.e(5, this.f390571g);
            String str5 = this.f390572h;
            if (str5 != null) {
                iE += gl5.a.j(6, str5);
            }
            String str6 = this.f390573i;
            return str6 != null ? iE + gl5.a.j(7, str6) : iE;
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
        e eVar = (e) objArr[1];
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
                    eVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                eVar.f390568d = aVar3.k(iIntValue);
                return 0;
            case 3:
                eVar.f390569e = aVar3.g(iIntValue);
                return 0;
            case 4:
                eVar.f390570f = aVar3.g(iIntValue);
                return 0;
            case 5:
                eVar.f390571g = aVar3.g(iIntValue);
                return 0;
            case 6:
                eVar.f390572h = aVar3.k(iIntValue);
                return 0;
            case 7:
                eVar.f390573i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
