package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ht extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401025d;

    /* renamed from: e, reason: collision with root package name */
    public String f401026e;

    /* renamed from: f, reason: collision with root package name */
    public int f401027f;

    /* renamed from: g, reason: collision with root package name */
    public String f401028g;

    /* renamed from: h, reason: collision with root package name */
    public String f401029h;

    /* renamed from: i, reason: collision with root package name */
    public int f401030i;

    /* renamed from: m, reason: collision with root package name */
    public int f401031m;

    /* renamed from: n, reason: collision with root package name */
    public String f401032n;

    /* renamed from: o, reason: collision with root package name */
    public String f401033o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ht)) {
            return false;
        }
        ht htVar = (ht) fVar;
        return oy0.f.a(this.BaseRequest, htVar.BaseRequest) && oy0.f.a(this.f401025d, htVar.f401025d) && oy0.f.a(this.f401026e, htVar.f401026e) && oy0.f.a(Integer.valueOf(this.f401027f), Integer.valueOf(htVar.f401027f)) && oy0.f.a(this.f401028g, htVar.f401028g) && oy0.f.a(this.f401029h, htVar.f401029h) && oy0.f.a(Integer.valueOf(this.f401030i), Integer.valueOf(htVar.f401030i)) && oy0.f.a(Integer.valueOf(this.f401031m), Integer.valueOf(htVar.f401031m)) && oy0.f.a(this.f401032n, htVar.f401032n) && oy0.f.a(this.f401033o, htVar.f401033o);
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
            String str = this.f401025d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401026e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f401027f);
            String str3 = this.f401028g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f401029h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f401030i);
            aVar.e(8, this.f401031m);
            String str5 = this.f401032n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f401033o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f401025d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f401026e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            int iE = i17 + gl5.a.e(4, this.f401027f);
            String str9 = this.f401028g;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f401029h;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            int iE2 = iE + gl5.a.e(7, this.f401030i) + gl5.a.e(8, this.f401031m);
            String str11 = this.f401032n;
            if (str11 != null) {
                iE2 += gl5.a.j(9, str11);
            }
            String str12 = this.f401033o;
            return str12 != null ? iE2 + gl5.a.j(10, str12) : iE2;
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
        ht htVar = (ht) objArr[1];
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
                    htVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                htVar.f401025d = aVar3.k(iIntValue);
                return 0;
            case 3:
                htVar.f401026e = aVar3.k(iIntValue);
                return 0;
            case 4:
                htVar.f401027f = aVar3.g(iIntValue);
                return 0;
            case 5:
                htVar.f401028g = aVar3.k(iIntValue);
                return 0;
            case 6:
                htVar.f401029h = aVar3.k(iIntValue);
                return 0;
            case 7:
                htVar.f401030i = aVar3.g(iIntValue);
                return 0;
            case 8:
                htVar.f401031m = aVar3.g(iIntValue);
                return 0;
            case 9:
                htVar.f401032n = aVar3.k(iIntValue);
                return 0;
            case 10:
                htVar.f401033o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
