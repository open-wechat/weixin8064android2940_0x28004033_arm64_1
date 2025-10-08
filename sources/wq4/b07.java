package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b07 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f395218d;

    /* renamed from: e, reason: collision with root package name */
    public String f395219e;

    /* renamed from: f, reason: collision with root package name */
    public int f395220f;

    /* renamed from: g, reason: collision with root package name */
    public int f395221g;

    /* renamed from: h, reason: collision with root package name */
    public int f395222h;

    /* renamed from: i, reason: collision with root package name */
    public int f395223i;

    /* renamed from: m, reason: collision with root package name */
    public String f395224m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b07)) {
            return false;
        }
        b07 b07Var = (b07) fVar;
        return oy0.f.a(this.BaseResponse, b07Var.BaseResponse) && oy0.f.a(this.f395218d, b07Var.f395218d) && oy0.f.a(this.f395219e, b07Var.f395219e) && oy0.f.a(Integer.valueOf(this.f395220f), Integer.valueOf(b07Var.f395220f)) && oy0.f.a(Integer.valueOf(this.f395221g), Integer.valueOf(b07Var.f395221g)) && oy0.f.a(Integer.valueOf(this.f395222h), Integer.valueOf(b07Var.f395222h)) && oy0.f.a(Integer.valueOf(this.f395223i), Integer.valueOf(b07Var.f395223i)) && oy0.f.a(this.f395224m, b07Var.f395224m);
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
            String str = this.f395218d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395219e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f395220f);
            aVar.e(5, this.f395221g);
            aVar.e(6, this.f395222h);
            aVar.e(7, this.f395223i);
            String str3 = this.f395224m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f395218d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f395219e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f395220f) + gl5.a.e(5, this.f395221g) + gl5.a.e(6, this.f395222h) + gl5.a.e(7, this.f395223i);
            String str6 = this.f395224m;
            return str6 != null ? iE + gl5.a.j(8, str6) : iE;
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
        b07 b07Var = (b07) objArr[1];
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
                    b07Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                b07Var.f395218d = aVar3.k(iIntValue);
                return 0;
            case 3:
                b07Var.f395219e = aVar3.k(iIntValue);
                return 0;
            case 4:
                b07Var.f395220f = aVar3.g(iIntValue);
                return 0;
            case 5:
                b07Var.f395221g = aVar3.g(iIntValue);
                return 0;
            case 6:
                b07Var.f395222h = aVar3.g(iIntValue);
                return 0;
            case 7:
                b07Var.f395223i = aVar3.g(iIntValue);
                return 0;
            case 8:
                b07Var.f395224m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
