package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public s27 f396113d;

    /* renamed from: e, reason: collision with root package name */
    public String f396114e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f396115f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f396116g;

    /* renamed from: h, reason: collision with root package name */
    public int f396117h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c37)) {
            return false;
        }
        c37 c37Var = (c37) fVar;
        return oy0.f.a(this.f396113d, c37Var.f396113d) && oy0.f.a(this.f396114e, c37Var.f396114e) && oy0.f.a(this.f396115f, c37Var.f396115f) && oy0.f.a(Integer.valueOf(this.f396116g), Integer.valueOf(c37Var.f396116g)) && oy0.f.a(Integer.valueOf(this.f396117h), Integer.valueOf(c37Var.f396117h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396115f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s27 s27Var = this.f396113d;
            if (s27Var != null) {
                aVar.i(1, s27Var.computeSize());
                this.f396113d.writeFields(aVar);
            }
            String str = this.f396114e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 2, linkedList);
            aVar.e(4, this.f396116g);
            aVar.e(5, this.f396117h);
            return 0;
        }
        if (i16 == 1) {
            s27 s27Var2 = this.f396113d;
            int i17 = s27Var2 != null ? 0 + gl5.a.i(1, s27Var2.computeSize()) : 0;
            String str2 = this.f396114e;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.g(3, 2, linkedList) + gl5.a.e(4, this.f396116g) + gl5.a.e(5, this.f396117h);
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
        c37 c37Var = (c37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                s27 s27Var3 = new s27();
                if (bArr2 != null && bArr2.length > 0) {
                    s27Var3.parseFrom(bArr2);
                }
                c37Var.f396113d = s27Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            c37Var.f396114e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            c37Var.f396115f.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 4) {
            c37Var.f396116g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        c37Var.f396117h = aVar3.g(iIntValue);
        return 0;
    }
}
