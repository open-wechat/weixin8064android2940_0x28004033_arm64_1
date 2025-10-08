package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class zu extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f416384d;

    /* renamed from: e, reason: collision with root package name */
    public String f416385e;

    /* renamed from: f, reason: collision with root package name */
    public String f416386f;

    /* renamed from: g, reason: collision with root package name */
    public String f416387g;

    /* renamed from: h, reason: collision with root package name */
    public int f416388h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f416389i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f416390m;

    /* renamed from: n, reason: collision with root package name */
    public int f416391n;

    /* renamed from: o, reason: collision with root package name */
    public String f416392o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zu)) {
            return false;
        }
        zu zuVar = (zu) fVar;
        return oy0.f.a(this.BaseResponse, zuVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f416384d), Integer.valueOf(zuVar.f416384d)) && oy0.f.a(this.f416385e, zuVar.f416385e) && oy0.f.a(this.f416386f, zuVar.f416386f) && oy0.f.a(this.f416387g, zuVar.f416387g) && oy0.f.a(Integer.valueOf(this.f416388h), Integer.valueOf(zuVar.f416388h)) && oy0.f.a(this.f416389i, zuVar.f416389i) && oy0.f.a(this.f416390m, zuVar.f416390m) && oy0.f.a(Integer.valueOf(this.f416391n), Integer.valueOf(zuVar.f416391n)) && oy0.f.a(this.f416392o, zuVar.f416392o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416389i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f416384d);
            String str = this.f416385e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f416386f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f416387g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f416388h);
            aVar.g(7, 2, linkedList);
            String str4 = this.f416390m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f416391n);
            String str5 = this.f416392o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f416384d);
            String str6 = this.f416385e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f416386f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f416387g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            int iE = i17 + gl5.a.e(6, this.f416388h) + gl5.a.g(7, 2, linkedList);
            String str9 = this.f416390m;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            int iE2 = iE + gl5.a.e(9, this.f416391n);
            String str10 = this.f416392o;
            return str10 != null ? iE2 + gl5.a.j(10, str10) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        zu zuVar = (zu) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    zuVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                zuVar.f416384d = aVar3.g(iIntValue);
                return 0;
            case 3:
                zuVar.f416385e = aVar3.k(iIntValue);
                return 0;
            case 4:
                zuVar.f416386f = aVar3.k(iIntValue);
                return 0;
            case 5:
                zuVar.f416387g = aVar3.k(iIntValue);
                return 0;
            case 6:
                zuVar.f416388h = aVar3.g(iIntValue);
                return 0;
            case 7:
                zuVar.f416389i.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 8:
                zuVar.f416390m = aVar3.k(iIntValue);
                return 0;
            case 9:
                zuVar.f416391n = aVar3.g(iIntValue);
                return 0;
            case 10:
                zuVar.f416392o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
