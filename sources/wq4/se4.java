package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class se4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409835d;

    /* renamed from: e, reason: collision with root package name */
    public String f409836e;

    /* renamed from: f, reason: collision with root package name */
    public String f409837f;

    /* renamed from: g, reason: collision with root package name */
    public String f409838g;

    /* renamed from: h, reason: collision with root package name */
    public long f409839h;

    /* renamed from: i, reason: collision with root package name */
    public int f409840i;

    /* renamed from: m, reason: collision with root package name */
    public String f409841m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof se4)) {
            return false;
        }
        se4 se4Var = (se4) fVar;
        return oy0.f.a(this.BaseRequest, se4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f409835d), Integer.valueOf(se4Var.f409835d)) && oy0.f.a(this.f409836e, se4Var.f409836e) && oy0.f.a(this.f409837f, se4Var.f409837f) && oy0.f.a(this.f409838g, se4Var.f409838g) && oy0.f.a(Long.valueOf(this.f409839h), Long.valueOf(se4Var.f409839h)) && oy0.f.a(Integer.valueOf(this.f409840i), Integer.valueOf(se4Var.f409840i)) && oy0.f.a(this.f409841m, se4Var.f409841m);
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
            aVar.e(2, this.f409835d);
            String str = this.f409836e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f409837f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f409838g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.h(6, this.f409839h);
            aVar.e(7, this.f409840i);
            String str4 = this.f409841m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409835d);
            String str5 = this.f409836e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f409837f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f409838g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            int iH = i17 + gl5.a.h(6, this.f409839h) + gl5.a.e(7, this.f409840i);
            String str8 = this.f409841m;
            return str8 != null ? iH + gl5.a.j(8, str8) : iH;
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
        se4 se4Var = (se4) objArr[1];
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
                    se4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                se4Var.f409835d = aVar3.g(iIntValue);
                return 0;
            case 3:
                se4Var.f409836e = aVar3.k(iIntValue);
                return 0;
            case 4:
                se4Var.f409837f = aVar3.k(iIntValue);
                return 0;
            case 5:
                se4Var.f409838g = aVar3.k(iIntValue);
                return 0;
            case 6:
                se4Var.f409839h = aVar3.i(iIntValue);
                return 0;
            case 7:
                se4Var.f409840i = aVar3.g(iIntValue);
                return 0;
            case 8:
                se4Var.f409841m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
