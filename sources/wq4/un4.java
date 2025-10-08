package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class un4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411795d;

    /* renamed from: e, reason: collision with root package name */
    public String f411796e;

    /* renamed from: f, reason: collision with root package name */
    public String f411797f;

    /* renamed from: g, reason: collision with root package name */
    public String f411798g;

    /* renamed from: h, reason: collision with root package name */
    public dy4 f411799h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f411800i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f411801m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof un4)) {
            return false;
        }
        un4 un4Var = (un4) fVar;
        return oy0.f.a(this.BaseResponse, un4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411795d), Integer.valueOf(un4Var.f411795d)) && oy0.f.a(this.f411796e, un4Var.f411796e) && oy0.f.a(this.f411797f, un4Var.f411797f) && oy0.f.a(this.f411798g, un4Var.f411798g) && oy0.f.a(this.f411799h, un4Var.f411799h) && oy0.f.a(Boolean.valueOf(this.f411800i), Boolean.valueOf(un4Var.f411800i)) && oy0.f.a(Boolean.valueOf(this.f411801m), Boolean.valueOf(un4Var.f411801m));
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
            aVar.e(2, this.f411795d);
            String str = this.f411796e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f411797f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f411798g;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            dy4 dy4Var = this.f411799h;
            if (dy4Var != null) {
                aVar.i(8, dy4Var.computeSize());
                this.f411799h.writeFields(aVar);
            }
            aVar.a(9, this.f411800i);
            aVar.a(10, this.f411801m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411795d);
            String str4 = this.f411796e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f411797f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f411798g;
            if (str6 != null) {
                i17 += gl5.a.j(7, str6);
            }
            dy4 dy4Var2 = this.f411799h;
            if (dy4Var2 != null) {
                i17 += gl5.a.i(8, dy4Var2.computeSize());
            }
            return i17 + gl5.a.a(9, this.f411800i) + gl5.a.a(10, this.f411801m);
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
        un4 un4Var = (un4) objArr[1];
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
                    un4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                un4Var.f411795d = aVar3.g(iIntValue);
                return 0;
            case 3:
                un4Var.f411796e = aVar3.k(iIntValue);
                return 0;
            case 4:
                un4Var.f411797f = aVar3.k(iIntValue);
                return 0;
            case 5:
            case 6:
            default:
                return -1;
            case 7:
                un4Var.f411798g = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    dy4 dy4Var3 = new dy4();
                    if (bArr2 != null && bArr2.length > 0) {
                        dy4Var3.parseFrom(bArr2);
                    }
                    un4Var.f411799h = dy4Var3;
                }
                return 0;
            case 9:
                un4Var.f411800i = aVar3.c(iIntValue);
                return 0;
            case 10:
                un4Var.f411801m = aVar3.c(iIntValue);
                return 0;
        }
    }
}
