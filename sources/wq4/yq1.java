package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class yq1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f415410d;

    /* renamed from: e, reason: collision with root package name */
    public String f415411e;

    /* renamed from: f, reason: collision with root package name */
    public long f415412f;

    /* renamed from: g, reason: collision with root package name */
    public long f415413g;

    /* renamed from: h, reason: collision with root package name */
    public String f415414h;

    /* renamed from: i, reason: collision with root package name */
    public String f415415i;

    /* renamed from: m, reason: collision with root package name */
    public ut3 f415416m;

    /* renamed from: n, reason: collision with root package name */
    public int f415417n;

    /* renamed from: o, reason: collision with root package name */
    public gj0 f415418o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yq1)) {
            return false;
        }
        yq1 yq1Var = (yq1) fVar;
        return oy0.f.a(this.BaseRequest, yq1Var.BaseRequest) && oy0.f.a(this.f415410d, yq1Var.f415410d) && oy0.f.a(this.f415411e, yq1Var.f415411e) && oy0.f.a(Long.valueOf(this.f415412f), Long.valueOf(yq1Var.f415412f)) && oy0.f.a(Long.valueOf(this.f415413g), Long.valueOf(yq1Var.f415413g)) && oy0.f.a(this.f415414h, yq1Var.f415414h) && oy0.f.a(this.f415415i, yq1Var.f415415i) && oy0.f.a(this.f415416m, yq1Var.f415416m) && oy0.f.a(Integer.valueOf(this.f415417n), Integer.valueOf(yq1Var.f415417n)) && oy0.f.a(this.f415418o, yq1Var.f415418o);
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
            rq0 rq0Var = this.f415410d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f415410d.writeFields(aVar);
            }
            String str = this.f415411e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f415412f);
            aVar.h(5, this.f415413g);
            String str2 = this.f415414h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f415415i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            ut3 ut3Var = this.f415416m;
            if (ut3Var != null) {
                aVar.i(8, ut3Var.computeSize());
                this.f415416m.writeFields(aVar);
            }
            aVar.e(9, this.f415417n);
            gj0 gj0Var = this.f415418o;
            if (gj0Var != null) {
                aVar.i(10, gj0Var.computeSize());
                this.f415418o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f415410d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str4 = this.f415411e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iH = i17 + gl5.a.h(4, this.f415412f) + gl5.a.h(5, this.f415413g);
            String str5 = this.f415414h;
            if (str5 != null) {
                iH += gl5.a.j(6, str5);
            }
            String str6 = this.f415415i;
            if (str6 != null) {
                iH += gl5.a.j(7, str6);
            }
            ut3 ut3Var2 = this.f415416m;
            if (ut3Var2 != null) {
                iH += gl5.a.i(8, ut3Var2.computeSize());
            }
            int iE = iH + gl5.a.e(9, this.f415417n);
            gj0 gj0Var2 = this.f415418o;
            return gj0Var2 != null ? iE + gl5.a.i(10, gj0Var2.computeSize()) : iE;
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
        yq1 yq1Var = (yq1) objArr[1];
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
                    yq1Var.BaseRequest = jdVar3;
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
                    yq1Var.f415410d = rq0Var3;
                }
                return 0;
            case 3:
                yq1Var.f415411e = aVar3.k(iIntValue);
                return 0;
            case 4:
                yq1Var.f415412f = aVar3.i(iIntValue);
                return 0;
            case 5:
                yq1Var.f415413g = aVar3.i(iIntValue);
                return 0;
            case 6:
                yq1Var.f415414h = aVar3.k(iIntValue);
                return 0;
            case 7:
                yq1Var.f415415i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ut3 ut3Var3 = new ut3();
                    if (bArr3 != null && bArr3.length > 0) {
                        ut3Var3.parseFrom(bArr3);
                    }
                    yq1Var.f415416m = ut3Var3;
                }
                return 0;
            case 9:
                yq1Var.f415417n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    gj0 gj0Var3 = new gj0();
                    if (bArr4 != null && bArr4.length > 0) {
                        gj0Var3.parseFrom(bArr4);
                    }
                    yq1Var.f415418o = gj0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
