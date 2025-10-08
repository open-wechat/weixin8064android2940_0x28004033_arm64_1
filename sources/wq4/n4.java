package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class n4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f405361d;

    /* renamed from: e, reason: collision with root package name */
    public String f405362e;

    /* renamed from: f, reason: collision with root package name */
    public String f405363f;

    /* renamed from: g, reason: collision with root package name */
    public String f405364g;

    /* renamed from: h, reason: collision with root package name */
    public int f405365h;

    /* renamed from: i, reason: collision with root package name */
    public String f405366i;

    /* renamed from: m, reason: collision with root package name */
    public int f405367m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n4)) {
            return false;
        }
        n4 n4Var = (n4) fVar;
        return oy0.f.a(this.BaseRequest, n4Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f405361d), Long.valueOf(n4Var.f405361d)) && oy0.f.a(this.f405362e, n4Var.f405362e) && oy0.f.a(this.f405363f, n4Var.f405363f) && oy0.f.a(this.f405364g, n4Var.f405364g) && oy0.f.a(Integer.valueOf(this.f405365h), Integer.valueOf(n4Var.f405365h)) && oy0.f.a(this.f405366i, n4Var.f405366i) && oy0.f.a(Integer.valueOf(this.f405367m), Integer.valueOf(n4Var.f405367m));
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
            aVar.h(2, this.f405361d);
            String str = this.f405362e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f405363f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f405364g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f405365h);
            String str4 = this.f405366i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f405367m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f405361d);
            String str5 = this.f405362e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f405363f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f405364g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            int iE = i17 + gl5.a.e(6, this.f405365h);
            String str8 = this.f405366i;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            return iE + gl5.a.e(8, this.f405367m);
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
        n4 n4Var = (n4) objArr[1];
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
                    n4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                n4Var.f405361d = aVar3.i(iIntValue);
                return 0;
            case 3:
                n4Var.f405362e = aVar3.k(iIntValue);
                return 0;
            case 4:
                n4Var.f405363f = aVar3.k(iIntValue);
                return 0;
            case 5:
                n4Var.f405364g = aVar3.k(iIntValue);
                return 0;
            case 6:
                n4Var.f405365h = aVar3.g(iIntValue);
                return 0;
            case 7:
                n4Var.f405366i = aVar3.k(iIntValue);
                return 0;
            case 8:
                n4Var.f405367m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
