package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class g33 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f399583d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f399584e;

    /* renamed from: f, reason: collision with root package name */
    public String f399585f;

    /* renamed from: g, reason: collision with root package name */
    public String f399586g;

    /* renamed from: h, reason: collision with root package name */
    public String f399587h;

    /* renamed from: i, reason: collision with root package name */
    public String f399588i;

    /* renamed from: m, reason: collision with root package name */
    public String f399589m;

    /* renamed from: n, reason: collision with root package name */
    public String f399590n;

    /* renamed from: o, reason: collision with root package name */
    public int f399591o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g33)) {
            return false;
        }
        g33 g33Var = (g33) fVar;
        return oy0.f.a(this.BaseRequest, g33Var.BaseRequest) && oy0.f.a(this.f399583d, g33Var.f399583d) && oy0.f.a(Integer.valueOf(this.f399584e), Integer.valueOf(g33Var.f399584e)) && oy0.f.a(this.f399585f, g33Var.f399585f) && oy0.f.a(this.f399586g, g33Var.f399586g) && oy0.f.a(this.f399587h, g33Var.f399587h) && oy0.f.a(this.f399588i, g33Var.f399588i) && oy0.f.a(this.f399589m, g33Var.f399589m) && oy0.f.a(this.f399590n, g33Var.f399590n) && oy0.f.a(Integer.valueOf(this.f399591o), Integer.valueOf(g33Var.f399591o));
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
            aVar.g(2, 8, this.f399583d);
            aVar.e(3, this.f399584e);
            String str = this.f399585f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f399586g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f399587h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f399588i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f399589m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f399590n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            aVar.e(10, this.f399591o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 8, this.f399583d) + gl5.a.e(3, this.f399584e);
            String str7 = this.f399585f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f399586g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            String str9 = this.f399587h;
            if (str9 != null) {
                i17 += gl5.a.j(6, str9);
            }
            String str10 = this.f399588i;
            if (str10 != null) {
                i17 += gl5.a.j(7, str10);
            }
            String str11 = this.f399589m;
            if (str11 != null) {
                i17 += gl5.a.j(8, str11);
            }
            String str12 = this.f399590n;
            if (str12 != null) {
                i17 += gl5.a.j(9, str12);
            }
            return i17 + gl5.a.e(10, this.f399591o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f399583d.clear();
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
        g33 g33Var = (g33) objArr[1];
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
                    g33Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    pr prVar = new pr();
                    if (bArr3 != null && bArr3.length > 0) {
                        prVar.parseFrom(bArr3);
                    }
                    g33Var.f399583d.add(prVar);
                }
                return 0;
            case 3:
                g33Var.f399584e = aVar3.g(iIntValue);
                return 0;
            case 4:
                g33Var.f399585f = aVar3.k(iIntValue);
                return 0;
            case 5:
                g33Var.f399586g = aVar3.k(iIntValue);
                return 0;
            case 6:
                g33Var.f399587h = aVar3.k(iIntValue);
                return 0;
            case 7:
                g33Var.f399588i = aVar3.k(iIntValue);
                return 0;
            case 8:
                g33Var.f399589m = aVar3.k(iIntValue);
                return 0;
            case 9:
                g33Var.f399590n = aVar3.k(iIntValue);
                return 0;
            case 10:
                g33Var.f399591o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
