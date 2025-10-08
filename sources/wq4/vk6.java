package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vk6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412596d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f412597e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f412598f;

    /* renamed from: g, reason: collision with root package name */
    public String f412599g;

    /* renamed from: h, reason: collision with root package name */
    public String f412600h;

    /* renamed from: i, reason: collision with root package name */
    public String f412601i;

    /* renamed from: m, reason: collision with root package name */
    public String f412602m;

    /* renamed from: n, reason: collision with root package name */
    public String f412603n;

    /* renamed from: o, reason: collision with root package name */
    public String f412604o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vk6)) {
            return false;
        }
        vk6 vk6Var = (vk6) fVar;
        return oy0.f.a(this.BaseRequest, vk6Var.BaseRequest) && oy0.f.a(this.f412596d, vk6Var.f412596d) && oy0.f.a(this.f412597e, vk6Var.f412597e) && oy0.f.a(this.f412598f, vk6Var.f412598f) && oy0.f.a(this.f412599g, vk6Var.f412599g) && oy0.f.a(this.f412600h, vk6Var.f412600h) && oy0.f.a(this.f412601i, vk6Var.f412601i) && oy0.f.a(this.f412602m, vk6Var.f412602m) && oy0.f.a(this.f412603n, vk6Var.f412603n) && oy0.f.a(this.f412604o, vk6Var.f412604o);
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
            String str = this.f412596d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 2, this.f412597e);
            String str2 = this.f412598f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f412599g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f412600h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f412601i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f412602m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f412603n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f412604o;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str9 = this.f412596d;
            if (str9 != null) {
                i17 += gl5.a.j(2, str9);
            }
            int iG = i17 + gl5.a.g(3, 2, this.f412597e);
            String str10 = this.f412598f;
            if (str10 != null) {
                iG += gl5.a.j(4, str10);
            }
            String str11 = this.f412599g;
            if (str11 != null) {
                iG += gl5.a.j(5, str11);
            }
            String str12 = this.f412600h;
            if (str12 != null) {
                iG += gl5.a.j(6, str12);
            }
            String str13 = this.f412601i;
            if (str13 != null) {
                iG += gl5.a.j(7, str13);
            }
            String str14 = this.f412602m;
            if (str14 != null) {
                iG += gl5.a.j(8, str14);
            }
            String str15 = this.f412603n;
            if (str15 != null) {
                iG += gl5.a.j(9, str15);
            }
            String str16 = this.f412604o;
            return str16 != null ? iG + gl5.a.j(10, str16) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f412597e.clear();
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
        vk6 vk6Var = (vk6) objArr[1];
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
                    vk6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vk6Var.f412596d = aVar3.k(iIntValue);
                return 0;
            case 3:
                vk6Var.f412597e.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 4:
                vk6Var.f412598f = aVar3.k(iIntValue);
                return 0;
            case 5:
                vk6Var.f412599g = aVar3.k(iIntValue);
                return 0;
            case 6:
                vk6Var.f412600h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vk6Var.f412601i = aVar3.k(iIntValue);
                return 0;
            case 8:
                vk6Var.f412602m = aVar3.k(iIntValue);
                return 0;
            case 9:
                vk6Var.f412603n = aVar3.k(iIntValue);
                return 0;
            case 10:
                vk6Var.f412604o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
