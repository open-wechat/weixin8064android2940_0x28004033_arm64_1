package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class gw extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400334d;

    /* renamed from: e, reason: collision with root package name */
    public int f400335e;

    /* renamed from: f, reason: collision with root package name */
    public long f400336f;

    /* renamed from: g, reason: collision with root package name */
    public int f400337g;

    /* renamed from: h, reason: collision with root package name */
    public String f400338h;

    /* renamed from: i, reason: collision with root package name */
    public String f400339i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f400340m;

    /* renamed from: n, reason: collision with root package name */
    public int f400341n;

    /* renamed from: o, reason: collision with root package name */
    public String f400342o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gw)) {
            return false;
        }
        gw gwVar = (gw) fVar;
        return oy0.f.a(this.BaseRequest, gwVar.BaseRequest) && oy0.f.a(this.f400334d, gwVar.f400334d) && oy0.f.a(Integer.valueOf(this.f400335e), Integer.valueOf(gwVar.f400335e)) && oy0.f.a(Long.valueOf(this.f400336f), Long.valueOf(gwVar.f400336f)) && oy0.f.a(Integer.valueOf(this.f400337g), Integer.valueOf(gwVar.f400337g)) && oy0.f.a(this.f400338h, gwVar.f400338h) && oy0.f.a(this.f400339i, gwVar.f400339i) && oy0.f.a(this.f400340m, gwVar.f400340m) && oy0.f.a(Integer.valueOf(this.f400341n), Integer.valueOf(gwVar.f400341n)) && oy0.f.a(this.f400342o, gwVar.f400342o);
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
            String str = this.f400334d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f400335e);
            aVar.h(4, this.f400336f);
            aVar.e(5, this.f400337g);
            String str2 = this.f400338h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f400339i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            nh5 nh5Var = this.f400340m;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f400340m.writeFields(aVar);
            }
            aVar.e(9, this.f400341n);
            String str4 = this.f400342o;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f400334d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f400335e) + gl5.a.h(4, this.f400336f) + gl5.a.e(5, this.f400337g);
            String str6 = this.f400338h;
            if (str6 != null) {
                iE += gl5.a.j(6, str6);
            }
            String str7 = this.f400339i;
            if (str7 != null) {
                iE += gl5.a.j(7, str7);
            }
            nh5 nh5Var2 = this.f400340m;
            if (nh5Var2 != null) {
                iE += gl5.a.i(8, nh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(9, this.f400341n);
            String str8 = this.f400342o;
            return str8 != null ? iE2 + gl5.a.j(10, str8) : iE2;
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
        gw gwVar = (gw) objArr[1];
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
                    gwVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gwVar.f400334d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gwVar.f400335e = aVar3.g(iIntValue);
                return 0;
            case 4:
                gwVar.f400336f = aVar3.i(iIntValue);
                return 0;
            case 5:
                gwVar.f400337g = aVar3.g(iIntValue);
                return 0;
            case 6:
                gwVar.f400338h = aVar3.k(iIntValue);
                return 0;
            case 7:
                gwVar.f400339i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    gwVar.f400340m = nh5Var3;
                }
                return 0;
            case 9:
                gwVar.f400341n = aVar3.g(iIntValue);
                return 0;
            case 10:
                gwVar.f400342o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
