package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes4.dex */
public class i40 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public e40 f240884d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f240885e = new boolean[3];

    static {
        new i40();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i40 parseFrom(byte[] bArr) {
        return (i40) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i40)) {
            return false;
        }
        i40 i40Var = (i40) fVar;
        return oy0.f.a(this.BaseRequest, i40Var.BaseRequest) && oy0.f.a(this.f240884d, i40Var.f240884d);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f240885e[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240885e;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            e40 e40Var = this.f240884d;
            if (e40Var != null && zArr[2]) {
                aVar.i(2, e40Var.computeSize());
                this.f240884d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            e40 e40Var2 = this.f240884d;
            return (e40Var2 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, e40Var2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                wq4.jd jdVar3 = new wq4.jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                this.BaseRequest = jdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            e40 e40Var3 = new e40();
            if (bArr2 != null && bArr2.length > 0) {
                e40Var3.parseFrom(bArr2);
            }
            this.f240884d = e40Var3;
        }
        zArr[2] = true;
        return 0;
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f240885e[1] = true;
        return this;
    }
}
