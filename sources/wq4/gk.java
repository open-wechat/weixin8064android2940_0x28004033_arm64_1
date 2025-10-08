package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class gk extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399987d;

    /* renamed from: e, reason: collision with root package name */
    public int f399988e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399989f;

    /* renamed from: g, reason: collision with root package name */
    public int f399990g;

    /* renamed from: h, reason: collision with root package name */
    public long f399991h;

    /* renamed from: i, reason: collision with root package name */
    public int f399992i;

    /* renamed from: m, reason: collision with root package name */
    public int f399993m;

    /* renamed from: n, reason: collision with root package name */
    public String f399994n;

    /* renamed from: o, reason: collision with root package name */
    public int f399995o;

    /* renamed from: p, reason: collision with root package name */
    public int f399996p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gk)) {
            return false;
        }
        gk gkVar = (gk) fVar;
        return oy0.f.a(this.BaseRequest, gkVar.BaseRequest) && oy0.f.a(this.f399987d, gkVar.f399987d) && oy0.f.a(Integer.valueOf(this.f399988e), Integer.valueOf(gkVar.f399988e)) && oy0.f.a(this.f399989f, gkVar.f399989f) && oy0.f.a(Integer.valueOf(this.f399990g), Integer.valueOf(gkVar.f399990g)) && oy0.f.a(Long.valueOf(this.f399991h), Long.valueOf(gkVar.f399991h)) && oy0.f.a(Integer.valueOf(this.f399992i), Integer.valueOf(gkVar.f399992i)) && oy0.f.a(Integer.valueOf(this.f399993m), Integer.valueOf(gkVar.f399993m)) && oy0.f.a(this.f399994n, gkVar.f399994n) && oy0.f.a(Integer.valueOf(this.f399995o), Integer.valueOf(gkVar.f399995o)) && oy0.f.a(Integer.valueOf(this.f399996p), Integer.valueOf(gkVar.f399996p));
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
            String str = this.f399987d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f399988e);
            com.tencent.mm.protobuf.g gVar = this.f399989f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f399990g);
            aVar.h(6, this.f399991h);
            aVar.e(7, this.f399992i);
            aVar.e(8, this.f399993m);
            String str2 = this.f399994n;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            aVar.e(13, this.f399995o);
            aVar.e(14, this.f399996p);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f399987d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f399988e);
            com.tencent.mm.protobuf.g gVar2 = this.f399989f;
            if (gVar2 != null) {
                iE += gl5.a.b(4, gVar2);
            }
            int iE2 = iE + gl5.a.e(5, this.f399990g) + gl5.a.h(6, this.f399991h) + gl5.a.e(7, this.f399992i) + gl5.a.e(8, this.f399993m);
            String str4 = this.f399994n;
            if (str4 != null) {
                iE2 += gl5.a.j(12, str4);
            }
            return iE2 + gl5.a.e(13, this.f399995o) + gl5.a.e(14, this.f399996p);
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
        gk gkVar = (gk) objArr[1];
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
                    gkVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gkVar.f399987d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gkVar.f399988e = aVar3.g(iIntValue);
                return 0;
            case 4:
                gkVar.f399989f = aVar3.d(iIntValue);
                return 0;
            case 5:
                gkVar.f399990g = aVar3.g(iIntValue);
                return 0;
            case 6:
                gkVar.f399991h = aVar3.i(iIntValue);
                return 0;
            case 7:
                gkVar.f399992i = aVar3.g(iIntValue);
                return 0;
            case 8:
                gkVar.f399993m = aVar3.g(iIntValue);
                return 0;
            case 9:
            case 10:
            case 11:
            default:
                return -1;
            case 12:
                gkVar.f399994n = aVar3.k(iIntValue);
                return 0;
            case 13:
                gkVar.f399995o = aVar3.g(iIntValue);
                return 0;
            case 14:
                gkVar.f399996p = aVar3.g(iIntValue);
                return 0;
        }
    }
}
