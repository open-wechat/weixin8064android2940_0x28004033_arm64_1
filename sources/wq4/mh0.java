package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class mh0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404906d;

    /* renamed from: e, reason: collision with root package name */
    public String f404907e;

    /* renamed from: f, reason: collision with root package name */
    public int f404908f;

    /* renamed from: g, reason: collision with root package name */
    public r1 f404909g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mh0)) {
            return false;
        }
        mh0 mh0Var = (mh0) fVar;
        return oy0.f.a(this.BaseRequest, mh0Var.BaseRequest) && oy0.f.a(this.f404906d, mh0Var.f404906d) && oy0.f.a(this.f404907e, mh0Var.f404907e) && oy0.f.a(Integer.valueOf(this.f404908f), Integer.valueOf(mh0Var.f404908f)) && oy0.f.a(this.f404909g, mh0Var.f404909g);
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
            String str = this.f404906d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f404907e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f404908f);
            r1 r1Var = this.f404909g;
            if (r1Var != null) {
                aVar.i(5, r1Var.computeSize());
                this.f404909g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f404906d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f404907e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f404908f);
            r1 r1Var2 = this.f404909g;
            return r1Var2 != null ? iE + gl5.a.i(5, r1Var2.computeSize()) : iE;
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
        mh0 mh0Var = (mh0) objArr[1];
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
                mh0Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            mh0Var.f404906d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            mh0Var.f404907e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            mh0Var.f404908f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            r1 r1Var3 = new r1();
            if (bArr2 != null && bArr2.length > 0) {
                r1Var3.parseFrom(bArr2);
            }
            mh0Var.f404909g = r1Var3;
        }
        return 0;
    }
}
