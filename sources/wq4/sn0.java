package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class sn0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f410036d;

    /* renamed from: e, reason: collision with root package name */
    public String f410037e;

    /* renamed from: f, reason: collision with root package name */
    public int f410038f;

    /* renamed from: g, reason: collision with root package name */
    public int f410039g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f410040h;

    /* renamed from: i, reason: collision with root package name */
    public String f410041i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sn0)) {
            return false;
        }
        sn0 sn0Var = (sn0) fVar;
        return oy0.f.a(this.BaseRequest, sn0Var.BaseRequest) && oy0.f.a(this.f410036d, sn0Var.f410036d) && oy0.f.a(this.f410037e, sn0Var.f410037e) && oy0.f.a(Integer.valueOf(this.f410038f), Integer.valueOf(sn0Var.f410038f)) && oy0.f.a(Integer.valueOf(this.f410039g), Integer.valueOf(sn0Var.f410039g)) && oy0.f.a(this.f410040h, sn0Var.f410040h) && oy0.f.a(this.f410041i, sn0Var.f410041i);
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
            rq0 rq0Var = this.f410036d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f410036d.writeFields(aVar);
            }
            String str = this.f410037e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f410038f);
            aVar.e(5, this.f410039g);
            com.tencent.mm.protobuf.g gVar = this.f410040h;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            String str2 = this.f410041i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f410036d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str3 = this.f410037e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f410038f) + gl5.a.e(5, this.f410039g);
            com.tencent.mm.protobuf.g gVar2 = this.f410040h;
            if (gVar2 != null) {
                iE += gl5.a.b(6, gVar2);
            }
            String str4 = this.f410041i;
            return str4 != null ? iE + gl5.a.j(7, str4) : iE;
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
        sn0 sn0Var = (sn0) objArr[1];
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
                    sn0Var.BaseRequest = jdVar3;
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
                    sn0Var.f410036d = rq0Var3;
                }
                return 0;
            case 3:
                sn0Var.f410037e = aVar3.k(iIntValue);
                return 0;
            case 4:
                sn0Var.f410038f = aVar3.g(iIntValue);
                return 0;
            case 5:
                sn0Var.f410039g = aVar3.g(iIntValue);
                return 0;
            case 6:
                sn0Var.f410040h = aVar3.d(iIntValue);
                return 0;
            case 7:
                sn0Var.f410041i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
