package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class c02 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f396024d;

    /* renamed from: e, reason: collision with root package name */
    public String f396025e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396026f;

    /* renamed from: g, reason: collision with root package name */
    public String f396027g;

    /* renamed from: h, reason: collision with root package name */
    public String f396028h;

    /* renamed from: i, reason: collision with root package name */
    public long f396029i;

    /* renamed from: m, reason: collision with root package name */
    public long f396030m;

    /* renamed from: n, reason: collision with root package name */
    public String f396031n;

    /* renamed from: o, reason: collision with root package name */
    public int f396032o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c02)) {
            return false;
        }
        c02 c02Var = (c02) fVar;
        return oy0.f.a(this.BaseRequest, c02Var.BaseRequest) && oy0.f.a(this.f396024d, c02Var.f396024d) && oy0.f.a(this.f396025e, c02Var.f396025e) && oy0.f.a(this.f396026f, c02Var.f396026f) && oy0.f.a(this.f396027g, c02Var.f396027g) && oy0.f.a(this.f396028h, c02Var.f396028h) && oy0.f.a(Long.valueOf(this.f396029i), Long.valueOf(c02Var.f396029i)) && oy0.f.a(Long.valueOf(this.f396030m), Long.valueOf(c02Var.f396030m)) && oy0.f.a(this.f396031n, c02Var.f396031n) && oy0.f.a(Integer.valueOf(this.f396032o), Integer.valueOf(c02Var.f396032o));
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
            rq0 rq0Var = this.f396024d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f396024d.writeFields(aVar);
            }
            String str = this.f396025e;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f396026f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            String str2 = this.f396027g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f396028h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.h(7, this.f396029i);
            aVar.h(8, this.f396030m);
            String str4 = this.f396031n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f396032o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f396024d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str5 = this.f396025e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f396026f;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            String str6 = this.f396027g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            String str7 = this.f396028h;
            if (str7 != null) {
                i17 += gl5.a.j(6, str7);
            }
            int iH = i17 + gl5.a.h(7, this.f396029i) + gl5.a.h(8, this.f396030m);
            String str8 = this.f396031n;
            if (str8 != null) {
                iH += gl5.a.j(9, str8);
            }
            return iH + gl5.a.e(10, this.f396032o);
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
        c02 c02Var = (c02) objArr[1];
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
                    c02Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr2 != null && bArr2.length > 0) {
                        rq0Var3.parseFrom(bArr2);
                    }
                    c02Var.f396024d = rq0Var3;
                }
                return 0;
            case 3:
                c02Var.f396025e = aVar3.k(iIntValue);
                return 0;
            case 4:
                c02Var.f396026f = aVar3.d(iIntValue);
                return 0;
            case 5:
                c02Var.f396027g = aVar3.k(iIntValue);
                return 0;
            case 6:
                c02Var.f396028h = aVar3.k(iIntValue);
                return 0;
            case 7:
                c02Var.f396029i = aVar3.i(iIntValue);
                return 0;
            case 8:
                c02Var.f396030m = aVar3.i(iIntValue);
                return 0;
            case 9:
                c02Var.f396031n = aVar3.k(iIntValue);
                return 0;
            case 10:
                c02Var.f396032o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
