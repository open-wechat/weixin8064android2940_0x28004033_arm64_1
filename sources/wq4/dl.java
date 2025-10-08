package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class dl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397411d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397412e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f397413f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dl)) {
            return false;
        }
        dl dlVar = (dl) fVar;
        return oy0.f.a(this.f397411d, dlVar.f397411d) && oy0.f.a(this.f397412e, dlVar.f397412e) && oy0.f.a(Boolean.valueOf(this.f397413f), Boolean.valueOf(dlVar.f397413f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397412e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397411d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 2, linkedList);
            aVar.a(3, this.f397413f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f397411d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 2, linkedList) + gl5.a.a(3, this.f397413f);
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
        dl dlVar = (dl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dlVar.f397411d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dlVar.f397412e.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        dlVar.f397413f = aVar3.c(iIntValue);
        return 0;
    }
}
