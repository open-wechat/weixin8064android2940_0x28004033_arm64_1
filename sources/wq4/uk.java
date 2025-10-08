package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class uk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f411693d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f411694e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uk)) {
            return false;
        }
        uk ukVar = (uk) fVar;
        return oy0.f.a(Boolean.valueOf(this.f411693d), Boolean.valueOf(ukVar.f411693d)) && oy0.f.a(this.f411694e, ukVar.f411694e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f411693d);
            aVar.g(2, 2, this.f411694e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f411693d) + 0 + gl5.a.g(2, 2, this.f411694e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f411694e.clear();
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
        uk ukVar = (uk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ukVar.f411693d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ukVar.f411694e.add(Integer.valueOf(aVar3.g(iIntValue)));
        return 0;
    }
}
