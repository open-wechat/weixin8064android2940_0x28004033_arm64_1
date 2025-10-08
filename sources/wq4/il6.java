package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class il6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public xn6 f401710d;

    /* renamed from: e, reason: collision with root package name */
    public int f401711e;

    /* renamed from: f, reason: collision with root package name */
    public int f401712f;

    /* renamed from: g, reason: collision with root package name */
    public String f401713g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof il6)) {
            return false;
        }
        il6 il6Var = (il6) fVar;
        return oy0.f.a(this.BaseRequest, il6Var.BaseRequest) && oy0.f.a(this.f401710d, il6Var.f401710d) && oy0.f.a(Integer.valueOf(this.f401711e), Integer.valueOf(il6Var.f401711e)) && oy0.f.a(Integer.valueOf(this.f401712f), Integer.valueOf(il6Var.f401712f)) && oy0.f.a(this.f401713g, il6Var.f401713g);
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
            xn6 xn6Var = this.f401710d;
            if (xn6Var != null) {
                aVar.i(2, xn6Var.computeSize());
                this.f401710d.writeFields(aVar);
            }
            aVar.e(3, this.f401711e);
            aVar.e(4, this.f401712f);
            String str = this.f401713g;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            xn6 xn6Var2 = this.f401710d;
            if (xn6Var2 != null) {
                i17 += gl5.a.i(2, xn6Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f401711e) + gl5.a.e(4, this.f401712f);
            String str2 = this.f401713g;
            return str2 != null ? iE + gl5.a.j(5, str2) : iE;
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
        il6 il6Var = (il6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                il6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                il6Var.f401711e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                il6Var.f401712f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            il6Var.f401713g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            xn6 xn6Var3 = new xn6();
            if (bArr2 != null && bArr2.length > 0) {
                xn6Var3.parseFrom(bArr2);
            }
            il6Var.f401710d = xn6Var3;
        }
        return 0;
    }
}
