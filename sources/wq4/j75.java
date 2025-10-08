package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class j75 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402153d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f402154e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f402155f;

    /* renamed from: g, reason: collision with root package name */
    public String f402156g;

    /* renamed from: h, reason: collision with root package name */
    public String f402157h;

    /* renamed from: i, reason: collision with root package name */
    public int f402158i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j75)) {
            return false;
        }
        j75 j75Var = (j75) fVar;
        return oy0.f.a(this.f402153d, j75Var.f402153d) && oy0.f.a(this.f402154e, j75Var.f402154e) && oy0.f.a(Integer.valueOf(this.f402155f), Integer.valueOf(j75Var.f402155f)) && oy0.f.a(this.f402156g, j75Var.f402156g) && oy0.f.a(this.f402157h, j75Var.f402157h) && oy0.f.a(Integer.valueOf(this.f402158i), Integer.valueOf(j75Var.f402158i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402153d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 2, this.f402154e);
            aVar.e(3, this.f402155f);
            String str2 = this.f402156g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f402157h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(100, this.f402158i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f402153d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.g(2, 2, this.f402154e) + gl5.a.e(3, this.f402155f);
            String str5 = this.f402156g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f402157h;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            return iJ + gl5.a.e(100, this.f402158i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f402154e.clear();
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
        j75 j75Var = (j75) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            j75Var.f402153d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            j75Var.f402154e.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 3) {
            j75Var.f402155f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            j75Var.f402156g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            j75Var.f402157h = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 100) {
            return -1;
        }
        j75Var.f402158i = aVar3.g(iIntValue);
        return 0;
    }
}
