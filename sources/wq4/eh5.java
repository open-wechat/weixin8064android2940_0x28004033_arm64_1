package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class eh5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398206d;

    /* renamed from: e, reason: collision with root package name */
    public String f398207e;

    /* renamed from: f, reason: collision with root package name */
    public String f398208f;

    /* renamed from: g, reason: collision with root package name */
    public gh5 f398209g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eh5)) {
            return false;
        }
        eh5 eh5Var = (eh5) fVar;
        return oy0.f.a(this.BaseRequest, eh5Var.BaseRequest) && oy0.f.a(this.f398206d, eh5Var.f398206d) && oy0.f.a(this.f398207e, eh5Var.f398207e) && oy0.f.a(this.f398208f, eh5Var.f398208f) && oy0.f.a(this.f398209g, eh5Var.f398209g);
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
            String str = this.f398206d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f398207e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f398208f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            gh5 gh5Var = this.f398209g;
            if (gh5Var != null) {
                aVar.i(5, gh5Var.computeSize());
                this.f398209g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f398206d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f398207e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f398208f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            gh5 gh5Var2 = this.f398209g;
            return gh5Var2 != null ? i17 + gl5.a.i(5, gh5Var2.computeSize()) : i17;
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
        eh5 eh5Var = (eh5) objArr[1];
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
                eh5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            eh5Var.f398206d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            eh5Var.f398207e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            eh5Var.f398208f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            gh5 gh5Var3 = new gh5();
            if (bArr2 != null && bArr2.length > 0) {
                gh5Var3.parseFrom(bArr2);
            }
            eh5Var.f398209g = gh5Var3;
        }
        return 0;
    }
}
