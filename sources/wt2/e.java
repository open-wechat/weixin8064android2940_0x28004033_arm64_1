package wt2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes9.dex */
public class e extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f417180d;

    /* renamed from: e, reason: collision with root package name */
    public String f417181e;

    /* renamed from: f, reason: collision with root package name */
    public String f417182f;

    /* renamed from: g, reason: collision with root package name */
    public String f417183g;

    /* renamed from: h, reason: collision with root package name */
    public String f417184h;

    /* renamed from: i, reason: collision with root package name */
    public String f417185i;

    /* renamed from: m, reason: collision with root package name */
    public String f417186m;

    /* renamed from: n, reason: collision with root package name */
    public String f417187n;

    /* renamed from: o, reason: collision with root package name */
    public String f417188o;

    /* renamed from: p, reason: collision with root package name */
    public int f417189p;

    /* renamed from: q, reason: collision with root package name */
    public int f417190q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.BaseRequest, eVar.BaseRequest) && oy0.f.a(this.f417180d, eVar.f417180d) && oy0.f.a(this.f417181e, eVar.f417181e) && oy0.f.a(this.f417182f, eVar.f417182f) && oy0.f.a(this.f417183g, eVar.f417183g) && oy0.f.a(this.f417184h, eVar.f417184h) && oy0.f.a(this.f417185i, eVar.f417185i) && oy0.f.a(this.f417186m, eVar.f417186m) && oy0.f.a(this.f417187n, eVar.f417187n) && oy0.f.a(this.f417188o, eVar.f417188o) && oy0.f.a(Integer.valueOf(this.f417189p), Integer.valueOf(eVar.f417189p)) && oy0.f.a(Integer.valueOf(this.f417190q), Integer.valueOf(eVar.f417190q));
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
            String str = this.f417180d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f417181e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f417182f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f417183g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f417184h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f417185i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f417186m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f417187n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f417188o;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            aVar.e(11, this.f417189p);
            aVar.e(12, this.f417190q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str10 = this.f417180d;
            if (str10 != null) {
                i17 += gl5.a.j(2, str10);
            }
            String str11 = this.f417181e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            String str12 = this.f417182f;
            if (str12 != null) {
                i17 += gl5.a.j(4, str12);
            }
            String str13 = this.f417183g;
            if (str13 != null) {
                i17 += gl5.a.j(5, str13);
            }
            String str14 = this.f417184h;
            if (str14 != null) {
                i17 += gl5.a.j(6, str14);
            }
            String str15 = this.f417185i;
            if (str15 != null) {
                i17 += gl5.a.j(7, str15);
            }
            String str16 = this.f417186m;
            if (str16 != null) {
                i17 += gl5.a.j(8, str16);
            }
            String str17 = this.f417187n;
            if (str17 != null) {
                i17 += gl5.a.j(9, str17);
            }
            String str18 = this.f417188o;
            if (str18 != null) {
                i17 += gl5.a.j(10, str18);
            }
            return i17 + gl5.a.e(11, this.f417189p) + gl5.a.e(12, this.f417190q);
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
                eVar.f417180d = aVar3.k(iIntValue);
                return 0;
            case 3:
                eVar.f417181e = aVar3.k(iIntValue);
                return 0;
            case 4:
                eVar.f417182f = aVar3.k(iIntValue);
                return 0;
            case 5:
                eVar.f417183g = aVar3.k(iIntValue);
                return 0;
            case 6:
                eVar.f417184h = aVar3.k(iIntValue);
                return 0;
            case 7:
                eVar.f417185i = aVar3.k(iIntValue);
                return 0;
            case 8:
                eVar.f417186m = aVar3.k(iIntValue);
                return 0;
            case 9:
                eVar.f417187n = aVar3.k(iIntValue);
                return 0;
            case 10:
                eVar.f417188o = aVar3.k(iIntValue);
                return 0;
            case 11:
                eVar.f417189p = aVar3.g(iIntValue);
                return 0;
            case 12:
                eVar.f417190q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
