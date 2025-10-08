package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class zz5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ko6 f416525d;

    /* renamed from: e, reason: collision with root package name */
    public int f416526e;

    /* renamed from: f, reason: collision with root package name */
    public int f416527f;

    /* renamed from: g, reason: collision with root package name */
    public int f416528g;

    /* renamed from: h, reason: collision with root package name */
    public int f416529h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zz5)) {
            return false;
        }
        zz5 zz5Var = (zz5) fVar;
        return oy0.f.a(this.f416525d, zz5Var.f416525d) && oy0.f.a(Integer.valueOf(this.f416526e), Integer.valueOf(zz5Var.f416526e)) && oy0.f.a(Integer.valueOf(this.f416527f), Integer.valueOf(zz5Var.f416527f)) && oy0.f.a(Integer.valueOf(this.f416528g), Integer.valueOf(zz5Var.f416528g)) && oy0.f.a(Integer.valueOf(this.f416529h), Integer.valueOf(zz5Var.f416529h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ko6 ko6Var = this.f416525d;
            if (ko6Var != null) {
                aVar.i(1, ko6Var.computeSize());
                this.f416525d.writeFields(aVar);
            }
            aVar.e(2, this.f416526e);
            aVar.e(3, this.f416527f);
            aVar.e(4, this.f416528g);
            aVar.e(5, this.f416529h);
            return 0;
        }
        if (i16 == 1) {
            ko6 ko6Var2 = this.f416525d;
            return (ko6Var2 != null ? 0 + gl5.a.i(1, ko6Var2.computeSize()) : 0) + gl5.a.e(2, this.f416526e) + gl5.a.e(3, this.f416527f) + gl5.a.e(4, this.f416528g) + gl5.a.e(5, this.f416529h);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        zz5 zz5Var = (zz5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ko6 ko6Var3 = new ko6();
                if (bArr != null && bArr.length > 0) {
                    ko6Var3.parseFrom(bArr);
                }
                zz5Var.f416525d = ko6Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            zz5Var.f416526e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zz5Var.f416527f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            zz5Var.f416528g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        zz5Var.f416529h = aVar3.g(iIntValue);
        return 0;
    }
}
