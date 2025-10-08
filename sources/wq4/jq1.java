package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class jq1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public th1 f402618d;

    /* renamed from: e, reason: collision with root package name */
    public int f402619e;

    /* renamed from: f, reason: collision with root package name */
    public int f402620f;

    /* renamed from: g, reason: collision with root package name */
    public String f402621g;

    /* renamed from: h, reason: collision with root package name */
    public String f402622h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jq1)) {
            return false;
        }
        jq1 jq1Var = (jq1) fVar;
        return oy0.f.a(this.f402618d, jq1Var.f402618d) && oy0.f.a(Integer.valueOf(this.f402619e), Integer.valueOf(jq1Var.f402619e)) && oy0.f.a(Integer.valueOf(this.f402620f), Integer.valueOf(jq1Var.f402620f)) && oy0.f.a(this.f402621g, jq1Var.f402621g) && oy0.f.a(this.f402622h, jq1Var.f402622h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            th1 th1Var = this.f402618d;
            if (th1Var != null) {
                aVar.i(1, th1Var.computeSize());
                this.f402618d.writeFields(aVar);
            }
            aVar.e(2, this.f402619e);
            aVar.e(3, this.f402620f);
            String str = this.f402621g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f402622h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            th1 th1Var2 = this.f402618d;
            int i17 = (th1Var2 != null ? 0 + gl5.a.i(1, th1Var2.computeSize()) : 0) + gl5.a.e(2, this.f402619e) + gl5.a.e(3, this.f402620f);
            String str3 = this.f402621g;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            String str4 = this.f402622h;
            return str4 != null ? i17 + gl5.a.j(5, str4) : i17;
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
        jq1 jq1Var = (jq1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                th1 th1Var3 = new th1();
                if (bArr != null && bArr.length > 0) {
                    th1Var3.parseFrom(bArr);
                }
                jq1Var.f402618d = th1Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            jq1Var.f402619e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            jq1Var.f402620f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            jq1Var.f402621g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        jq1Var.f402622h = aVar3.k(iIntValue);
        return 0;
    }
}
