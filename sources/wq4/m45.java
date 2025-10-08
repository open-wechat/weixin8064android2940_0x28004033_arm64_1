package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class m45 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404651d;

    /* renamed from: e, reason: collision with root package name */
    public String f404652e;

    /* renamed from: f, reason: collision with root package name */
    public String f404653f;

    /* renamed from: g, reason: collision with root package name */
    public String f404654g;

    /* renamed from: h, reason: collision with root package name */
    public String f404655h;

    /* renamed from: i, reason: collision with root package name */
    public jq f404656i;

    /* renamed from: m, reason: collision with root package name */
    public String f404657m;

    /* renamed from: n, reason: collision with root package name */
    public String f404658n;

    /* renamed from: o, reason: collision with root package name */
    public String f404659o;

    /* renamed from: p, reason: collision with root package name */
    public String f404660p;

    /* renamed from: q, reason: collision with root package name */
    public ya6 f404661q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m45)) {
            return false;
        }
        m45 m45Var = (m45) fVar;
        return oy0.f.a(this.BaseResponse, m45Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f404651d), Integer.valueOf(m45Var.f404651d)) && oy0.f.a(this.f404652e, m45Var.f404652e) && oy0.f.a(this.f404653f, m45Var.f404653f) && oy0.f.a(this.f404654g, m45Var.f404654g) && oy0.f.a(this.f404655h, m45Var.f404655h) && oy0.f.a(this.f404656i, m45Var.f404656i) && oy0.f.a(this.f404657m, m45Var.f404657m) && oy0.f.a(this.f404658n, m45Var.f404658n) && oy0.f.a(this.f404659o, m45Var.f404659o) && oy0.f.a(this.f404660p, m45Var.f404660p) && oy0.f.a(this.f404661q, m45Var.f404661q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f404651d);
            String str = this.f404652e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f404653f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f404654g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f404655h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            jq jqVar = this.f404656i;
            if (jqVar != null) {
                aVar.i(7, jqVar.computeSize());
                this.f404656i.writeFields(aVar);
            }
            String str5 = this.f404657m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f404658n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f404659o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f404660p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            ya6 ya6Var = this.f404661q;
            if (ya6Var != null) {
                aVar.i(12, ya6Var.computeSize());
                this.f404661q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404651d);
            String str9 = this.f404652e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f404653f;
            if (str10 != null) {
                i17 += gl5.a.j(4, str10);
            }
            String str11 = this.f404654g;
            if (str11 != null) {
                i17 += gl5.a.j(5, str11);
            }
            String str12 = this.f404655h;
            if (str12 != null) {
                i17 += gl5.a.j(6, str12);
            }
            jq jqVar2 = this.f404656i;
            if (jqVar2 != null) {
                i17 += gl5.a.i(7, jqVar2.computeSize());
            }
            String str13 = this.f404657m;
            if (str13 != null) {
                i17 += gl5.a.j(8, str13);
            }
            String str14 = this.f404658n;
            if (str14 != null) {
                i17 += gl5.a.j(9, str14);
            }
            String str15 = this.f404659o;
            if (str15 != null) {
                i17 += gl5.a.j(10, str15);
            }
            String str16 = this.f404660p;
            if (str16 != null) {
                i17 += gl5.a.j(11, str16);
            }
            ya6 ya6Var2 = this.f404661q;
            return ya6Var2 != null ? i17 + gl5.a.i(12, ya6Var2.computeSize()) : i17;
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
        m45 m45Var = (m45) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    m45Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                m45Var.f404651d = aVar3.g(iIntValue);
                return 0;
            case 3:
                m45Var.f404652e = aVar3.k(iIntValue);
                return 0;
            case 4:
                m45Var.f404653f = aVar3.k(iIntValue);
                return 0;
            case 5:
                m45Var.f404654g = aVar3.k(iIntValue);
                return 0;
            case 6:
                m45Var.f404655h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    jq jqVar3 = new jq();
                    if (bArr2 != null && bArr2.length > 0) {
                        jqVar3.parseFrom(bArr2);
                    }
                    m45Var.f404656i = jqVar3;
                }
                return 0;
            case 8:
                m45Var.f404657m = aVar3.k(iIntValue);
                return 0;
            case 9:
                m45Var.f404658n = aVar3.k(iIntValue);
                return 0;
            case 10:
                m45Var.f404659o = aVar3.k(iIntValue);
                return 0;
            case 11:
                m45Var.f404660p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ya6 ya6Var3 = new ya6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ya6Var3.parseFrom(bArr3);
                    }
                    m45Var.f404661q = ya6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
