package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ua3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411439d;

    /* renamed from: e, reason: collision with root package name */
    public String f411440e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f411441f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f411442g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ua3)) {
            return false;
        }
        ua3 ua3Var = (ua3) fVar;
        return oy0.f.a(this.f411439d, ua3Var.f411439d) && oy0.f.a(this.f411440e, ua3Var.f411440e) && oy0.f.a(this.f411441f, ua3Var.f411441f) && oy0.f.a(Integer.valueOf(this.f411442g), Integer.valueOf(ua3Var.f411442g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411439d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411440e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, this.f411441f);
            aVar.e(4, this.f411442g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f411439d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f411440e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 1, this.f411441f) + gl5.a.e(4, this.f411442g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f411441f.clear();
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
        ua3 ua3Var = (ua3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ua3Var.f411439d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ua3Var.f411440e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ua3Var.f411441f.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ua3Var.f411442g = aVar3.g(iIntValue);
        return 0;
    }
}
