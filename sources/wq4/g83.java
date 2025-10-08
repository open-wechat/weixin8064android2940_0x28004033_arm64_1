package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g83 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f399696d;

    /* renamed from: e, reason: collision with root package name */
    public int f399697e;

    /* renamed from: f, reason: collision with root package name */
    public String f399698f;

    /* renamed from: g, reason: collision with root package name */
    public String f399699g;

    /* renamed from: h, reason: collision with root package name */
    public int f399700h;

    /* renamed from: i, reason: collision with root package name */
    public String f399701i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g83)) {
            return false;
        }
        g83 g83Var = (g83) fVar;
        return oy0.f.a(this.BaseRequest, g83Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f399696d), Long.valueOf(g83Var.f399696d)) && oy0.f.a(Integer.valueOf(this.f399697e), Integer.valueOf(g83Var.f399697e)) && oy0.f.a(this.f399698f, g83Var.f399698f) && oy0.f.a(this.f399699g, g83Var.f399699g) && oy0.f.a(Integer.valueOf(this.f399700h), Integer.valueOf(g83Var.f399700h)) && oy0.f.a(this.f399701i, g83Var.f399701i);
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
            aVar.h(2, this.f399696d);
            aVar.e(3, this.f399697e);
            String str = this.f399698f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f399699g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f399700h);
            String str3 = this.f399701i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f399696d) + gl5.a.e(3, this.f399697e);
            String str4 = this.f399698f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f399699g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            int iE = i17 + gl5.a.e(6, this.f399700h);
            String str6 = this.f399701i;
            return str6 != null ? iE + gl5.a.j(7, str6) : iE;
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
        g83 g83Var = (g83) objArr[1];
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
                    g83Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                g83Var.f399696d = aVar3.i(iIntValue);
                return 0;
            case 3:
                g83Var.f399697e = aVar3.g(iIntValue);
                return 0;
            case 4:
                g83Var.f399698f = aVar3.k(iIntValue);
                return 0;
            case 5:
                g83Var.f399699g = aVar3.k(iIntValue);
                return 0;
            case 6:
                g83Var.f399700h = aVar3.g(iIntValue);
                return 0;
            case 7:
                g83Var.f399701i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
