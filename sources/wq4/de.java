package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class de extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f397297d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public o06 f397298e;

    /* renamed from: f, reason: collision with root package name */
    public int f397299f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof de)) {
            return false;
        }
        de deVar = (de) fVar;
        return oy0.f.a(this.BaseRequest, deVar.BaseRequest) && oy0.f.a(this.f397297d, deVar.f397297d) && oy0.f.a(this.f397298e, deVar.f397298e) && oy0.f.a(Integer.valueOf(this.f397299f), Integer.valueOf(deVar.f397299f));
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
            aVar.g(2, 8, this.f397297d);
            o06 o06Var = this.f397298e;
            if (o06Var != null) {
                aVar.i(3, o06Var.computeSize());
                this.f397298e.writeFields(aVar);
            }
            aVar.e(4, this.f397299f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 8, this.f397297d);
            o06 o06Var2 = this.f397298e;
            if (o06Var2 != null) {
                i17 += gl5.a.i(3, o06Var2.computeSize());
            }
            return i17 + gl5.a.e(4, this.f397299f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f397297d.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        de deVar = (de) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                deVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                es esVar = new es();
                if (bArr3 != null && bArr3.length > 0) {
                    esVar.parseFrom(bArr3);
                }
                deVar.f397297d.add(esVar);
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            deVar.f397299f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            o06 o06Var3 = new o06();
            if (bArr4 != null && bArr4.length > 0) {
                o06Var3.parseFrom(bArr4);
            }
            deVar.f397298e = o06Var3;
        }
        return 0;
    }
}
