package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g82 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f399690d;

    /* renamed from: e, reason: collision with root package name */
    public String f399691e;

    /* renamed from: f, reason: collision with root package name */
    public String f399692f;

    /* renamed from: g, reason: collision with root package name */
    public String f399693g;

    /* renamed from: h, reason: collision with root package name */
    public int f399694h;

    /* renamed from: i, reason: collision with root package name */
    public long f399695i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g82)) {
            return false;
        }
        g82 g82Var = (g82) fVar;
        return oy0.f.a(this.BaseRequest, g82Var.BaseRequest) && oy0.f.a(this.f399690d, g82Var.f399690d) && oy0.f.a(this.f399691e, g82Var.f399691e) && oy0.f.a(this.f399692f, g82Var.f399692f) && oy0.f.a(this.f399693g, g82Var.f399693g) && oy0.f.a(Integer.valueOf(this.f399694h), Integer.valueOf(g82Var.f399694h)) && oy0.f.a(Long.valueOf(this.f399695i), Long.valueOf(g82Var.f399695i));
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
            rq0 rq0Var = this.f399690d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f399690d.writeFields(aVar);
            }
            String str = this.f399691e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399692f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f399693g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f399694h);
            aVar.h(7, this.f399695i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f399690d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str4 = this.f399691e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f399692f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f399693g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            return i17 + gl5.a.e(6, this.f399694h) + gl5.a.h(7, this.f399695i);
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
        g82 g82Var = (g82) objArr[1];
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
                    g82Var.BaseRequest = jdVar3;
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
                    g82Var.f399690d = rq0Var3;
                }
                return 0;
            case 3:
                g82Var.f399691e = aVar3.k(iIntValue);
                return 0;
            case 4:
                g82Var.f399692f = aVar3.k(iIntValue);
                return 0;
            case 5:
                g82Var.f399693g = aVar3.k(iIntValue);
                return 0;
            case 6:
                g82Var.f399694h = aVar3.g(iIntValue);
                return 0;
            case 7:
                g82Var.f399695i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
