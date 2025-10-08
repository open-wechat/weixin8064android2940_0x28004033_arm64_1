package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m16 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404589d;

    /* renamed from: e, reason: collision with root package name */
    public k16 f404590e;

    /* renamed from: f, reason: collision with root package name */
    public k16 f404591f;

    /* renamed from: g, reason: collision with root package name */
    public int f404592g;

    /* renamed from: h, reason: collision with root package name */
    public int f404593h;

    /* renamed from: i, reason: collision with root package name */
    public String f404594i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m16)) {
            return false;
        }
        m16 m16Var = (m16) fVar;
        return oy0.f.a(this.BaseRequest, m16Var.BaseRequest) && oy0.f.a(this.f404589d, m16Var.f404589d) && oy0.f.a(this.f404590e, m16Var.f404590e) && oy0.f.a(this.f404591f, m16Var.f404591f) && oy0.f.a(Integer.valueOf(this.f404592g), Integer.valueOf(m16Var.f404592g)) && oy0.f.a(Integer.valueOf(this.f404593h), Integer.valueOf(m16Var.f404593h)) && oy0.f.a(this.f404594i, m16Var.f404594i);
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
            String str = this.f404589d;
            if (str != null) {
                aVar.j(2, str);
            }
            k16 k16Var = this.f404590e;
            if (k16Var != null) {
                aVar.i(3, k16Var.computeSize());
                this.f404590e.writeFields(aVar);
            }
            k16 k16Var2 = this.f404591f;
            if (k16Var2 != null) {
                aVar.i(6, k16Var2.computeSize());
                this.f404591f.writeFields(aVar);
            }
            aVar.e(4, this.f404592g);
            aVar.e(5, this.f404593h);
            String str2 = this.f404594i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f404589d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            k16 k16Var3 = this.f404590e;
            if (k16Var3 != null) {
                i17 += gl5.a.i(3, k16Var3.computeSize());
            }
            k16 k16Var4 = this.f404591f;
            if (k16Var4 != null) {
                i17 += gl5.a.i(6, k16Var4.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f404592g) + gl5.a.e(5, this.f404593h);
            String str4 = this.f404594i;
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
        m16 m16Var = (m16) objArr[1];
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
                    m16Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                m16Var.f404589d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    k16 k16Var5 = new k16();
                    if (bArr2 != null && bArr2.length > 0) {
                        k16Var5.parseFrom(bArr2);
                    }
                    m16Var.f404590e = k16Var5;
                }
                return 0;
            case 4:
                m16Var.f404592g = aVar3.g(iIntValue);
                return 0;
            case 5:
                m16Var.f404593h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    k16 k16Var6 = new k16();
                    if (bArr3 != null && bArr3.length > 0) {
                        k16Var6.parseFrom(bArr3);
                    }
                    m16Var.f404591f = k16Var6;
                }
                return 0;
            case 7:
                m16Var.f404594i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
