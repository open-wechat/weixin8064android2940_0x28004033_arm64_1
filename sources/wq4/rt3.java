package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rt3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409273d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f409274e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f409275f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rt3)) {
            return false;
        }
        rt3 rt3Var = (rt3) fVar;
        return oy0.f.a(this.BaseRequest, rt3Var.BaseRequest) && oy0.f.a(this.f409273d, rt3Var.f409273d) && oy0.f.a(this.f409274e, rt3Var.f409274e) && oy0.f.a(this.f409275f, rt3Var.f409275f);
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
            String str = this.f409273d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f409274e);
            aVar.g(4, 2, this.f409275f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f409273d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.g(3, 1, this.f409274e) + gl5.a.g(4, 2, this.f409275f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f409274e.clear();
            this.f409275f.clear();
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
        rt3 rt3Var = (rt3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                rt3Var.f409273d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                rt3Var.f409274e.add(aVar3.k(iIntValue));
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            rt3Var.f409275f.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr2 != null && bArr2.length > 0) {
                jdVar3.parseFrom(bArr2);
            }
            rt3Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
