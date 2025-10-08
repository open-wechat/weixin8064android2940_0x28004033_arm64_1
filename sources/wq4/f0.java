package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class f0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398674d = 268513600;

    /* renamed from: e, reason: collision with root package name */
    public String f398675e = "\u8bf7\u6c42\u4e0d\u6210\u529f\uff0c\u8bf7\u7a0d\u5019\u518d\u8bd5";

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f398676f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f398677g;

    /* renamed from: h, reason: collision with root package name */
    public String f398678h;

    /* renamed from: i, reason: collision with root package name */
    public int f398679i;

    /* renamed from: m, reason: collision with root package name */
    public int f398680m;

    /* renamed from: n, reason: collision with root package name */
    public String f398681n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) fVar;
        return oy0.f.a(this.BaseResponse, f0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f398674d), Integer.valueOf(f0Var.f398674d)) && oy0.f.a(this.f398675e, f0Var.f398675e) && oy0.f.a(this.f398676f, f0Var.f398676f) && oy0.f.a(this.f398677g, f0Var.f398677g) && oy0.f.a(this.f398678h, f0Var.f398678h) && oy0.f.a(Integer.valueOf(this.f398679i), Integer.valueOf(f0Var.f398679i)) && oy0.f.a(Integer.valueOf(this.f398680m), Integer.valueOf(f0Var.f398680m)) && oy0.f.a(this.f398681n, f0Var.f398681n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398676f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f398674d);
            String str = this.f398675e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            String str2 = this.f398677g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f398678h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f398679i);
            aVar.e(8, this.f398680m);
            String str4 = this.f398681n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398674d);
            String str5 = this.f398675e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList);
            String str6 = this.f398677g;
            if (str6 != null) {
                iG += gl5.a.j(5, str6);
            }
            String str7 = this.f398678h;
            if (str7 != null) {
                iG += gl5.a.j(6, str7);
            }
            int iE = iG + gl5.a.e(7, this.f398679i) + gl5.a.e(8, this.f398680m);
            String str8 = this.f398681n;
            return str8 != null ? iE + gl5.a.j(9, str8) : iE;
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
        f0 f0Var = (f0) objArr[1];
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
                    f0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                f0Var.f398674d = aVar3.g(iIntValue);
                return 0;
            case 3:
                f0Var.f398675e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    p pVar = new p();
                    if (bArr3 != null && bArr3.length > 0) {
                        pVar.parseFrom(bArr3);
                    }
                    f0Var.f398676f.add(pVar);
                }
                return 0;
            case 5:
                f0Var.f398677g = aVar3.k(iIntValue);
                return 0;
            case 6:
                f0Var.f398678h = aVar3.k(iIntValue);
                return 0;
            case 7:
                f0Var.f398679i = aVar3.g(iIntValue);
                return 0;
            case 8:
                f0Var.f398680m = aVar3.g(iIntValue);
                return 0;
            case 9:
                f0Var.f398681n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
