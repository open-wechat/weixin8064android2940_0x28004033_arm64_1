package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ah5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f394795d;

    /* renamed from: e, reason: collision with root package name */
    public int f394796e;

    /* renamed from: f, reason: collision with root package name */
    public gh5 f394797f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ah5)) {
            return false;
        }
        ah5 ah5Var = (ah5) fVar;
        return oy0.f.a(this.BaseRequest, ah5Var.BaseRequest) && oy0.f.a(this.f394795d, ah5Var.f394795d) && oy0.f.a(Integer.valueOf(this.f394796e), Integer.valueOf(ah5Var.f394796e)) && oy0.f.a(this.f394797f, ah5Var.f394797f);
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
            String str = this.f394795d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f394796e);
            gh5 gh5Var = this.f394797f;
            if (gh5Var != null) {
                aVar.i(4, gh5Var.computeSize());
                this.f394797f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f394795d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f394796e);
            gh5 gh5Var2 = this.f394797f;
            return gh5Var2 != null ? iE + gl5.a.i(4, gh5Var2.computeSize()) : iE;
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
        ah5 ah5Var = (ah5) objArr[1];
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
                ah5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ah5Var.f394795d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ah5Var.f394796e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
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
            ah5Var.f394797f = gh5Var3;
        }
        return 0;
    }
}
