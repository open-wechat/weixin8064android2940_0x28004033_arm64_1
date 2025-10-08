package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class g35 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399592d;

    /* renamed from: e, reason: collision with root package name */
    public String f399593e;

    /* renamed from: f, reason: collision with root package name */
    public String f399594f;

    /* renamed from: g, reason: collision with root package name */
    public String f399595g;

    /* renamed from: h, reason: collision with root package name */
    public int f399596h;

    /* renamed from: i, reason: collision with root package name */
    public int f399597i;

    /* renamed from: m, reason: collision with root package name */
    public gy4 f399598m;

    /* renamed from: n, reason: collision with root package name */
    public e34 f399599n;

    /* renamed from: o, reason: collision with root package name */
    public String f399600o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g35)) {
            return false;
        }
        g35 g35Var = (g35) fVar;
        return oy0.f.a(this.BaseResponse, g35Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399592d), Integer.valueOf(g35Var.f399592d)) && oy0.f.a(this.f399593e, g35Var.f399593e) && oy0.f.a(this.f399594f, g35Var.f399594f) && oy0.f.a(this.f399595g, g35Var.f399595g) && oy0.f.a(Integer.valueOf(this.f399596h), Integer.valueOf(g35Var.f399596h)) && oy0.f.a(Integer.valueOf(this.f399597i), Integer.valueOf(g35Var.f399597i)) && oy0.f.a(this.f399598m, g35Var.f399598m) && oy0.f.a(this.f399599n, g35Var.f399599n) && oy0.f.a(this.f399600o, g35Var.f399600o);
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
            aVar.e(2, this.f399592d);
            String str = this.f399593e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399594f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f399595g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f399596h);
            aVar.e(7, this.f399597i);
            gy4 gy4Var = this.f399598m;
            if (gy4Var != null) {
                aVar.i(98, gy4Var.computeSize());
                this.f399598m.writeFields(aVar);
            }
            e34 e34Var = this.f399599n;
            if (e34Var != null) {
                aVar.i(99, e34Var.computeSize());
                this.f399599n.writeFields(aVar);
            }
            String str4 = this.f399600o;
            if (str4 != null) {
                aVar.j(100, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399592d);
            String str5 = this.f399593e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f399594f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f399595g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            int iE = i17 + gl5.a.e(6, this.f399596h) + gl5.a.e(7, this.f399597i);
            gy4 gy4Var2 = this.f399598m;
            if (gy4Var2 != null) {
                iE += gl5.a.i(98, gy4Var2.computeSize());
            }
            e34 e34Var2 = this.f399599n;
            if (e34Var2 != null) {
                iE += gl5.a.i(99, e34Var2.computeSize());
            }
            String str8 = this.f399600o;
            return str8 != null ? iE + gl5.a.j(100, str8) : iE;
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
        g35 g35Var = (g35) objArr[1];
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
                    g35Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                g35Var.f399592d = aVar3.g(iIntValue);
                return 0;
            case 3:
                g35Var.f399593e = aVar3.k(iIntValue);
                return 0;
            case 4:
                g35Var.f399594f = aVar3.k(iIntValue);
                return 0;
            case 5:
                g35Var.f399595g = aVar3.k(iIntValue);
                return 0;
            case 6:
                g35Var.f399596h = aVar3.g(iIntValue);
                return 0;
            case 7:
                g35Var.f399597i = aVar3.g(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 98:
                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                        int size2 = linkedListJ2.size();
                        for (int i19 = 0; i19 < size2; i19++) {
                            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                            gy4 gy4Var3 = new gy4();
                            if (bArr2 != null && bArr2.length > 0) {
                                gy4Var3.parseFrom(bArr2);
                            }
                            g35Var.f399598m = gy4Var3;
                        }
                        return 0;
                    case 99:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i26 = 0; i26 < size3; i26++) {
                            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                            e34 e34Var3 = new e34();
                            if (bArr3 != null && bArr3.length > 0) {
                                e34Var3.parseFrom(bArr3);
                            }
                            g35Var.f399599n = e34Var3;
                        }
                        return 0;
                    case 100:
                        g35Var.f399600o = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
