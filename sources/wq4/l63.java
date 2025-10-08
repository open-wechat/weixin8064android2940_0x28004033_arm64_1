package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class l63 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403795d;

    /* renamed from: e, reason: collision with root package name */
    public String f403796e;

    /* renamed from: f, reason: collision with root package name */
    public int f403797f;

    /* renamed from: g, reason: collision with root package name */
    public String f403798g;

    /* renamed from: h, reason: collision with root package name */
    public String f403799h;

    /* renamed from: i, reason: collision with root package name */
    public String f403800i;

    /* renamed from: m, reason: collision with root package name */
    public String f403801m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l63)) {
            return false;
        }
        l63 l63Var = (l63) fVar;
        return oy0.f.a(this.BaseResponse, l63Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f403795d), Integer.valueOf(l63Var.f403795d)) && oy0.f.a(this.f403796e, l63Var.f403796e) && oy0.f.a(Integer.valueOf(this.f403797f), Integer.valueOf(l63Var.f403797f)) && oy0.f.a(this.f403798g, l63Var.f403798g) && oy0.f.a(this.f403799h, l63Var.f403799h) && oy0.f.a(this.f403800i, l63Var.f403800i) && oy0.f.a(this.f403801m, l63Var.f403801m);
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
            aVar.e(2, this.f403795d);
            String str = this.f403796e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f403797f);
            String str2 = this.f403798g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f403799h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f403800i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f403801m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403795d);
            String str6 = this.f403796e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iE = i17 + gl5.a.e(4, this.f403797f);
            String str7 = this.f403798g;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f403799h;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            String str9 = this.f403800i;
            if (str9 != null) {
                iE += gl5.a.j(7, str9);
            }
            String str10 = this.f403801m;
            return str10 != null ? iE + gl5.a.j(8, str10) : iE;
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
        l63 l63Var = (l63) objArr[1];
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
                    l63Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                l63Var.f403795d = aVar3.g(iIntValue);
                return 0;
            case 3:
                l63Var.f403796e = aVar3.k(iIntValue);
                return 0;
            case 4:
                l63Var.f403797f = aVar3.g(iIntValue);
                return 0;
            case 5:
                l63Var.f403798g = aVar3.k(iIntValue);
                return 0;
            case 6:
                l63Var.f403799h = aVar3.k(iIntValue);
                return 0;
            case 7:
                l63Var.f403800i = aVar3.k(iIntValue);
                return 0;
            case 8:
                l63Var.f403801m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
