package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k55 extends yf5 {

    /* renamed from: f, reason: collision with root package name */
    public long f402912f;

    /* renamed from: g, reason: collision with root package name */
    public String f402913g;

    /* renamed from: i, reason: collision with root package name */
    public String f402915i;

    /* renamed from: m, reason: collision with root package name */
    public String f402916m;

    /* renamed from: n, reason: collision with root package name */
    public qo5 f402917n;

    /* renamed from: o, reason: collision with root package name */
    public String f402918o;

    /* renamed from: p, reason: collision with root package name */
    public q f402919p;

    /* renamed from: q, reason: collision with root package name */
    public fl4 f402920q;

    /* renamed from: d, reason: collision with root package name */
    public int f402910d = 268513600;

    /* renamed from: e, reason: collision with root package name */
    public String f402911e = "\u8bf7\u6c42\u4e0d\u6210\u529f\uff0c\u8bf7\u7a0d\u5019\u518d\u8bd5";

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f402914h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k55)) {
            return false;
        }
        k55 k55Var = (k55) fVar;
        return oy0.f.a(this.BaseResponse, k55Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402910d), Integer.valueOf(k55Var.f402910d)) && oy0.f.a(this.f402911e, k55Var.f402911e) && oy0.f.a(Long.valueOf(this.f402912f), Long.valueOf(k55Var.f402912f)) && oy0.f.a(this.f402913g, k55Var.f402913g) && oy0.f.a(this.f402914h, k55Var.f402914h) && oy0.f.a(this.f402915i, k55Var.f402915i) && oy0.f.a(this.f402916m, k55Var.f402916m) && oy0.f.a(this.f402917n, k55Var.f402917n) && oy0.f.a(this.f402918o, k55Var.f402918o) && oy0.f.a(this.f402919p, k55Var.f402919p) && oy0.f.a(this.f402920q, k55Var.f402920q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402914h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f402910d);
            String str = this.f402911e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f402912f);
            String str2 = this.f402913g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.g(6, 8, linkedList);
            String str3 = this.f402915i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f402916m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            qo5 qo5Var = this.f402917n;
            if (qo5Var != null) {
                aVar.i(9, qo5Var.computeSize());
                this.f402917n.writeFields(aVar);
            }
            String str5 = this.f402918o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            q qVar = this.f402919p;
            if (qVar != null) {
                aVar.i(11, qVar.computeSize());
                this.f402919p.writeFields(aVar);
            }
            fl4 fl4Var = this.f402920q;
            if (fl4Var == null) {
                return 0;
            }
            aVar.i(12, fl4Var.computeSize());
            this.f402920q.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402910d);
            String str6 = this.f402911e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iH = i17 + gl5.a.h(4, this.f402912f);
            String str7 = this.f402913g;
            if (str7 != null) {
                iH += gl5.a.j(5, str7);
            }
            int iG = iH + gl5.a.g(6, 8, linkedList);
            String str8 = this.f402915i;
            if (str8 != null) {
                iG += gl5.a.j(7, str8);
            }
            String str9 = this.f402916m;
            if (str9 != null) {
                iG += gl5.a.j(8, str9);
            }
            qo5 qo5Var2 = this.f402917n;
            if (qo5Var2 != null) {
                iG += gl5.a.i(9, qo5Var2.computeSize());
            }
            String str10 = this.f402918o;
            if (str10 != null) {
                iG += gl5.a.j(10, str10);
            }
            q qVar2 = this.f402919p;
            if (qVar2 != null) {
                iG += gl5.a.i(11, qVar2.computeSize());
            }
            fl4 fl4Var2 = this.f402920q;
            return fl4Var2 != null ? iG + gl5.a.i(12, fl4Var2.computeSize()) : iG;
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
        k55 k55Var = (k55) objArr[1];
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
                    k55Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                k55Var.f402910d = aVar3.g(iIntValue);
                return 0;
            case 3:
                k55Var.f402911e = aVar3.k(iIntValue);
                return 0;
            case 4:
                k55Var.f402912f = aVar3.i(iIntValue);
                return 0;
            case 5:
                k55Var.f402913g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    o oVar = new o();
                    if (bArr3 != null && bArr3.length > 0) {
                        oVar.parseFrom(bArr3);
                    }
                    k55Var.f402914h.add(oVar);
                }
                return 0;
            case 7:
                k55Var.f402915i = aVar3.k(iIntValue);
                return 0;
            case 8:
                k55Var.f402916m = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    qo5 qo5Var3 = new qo5();
                    if (bArr4 != null && bArr4.length > 0) {
                        qo5Var3.parseFrom(bArr4);
                    }
                    k55Var.f402917n = qo5Var3;
                }
                return 0;
            case 10:
                k55Var.f402918o = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    q qVar3 = new q();
                    if (bArr5 != null && bArr5.length > 0) {
                        qVar3.parseFrom(bArr5);
                    }
                    k55Var.f402919p = qVar3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    fl4 fl4Var3 = new fl4();
                    if (bArr6 != null && bArr6.length > 0) {
                        fl4Var3.parseFrom(bArr6);
                    }
                    k55Var.f402920q = fl4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
