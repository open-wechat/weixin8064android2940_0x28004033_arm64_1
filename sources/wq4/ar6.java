package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ar6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395055d;

    /* renamed from: e, reason: collision with root package name */
    public String f395056e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f395057f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f395058g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ar6)) {
            return false;
        }
        ar6 ar6Var = (ar6) fVar;
        return oy0.f.a(this.f395055d, ar6Var.f395055d) && oy0.f.a(this.f395056e, ar6Var.f395056e) && oy0.f.a(this.f395057f, ar6Var.f395057f) && oy0.f.a(Integer.valueOf(this.f395058g), Integer.valueOf(ar6Var.f395058g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395057f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395055d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395056e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, linkedList);
            aVar.e(4, this.f395058g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f395055d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f395056e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 1, linkedList) + gl5.a.e(4, this.f395058g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        ar6 ar6Var = (ar6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ar6Var.f395055d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ar6Var.f395056e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ar6Var.f395057f.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ar6Var.f395058g = aVar3.g(iIntValue);
        return 0;
    }
}
