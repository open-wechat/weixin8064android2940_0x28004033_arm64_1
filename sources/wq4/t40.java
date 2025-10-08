package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class t40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f410452d;

    /* renamed from: e, reason: collision with root package name */
    public String f410453e;

    /* renamed from: f, reason: collision with root package name */
    public int f410454f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f410455g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t40)) {
            return false;
        }
        t40 t40Var = (t40) fVar;
        return oy0.f.a(Long.valueOf(this.f410452d), Long.valueOf(t40Var.f410452d)) && oy0.f.a(this.f410453e, t40Var.f410453e) && oy0.f.a(Integer.valueOf(this.f410454f), Integer.valueOf(t40Var.f410454f)) && oy0.f.a(this.f410455g, t40Var.f410455g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410455g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f410452d);
            String str = this.f410453e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f410454f);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f410452d) + 0;
            String str2 = this.f410453e;
            if (str2 != null) {
                iH += gl5.a.j(2, str2);
            }
            return iH + gl5.a.e(3, this.f410454f) + gl5.a.g(4, 8, linkedList);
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
        t40 t40Var = (t40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t40Var.f410452d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            t40Var.f410453e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            t40Var.f410454f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            s40 s40Var = new s40();
            if (bArr2 != null && bArr2.length > 0) {
                s40Var.parseFrom(bArr2);
            }
            t40Var.f410455g.add(s40Var);
        }
        return 0;
    }
}
