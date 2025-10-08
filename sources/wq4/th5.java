package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class th5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f410770d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f410771e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f410772f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f410773g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f410774h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f410775i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof th5)) {
            return false;
        }
        th5 th5Var = (th5) fVar;
        return oy0.f.a(this.f410770d, th5Var.f410770d) && oy0.f.a(Boolean.valueOf(this.f410771e), Boolean.valueOf(th5Var.f410771e)) && oy0.f.a(Boolean.valueOf(this.f410772f), Boolean.valueOf(th5Var.f410772f)) && oy0.f.a(Boolean.valueOf(this.f410773g), Boolean.valueOf(th5Var.f410773g)) && oy0.f.a(Boolean.valueOf(this.f410774h), Boolean.valueOf(th5Var.f410774h)) && oy0.f.a(Boolean.valueOf(this.f410775i), Boolean.valueOf(th5Var.f410775i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410770d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.a(2, this.f410771e);
            aVar.a(3, this.f410772f);
            aVar.a(4, this.f410773g);
            aVar.a(5, this.f410774h);
            aVar.a(6, this.f410775i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0 + gl5.a.a(2, this.f410771e) + gl5.a.a(3, this.f410772f) + gl5.a.a(4, this.f410773g) + gl5.a.a(5, this.f410774h) + gl5.a.a(6, this.f410775i);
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
        th5 th5Var = (th5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    q24 q24Var = new q24();
                    if (bArr2 != null && bArr2.length > 0) {
                        q24Var.parseFrom(bArr2);
                    }
                    th5Var.f410770d.add(q24Var);
                }
                return 0;
            case 2:
                th5Var.f410771e = aVar3.c(iIntValue);
                return 0;
            case 3:
                th5Var.f410772f = aVar3.c(iIntValue);
                return 0;
            case 4:
                th5Var.f410773g = aVar3.c(iIntValue);
                return 0;
            case 5:
                th5Var.f410774h = aVar3.c(iIntValue);
                return 0;
            case 6:
                th5Var.f410775i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
