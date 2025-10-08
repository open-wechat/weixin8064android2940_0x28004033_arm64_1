package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class sp1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f410065d;

    /* renamed from: e, reason: collision with root package name */
    public String f410066e;

    /* renamed from: f, reason: collision with root package name */
    public long f410067f;

    /* renamed from: g, reason: collision with root package name */
    public long f410068g;

    /* renamed from: h, reason: collision with root package name */
    public String f410069h;

    /* renamed from: i, reason: collision with root package name */
    public int f410070i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f410071m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f410072n;

    /* renamed from: o, reason: collision with root package name */
    public int f410073o;

    /* renamed from: p, reason: collision with root package name */
    public int f410074p;

    /* renamed from: q, reason: collision with root package name */
    public long f410075q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sp1)) {
            return false;
        }
        sp1 sp1Var = (sp1) fVar;
        return oy0.f.a(this.BaseRequest, sp1Var.BaseRequest) && oy0.f.a(this.f410065d, sp1Var.f410065d) && oy0.f.a(this.f410066e, sp1Var.f410066e) && oy0.f.a(Long.valueOf(this.f410067f), Long.valueOf(sp1Var.f410067f)) && oy0.f.a(Long.valueOf(this.f410068g), Long.valueOf(sp1Var.f410068g)) && oy0.f.a(this.f410069h, sp1Var.f410069h) && oy0.f.a(Integer.valueOf(this.f410070i), Integer.valueOf(sp1Var.f410070i)) && oy0.f.a(this.f410071m, sp1Var.f410071m) && oy0.f.a(this.f410072n, sp1Var.f410072n) && oy0.f.a(Integer.valueOf(this.f410073o), Integer.valueOf(sp1Var.f410073o)) && oy0.f.a(Integer.valueOf(this.f410074p), Integer.valueOf(sp1Var.f410074p)) && oy0.f.a(Long.valueOf(this.f410075q), Long.valueOf(sp1Var.f410075q));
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
            rq0 rq0Var = this.f410065d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f410065d.writeFields(aVar);
            }
            String str = this.f410066e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f410067f);
            aVar.h(5, this.f410068g);
            String str2 = this.f410069h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f410070i);
            com.tencent.mm.protobuf.g gVar = this.f410071m;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f410072n;
            if (gVar2 != null) {
                aVar.b(9, gVar2);
            }
            aVar.e(10, this.f410073o);
            aVar.e(11, this.f410074p);
            aVar.h(12, this.f410075q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f410065d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str3 = this.f410066e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iH = i17 + gl5.a.h(4, this.f410067f) + gl5.a.h(5, this.f410068g);
            String str4 = this.f410069h;
            if (str4 != null) {
                iH += gl5.a.j(6, str4);
            }
            int iE = iH + gl5.a.e(7, this.f410070i);
            com.tencent.mm.protobuf.g gVar3 = this.f410071m;
            if (gVar3 != null) {
                iE += gl5.a.b(8, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f410072n;
            if (gVar4 != null) {
                iE += gl5.a.b(9, gVar4);
            }
            return iE + gl5.a.e(10, this.f410073o) + gl5.a.e(11, this.f410074p) + gl5.a.h(12, this.f410075q);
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
        sp1 sp1Var = (sp1) objArr[1];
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
                    sp1Var.BaseRequest = jdVar3;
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
                    sp1Var.f410065d = rq0Var3;
                }
                return 0;
            case 3:
                sp1Var.f410066e = aVar3.k(iIntValue);
                return 0;
            case 4:
                sp1Var.f410067f = aVar3.i(iIntValue);
                return 0;
            case 5:
                sp1Var.f410068g = aVar3.i(iIntValue);
                return 0;
            case 6:
                sp1Var.f410069h = aVar3.k(iIntValue);
                return 0;
            case 7:
                sp1Var.f410070i = aVar3.g(iIntValue);
                return 0;
            case 8:
                sp1Var.f410071m = aVar3.d(iIntValue);
                return 0;
            case 9:
                sp1Var.f410072n = aVar3.d(iIntValue);
                return 0;
            case 10:
                sp1Var.f410073o = aVar3.g(iIntValue);
                return 0;
            case 11:
                sp1Var.f410074p = aVar3.g(iIntValue);
                return 0;
            case 12:
                sp1Var.f410075q = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
