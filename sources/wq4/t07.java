package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class t07 extends df5 {

    /* renamed from: d */
    public String f410372d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f410373e;

    /* renamed from: f */
    public String f410374f;

    /* renamed from: g */
    public String f410375g;

    /* renamed from: h */
    public int f410376h;

    /* renamed from: i */
    public u20 f410377i;

    /* renamed from: m */
    public b17 f410378m;

    /* renamed from: n */
    public String f410379n;

    /* renamed from: o */
    public String f410380o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t07)) {
            return false;
        }
        t07 t07Var = (t07) fVar;
        return oy0.f.a(this.BaseRequest, t07Var.BaseRequest) && oy0.f.a(this.f410372d, t07Var.f410372d) && oy0.f.a(this.f410373e, t07Var.f410373e) && oy0.f.a(this.f410374f, t07Var.f410374f) && oy0.f.a(this.f410375g, t07Var.f410375g) && oy0.f.a(Integer.valueOf(this.f410376h), Integer.valueOf(t07Var.f410376h)) && oy0.f.a(this.f410377i, t07Var.f410377i) && oy0.f.a(this.f410378m, t07Var.f410378m) && oy0.f.a(this.f410379n, t07Var.f410379n) && oy0.f.a(this.f410380o, t07Var.f410380o);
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
            String str = this.f410372d;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f410373e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            String str2 = this.f410374f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f410375g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f410376h);
            u20 u20Var = this.f410377i;
            if (u20Var != null) {
                aVar.i(7, u20Var.computeSize());
                this.f410377i.writeFields(aVar);
            }
            b17 b17Var = this.f410378m;
            if (b17Var != null) {
                aVar.i(8, b17Var.computeSize());
                this.f410378m.writeFields(aVar);
            }
            String str4 = this.f410379n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f410380o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f410372d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f410373e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            String str7 = this.f410374f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f410375g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            int iE = i17 + gl5.a.e(6, this.f410376h);
            u20 u20Var2 = this.f410377i;
            if (u20Var2 != null) {
                iE += gl5.a.i(7, u20Var2.computeSize());
            }
            b17 b17Var2 = this.f410378m;
            if (b17Var2 != null) {
                iE += gl5.a.i(8, b17Var2.computeSize());
            }
            String str9 = this.f410379n;
            if (str9 != null) {
                iE += gl5.a.j(9, str9);
            }
            String str10 = this.f410380o;
            return str10 != null ? iE + gl5.a.j(10, str10) : iE;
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
        t07 t07Var = (t07) objArr[1];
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
                    t07Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                t07Var.f410372d = aVar3.k(iIntValue);
                return 0;
            case 3:
                t07Var.f410373e = aVar3.d(iIntValue);
                return 0;
            case 4:
                t07Var.f410374f = aVar3.k(iIntValue);
                return 0;
            case 5:
                t07Var.f410375g = aVar3.k(iIntValue);
                return 0;
            case 6:
                t07Var.f410376h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    u20 u20Var3 = new u20();
                    if (bArr2 != null && bArr2.length > 0) {
                        u20Var3.parseFrom(bArr2);
                    }
                    t07Var.f410377i = u20Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    b17 b17Var3 = new b17();
                    if (bArr3 != null && bArr3.length > 0) {
                        b17Var3.parseFrom(bArr3);
                    }
                    t07Var.f410378m = b17Var3;
                }
                return 0;
            case 9:
                t07Var.f410379n = aVar3.k(iIntValue);
                return 0;
            case 10:
                t07Var.f410380o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
