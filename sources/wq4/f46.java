package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class f46 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public jb f398769d;

    /* renamed from: e, reason: collision with root package name */
    public int f398770e;

    /* renamed from: f, reason: collision with root package name */
    public nb f398771f;

    /* renamed from: g, reason: collision with root package name */
    public String f398772g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f46)) {
            return false;
        }
        f46 f46Var = (f46) fVar;
        return oy0.f.a(this.BaseResponse, f46Var.BaseResponse) && oy0.f.a(this.f398769d, f46Var.f398769d) && oy0.f.a(Integer.valueOf(this.f398770e), Integer.valueOf(f46Var.f398770e)) && oy0.f.a(this.f398771f, f46Var.f398771f) && oy0.f.a(this.f398772g, f46Var.f398772g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            jb jbVar = this.f398769d;
            if (jbVar != null) {
                aVar.i(2, jbVar.computeSize());
                this.f398769d.writeFields(aVar);
            }
            aVar.e(3, this.f398770e);
            nb nbVar = this.f398771f;
            if (nbVar != null) {
                aVar.i(4, nbVar.computeSize());
                this.f398771f.writeFields(aVar);
            }
            String str = this.f398772g;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            jb jbVar2 = this.f398769d;
            if (jbVar2 != null) {
                i17 += gl5.a.i(2, jbVar2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f398770e);
            nb nbVar2 = this.f398771f;
            if (nbVar2 != null) {
                iE += gl5.a.i(4, nbVar2.computeSize());
            }
            String str2 = this.f398772g;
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
        f46 f46Var = (f46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                f46Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                jb jbVar3 = new jb();
                if (bArr2 != null && bArr2.length > 0) {
                    jbVar3.parseFrom(bArr2);
                }
                f46Var.f398769d = jbVar3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            f46Var.f398770e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            f46Var.f398772g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            nb nbVar3 = new nb();
            if (bArr3 != null && bArr3.length > 0) {
                nbVar3.parseFrom(bArr3);
            }
            f46Var.f398771f = nbVar3;
        }
        return 0;
    }
}
