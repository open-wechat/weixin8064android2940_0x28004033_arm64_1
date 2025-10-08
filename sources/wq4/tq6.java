package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class tq6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f410952d;

    /* renamed from: e, reason: collision with root package name */
    public int f410953e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f410954f;

    /* renamed from: g, reason: collision with root package name */
    public hp6 f410955g;

    /* renamed from: h, reason: collision with root package name */
    public long f410956h;

    /* renamed from: i, reason: collision with root package name */
    public int f410957i;

    /* renamed from: m, reason: collision with root package name */
    public long f410958m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tq6)) {
            return false;
        }
        tq6 tq6Var = (tq6) fVar;
        return oy0.f.a(this.BaseRequest, tq6Var.BaseRequest) && oy0.f.a(this.f410952d, tq6Var.f410952d) && oy0.f.a(Integer.valueOf(this.f410953e), Integer.valueOf(tq6Var.f410953e)) && oy0.f.a(this.f410954f, tq6Var.f410954f) && oy0.f.a(this.f410955g, tq6Var.f410955g) && oy0.f.a(Long.valueOf(this.f410956h), Long.valueOf(tq6Var.f410956h)) && oy0.f.a(Integer.valueOf(this.f410957i), Integer.valueOf(tq6Var.f410957i)) && oy0.f.a(Long.valueOf(this.f410958m), Long.valueOf(tq6Var.f410958m));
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
            String str = this.f410952d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f410953e);
            nh5 nh5Var = this.f410954f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f410954f.writeFields(aVar);
            }
            hp6 hp6Var = this.f410955g;
            if (hp6Var != null) {
                aVar.i(5, hp6Var.computeSize());
                this.f410955g.writeFields(aVar);
            }
            aVar.h(6, this.f410956h);
            aVar.e(7, this.f410957i);
            aVar.h(8, this.f410958m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f410952d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f410953e);
            nh5 nh5Var2 = this.f410954f;
            if (nh5Var2 != null) {
                iE += gl5.a.i(4, nh5Var2.computeSize());
            }
            hp6 hp6Var2 = this.f410955g;
            if (hp6Var2 != null) {
                iE += gl5.a.i(5, hp6Var2.computeSize());
            }
            return iE + gl5.a.h(6, this.f410956h) + gl5.a.e(7, this.f410957i) + gl5.a.h(8, this.f410958m);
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
        tq6 tq6Var = (tq6) objArr[1];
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
                    tq6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                tq6Var.f410952d = aVar3.k(iIntValue);
                return 0;
            case 3:
                tq6Var.f410953e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    tq6Var.f410954f = nh5Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    hp6 hp6Var3 = new hp6();
                    if (bArr3 != null && bArr3.length > 0) {
                        hp6Var3.parseFrom(bArr3);
                    }
                    tq6Var.f410955g = hp6Var3;
                }
                return 0;
            case 6:
                tq6Var.f410956h = aVar3.i(iIntValue);
                return 0;
            case 7:
                tq6Var.f410957i = aVar3.g(iIntValue);
                return 0;
            case 8:
                tq6Var.f410958m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
