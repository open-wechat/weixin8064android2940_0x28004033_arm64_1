package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t27 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public s27 f410425d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f410426e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f410427f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f410428g;

    /* renamed from: h, reason: collision with root package name */
    public int f410429h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t27)) {
            return false;
        }
        t27 t27Var = (t27) fVar;
        return oy0.f.a(this.f410425d, t27Var.f410425d) && oy0.f.a(this.f410426e, t27Var.f410426e) && oy0.f.a(this.f410427f, t27Var.f410427f) && oy0.f.a(Integer.valueOf(this.f410428g), Integer.valueOf(t27Var.f410428g)) && oy0.f.a(Integer.valueOf(this.f410429h), Integer.valueOf(t27Var.f410429h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410427f;
        LinkedList linkedList2 = this.f410426e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s27 s27Var = this.f410425d;
            if (s27Var != null) {
                aVar.i(1, s27Var.computeSize());
                this.f410425d.writeFields(aVar);
            }
            aVar.g(2, 2, linkedList2);
            aVar.g(3, 2, linkedList);
            aVar.e(4, this.f410428g);
            aVar.e(5, this.f410429h);
            return 0;
        }
        if (i16 == 1) {
            s27 s27Var2 = this.f410425d;
            return (s27Var2 != null ? 0 + gl5.a.i(1, s27Var2.computeSize()) : 0) + gl5.a.g(2, 2, linkedList2) + gl5.a.g(3, 2, linkedList) + gl5.a.e(4, this.f410428g) + gl5.a.e(5, this.f410429h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        t27 t27Var = (t27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                s27 s27Var3 = new s27();
                if (bArr2 != null && bArr2.length > 0) {
                    s27Var3.parseFrom(bArr2);
                }
                t27Var.f410425d = s27Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            t27Var.f410426e.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 3) {
            t27Var.f410427f.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 4) {
            t27Var.f410428g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        t27Var.f410429h = aVar3.g(iIntValue);
        return 0;
    }
}
