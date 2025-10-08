package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class mx extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405231d;

    /* renamed from: e, reason: collision with root package name */
    public String f405232e;

    /* renamed from: f, reason: collision with root package name */
    public String f405233f;

    /* renamed from: g, reason: collision with root package name */
    public String f405234g;

    /* renamed from: h, reason: collision with root package name */
    public int f405235h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f405236i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f405237m;

    /* renamed from: n, reason: collision with root package name */
    public String f405238n;

    /* renamed from: o, reason: collision with root package name */
    public int f405239o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mx)) {
            return false;
        }
        mx mxVar = (mx) fVar;
        return oy0.f.a(this.BaseRequest, mxVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f405231d), Integer.valueOf(mxVar.f405231d)) && oy0.f.a(this.f405232e, mxVar.f405232e) && oy0.f.a(this.f405233f, mxVar.f405233f) && oy0.f.a(this.f405234g, mxVar.f405234g) && oy0.f.a(Integer.valueOf(this.f405235h), Integer.valueOf(mxVar.f405235h)) && oy0.f.a(this.f405236i, mxVar.f405236i) && oy0.f.a(this.f405237m, mxVar.f405237m) && oy0.f.a(this.f405238n, mxVar.f405238n) && oy0.f.a(Integer.valueOf(this.f405239o), Integer.valueOf(mxVar.f405239o));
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
            aVar.e(2, this.f405231d);
            String str = this.f405232e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f405233f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f405234g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f405235h);
            aVar.g(7, 8, this.f405236i);
            String str4 = this.f405237m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f405238n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f405239o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405231d);
            String str6 = this.f405232e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f405233f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f405234g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            int iE = i17 + gl5.a.e(6, this.f405235h) + gl5.a.g(7, 8, this.f405236i);
            String str9 = this.f405237m;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f405238n;
            if (str10 != null) {
                iE += gl5.a.j(9, str10);
            }
            return iE + gl5.a.e(10, this.f405239o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405236i.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        mx mxVar = (mx) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    mxVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                mxVar.f405231d = aVar3.g(iIntValue);
                return 0;
            case 3:
                mxVar.f405232e = aVar3.k(iIntValue);
                return 0;
            case 4:
                mxVar.f405233f = aVar3.k(iIntValue);
                return 0;
            case 5:
                mxVar.f405234g = aVar3.k(iIntValue);
                return 0;
            case 6:
                mxVar.f405235h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var.b(bArr3);
                    }
                    mxVar.f405236i.add(oh5Var);
                }
                return 0;
            case 8:
                mxVar.f405237m = aVar3.k(iIntValue);
                return 0;
            case 9:
                mxVar.f405238n = aVar3.k(iIntValue);
                return 0;
            case 10:
                mxVar.f405239o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
