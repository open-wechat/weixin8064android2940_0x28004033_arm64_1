package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ti3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f410784d;

    /* renamed from: e, reason: collision with root package name */
    public String f410785e;

    /* renamed from: f, reason: collision with root package name */
    public int f410786f;

    /* renamed from: g, reason: collision with root package name */
    public String f410787g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f410788h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ti3)) {
            return false;
        }
        ti3 ti3Var = (ti3) fVar;
        return oy0.f.a(this.BaseRequest, ti3Var.BaseRequest) && oy0.f.a(this.f410784d, ti3Var.f410784d) && oy0.f.a(this.f410785e, ti3Var.f410785e) && oy0.f.a(Integer.valueOf(this.f410786f), Integer.valueOf(ti3Var.f410786f)) && oy0.f.a(this.f410787g, ti3Var.f410787g) && oy0.f.a(this.f410788h, ti3Var.f410788h);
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
            nh5 nh5Var = this.f410784d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f410784d.writeFields(aVar);
            }
            String str = this.f410785e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f410786f);
            String str2 = this.f410787g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            nh5 nh5Var2 = this.f410788h;
            if (nh5Var2 != null) {
                aVar.i(6, nh5Var2.computeSize());
                this.f410788h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var3 = this.f410784d;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(2, nh5Var3.computeSize());
            }
            String str3 = this.f410785e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f410786f);
            String str4 = this.f410787g;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            nh5 nh5Var4 = this.f410788h;
            return nh5Var4 != null ? iE + gl5.a.i(6, nh5Var4.computeSize()) : iE;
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
        ti3 ti3Var = (ti3) objArr[1];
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
                    ti3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    ti3Var.f410784d = nh5Var5;
                }
                return 0;
            case 3:
                ti3Var.f410785e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ti3Var.f410786f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ti3Var.f410787g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    ti3Var.f410788h = nh5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
