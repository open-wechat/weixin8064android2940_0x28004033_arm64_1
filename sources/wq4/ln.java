package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ln extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public p96 f404246d;

    /* renamed from: e, reason: collision with root package name */
    public z5 f404247e;

    /* renamed from: f, reason: collision with root package name */
    public String f404248f;

    /* renamed from: g, reason: collision with root package name */
    public int f404249g;

    /* renamed from: h, reason: collision with root package name */
    public String f404250h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ln)) {
            return false;
        }
        ln lnVar = (ln) fVar;
        return oy0.f.a(this.BaseRequest, lnVar.BaseRequest) && oy0.f.a(this.f404246d, lnVar.f404246d) && oy0.f.a(this.f404247e, lnVar.f404247e) && oy0.f.a(this.f404248f, lnVar.f404248f) && oy0.f.a(Integer.valueOf(this.f404249g), Integer.valueOf(lnVar.f404249g)) && oy0.f.a(this.f404250h, lnVar.f404250h);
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
            p96 p96Var = this.f404246d;
            if (p96Var != null) {
                aVar.i(2, p96Var.computeSize());
                this.f404246d.writeFields(aVar);
            }
            z5 z5Var = this.f404247e;
            if (z5Var != null) {
                aVar.i(3, z5Var.computeSize());
                this.f404247e.writeFields(aVar);
            }
            String str = this.f404248f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f404249g);
            String str2 = this.f404250h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            p96 p96Var2 = this.f404246d;
            if (p96Var2 != null) {
                i17 += gl5.a.i(2, p96Var2.computeSize());
            }
            z5 z5Var2 = this.f404247e;
            if (z5Var2 != null) {
                i17 += gl5.a.i(3, z5Var2.computeSize());
            }
            String str3 = this.f404248f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            int iE = i17 + gl5.a.e(5, this.f404249g);
            String str4 = this.f404250h;
            return str4 != null ? iE + gl5.a.j(6, str4) : iE;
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
        ln lnVar = (ln) objArr[1];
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
                    lnVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    p96 p96Var3 = new p96();
                    if (bArr2 != null && bArr2.length > 0) {
                        p96Var3.parseFrom(bArr2);
                    }
                    lnVar.f404246d = p96Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    z5 z5Var3 = new z5();
                    if (bArr3 != null && bArr3.length > 0) {
                        z5Var3.parseFrom(bArr3);
                    }
                    lnVar.f404247e = z5Var3;
                }
                return 0;
            case 4:
                lnVar.f404248f = aVar3.k(iIntValue);
                return 0;
            case 5:
                lnVar.f404249g = aVar3.g(iIntValue);
                return 0;
            case 6:
                lnVar.f404250h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
