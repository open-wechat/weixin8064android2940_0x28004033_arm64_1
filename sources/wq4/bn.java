package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class bn extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395744d;

    /* renamed from: e, reason: collision with root package name */
    public int f395745e;

    /* renamed from: f, reason: collision with root package name */
    public int f395746f;

    /* renamed from: g, reason: collision with root package name */
    public String f395747g;

    /* renamed from: h, reason: collision with root package name */
    public String f395748h;

    /* renamed from: i, reason: collision with root package name */
    public String f395749i;

    /* renamed from: m, reason: collision with root package name */
    public String f395750m;

    /* renamed from: n, reason: collision with root package name */
    public String f395751n;

    /* renamed from: o, reason: collision with root package name */
    public String f395752o;

    /* renamed from: p, reason: collision with root package name */
    public int f395753p;

    /* renamed from: q, reason: collision with root package name */
    public int f395754q;

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f395755r = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bn)) {
            return false;
        }
        bn bnVar = (bn) fVar;
        return oy0.f.a(this.BaseRequest, bnVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f395744d), Integer.valueOf(bnVar.f395744d)) && oy0.f.a(Integer.valueOf(this.f395745e), Integer.valueOf(bnVar.f395745e)) && oy0.f.a(Integer.valueOf(this.f395746f), Integer.valueOf(bnVar.f395746f)) && oy0.f.a(this.f395747g, bnVar.f395747g) && oy0.f.a(this.f395748h, bnVar.f395748h) && oy0.f.a(this.f395749i, bnVar.f395749i) && oy0.f.a(this.f395750m, bnVar.f395750m) && oy0.f.a(this.f395751n, bnVar.f395751n) && oy0.f.a(this.f395752o, bnVar.f395752o) && oy0.f.a(Integer.valueOf(this.f395753p), Integer.valueOf(bnVar.f395753p)) && oy0.f.a(Integer.valueOf(this.f395754q), Integer.valueOf(bnVar.f395754q)) && oy0.f.a(this.f395755r, bnVar.f395755r);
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
            aVar.e(2, this.f395744d);
            aVar.e(3, this.f395745e);
            aVar.e(4, this.f395746f);
            String str = this.f395747g;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f395748h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f395749i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f395750m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f395751n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f395752o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            aVar.e(11, this.f395753p);
            aVar.e(12, this.f395754q);
            aVar.g(13, 8, this.f395755r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395744d) + gl5.a.e(3, this.f395745e) + gl5.a.e(4, this.f395746f);
            String str7 = this.f395747g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f395748h;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            String str9 = this.f395749i;
            if (str9 != null) {
                i17 += gl5.a.j(7, str9);
            }
            String str10 = this.f395750m;
            if (str10 != null) {
                i17 += gl5.a.j(8, str10);
            }
            String str11 = this.f395751n;
            if (str11 != null) {
                i17 += gl5.a.j(9, str11);
            }
            String str12 = this.f395752o;
            if (str12 != null) {
                i17 += gl5.a.j(10, str12);
            }
            return i17 + gl5.a.e(11, this.f395753p) + gl5.a.e(12, this.f395754q) + gl5.a.g(13, 8, this.f395755r);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f395755r.clear();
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
        bn bnVar = (bn) objArr[1];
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
                    bnVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                bnVar.f395744d = aVar3.g(iIntValue);
                return 0;
            case 3:
                bnVar.f395745e = aVar3.g(iIntValue);
                return 0;
            case 4:
                bnVar.f395746f = aVar3.g(iIntValue);
                return 0;
            case 5:
                bnVar.f395747g = aVar3.k(iIntValue);
                return 0;
            case 6:
                bnVar.f395748h = aVar3.k(iIntValue);
                return 0;
            case 7:
                bnVar.f395749i = aVar3.k(iIntValue);
                return 0;
            case 8:
                bnVar.f395750m = aVar3.k(iIntValue);
                return 0;
            case 9:
                bnVar.f395751n = aVar3.k(iIntValue);
                return 0;
            case 10:
                bnVar.f395752o = aVar3.k(iIntValue);
                return 0;
            case 11:
                bnVar.f395753p = aVar3.g(iIntValue);
                return 0;
            case 12:
                bnVar.f395754q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    jj0 jj0Var = new jj0();
                    if (bArr3 != null && bArr3.length > 0) {
                        jj0Var.parseFrom(bArr3);
                    }
                    bnVar.f395755r.add(jj0Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
