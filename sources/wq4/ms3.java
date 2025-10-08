package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ms3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405122d;

    /* renamed from: e, reason: collision with root package name */
    public int f405123e;

    /* renamed from: f, reason: collision with root package name */
    public String f405124f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f405125g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ms3)) {
            return false;
        }
        ms3 ms3Var = (ms3) fVar;
        return oy0.f.a(this.f405122d, ms3Var.f405122d) && oy0.f.a(Integer.valueOf(this.f405123e), Integer.valueOf(ms3Var.f405123e)) && oy0.f.a(this.f405124f, ms3Var.f405124f) && oy0.f.a(this.f405125g, ms3Var.f405125g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405125g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405122d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f405123e);
            String str2 = this.f405124f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f405122d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f405123e);
            String str4 = this.f405124f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.g(4, 1, linkedList);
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
        ms3 ms3Var = (ms3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ms3Var.f405122d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ms3Var.f405123e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ms3Var.f405124f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ms3Var.f405125g.add(aVar3.k(iIntValue));
        return 0;
    }
}
