package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class sz6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f410342d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f410343e;

    /* renamed from: f, reason: collision with root package name */
    public String f410344f;

    /* renamed from: g, reason: collision with root package name */
    public String f410345g;

    /* renamed from: h, reason: collision with root package name */
    public String f410346h;

    /* renamed from: i, reason: collision with root package name */
    public String f410347i;

    /* renamed from: m, reason: collision with root package name */
    public int f410348m;

    /* renamed from: n, reason: collision with root package name */
    public String f410349n;

    /* renamed from: o, reason: collision with root package name */
    public String f410350o;

    /* renamed from: p, reason: collision with root package name */
    public String f410351p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sz6)) {
            return false;
        }
        sz6 sz6Var = (sz6) fVar;
        return oy0.f.a(this.BaseRequest, sz6Var.BaseRequest) && oy0.f.a(this.f410342d, sz6Var.f410342d) && oy0.f.a(this.f410343e, sz6Var.f410343e) && oy0.f.a(this.f410344f, sz6Var.f410344f) && oy0.f.a(this.f410345g, sz6Var.f410345g) && oy0.f.a(this.f410346h, sz6Var.f410346h) && oy0.f.a(this.f410347i, sz6Var.f410347i) && oy0.f.a(Integer.valueOf(this.f410348m), Integer.valueOf(sz6Var.f410348m)) && oy0.f.a(this.f410349n, sz6Var.f410349n) && oy0.f.a(this.f410350o, sz6Var.f410350o) && oy0.f.a(this.f410351p, sz6Var.f410351p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410342d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f410343e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f410344f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f410345g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f410346h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f410347i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f410348m);
            String str6 = this.f410349n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f410350o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f410351p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str9 = this.f410343e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f410344f;
            if (str10 != null) {
                i17 += gl5.a.j(4, str10);
            }
            String str11 = this.f410345g;
            if (str11 != null) {
                i17 += gl5.a.j(5, str11);
            }
            String str12 = this.f410346h;
            if (str12 != null) {
                i17 += gl5.a.j(6, str12);
            }
            String str13 = this.f410347i;
            if (str13 != null) {
                i17 += gl5.a.j(7, str13);
            }
            int iE = i17 + gl5.a.e(8, this.f410348m);
            String str14 = this.f410349n;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            String str15 = this.f410350o;
            if (str15 != null) {
                iE += gl5.a.j(10, str15);
            }
            String str16 = this.f410351p;
            return str16 != null ? iE + gl5.a.j(11, str16) : iE;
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
        sz6 sz6Var = (sz6) objArr[1];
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
                    sz6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rz6 rz6Var = new rz6();
                    if (bArr3 != null && bArr3.length > 0) {
                        rz6Var.parseFrom(bArr3);
                    }
                    sz6Var.f410342d.add(rz6Var);
                }
                return 0;
            case 3:
                sz6Var.f410343e = aVar3.k(iIntValue);
                return 0;
            case 4:
                sz6Var.f410344f = aVar3.k(iIntValue);
                return 0;
            case 5:
                sz6Var.f410345g = aVar3.k(iIntValue);
                return 0;
            case 6:
                sz6Var.f410346h = aVar3.k(iIntValue);
                return 0;
            case 7:
                sz6Var.f410347i = aVar3.k(iIntValue);
                return 0;
            case 8:
                sz6Var.f410348m = aVar3.g(iIntValue);
                return 0;
            case 9:
                sz6Var.f410349n = aVar3.k(iIntValue);
                return 0;
            case 10:
                sz6Var.f410350o = aVar3.k(iIntValue);
                return 0;
            case 11:
                sz6Var.f410351p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
