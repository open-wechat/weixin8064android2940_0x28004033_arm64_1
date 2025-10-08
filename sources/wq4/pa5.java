package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class pa5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public lk f407234d;

    /* renamed from: e, reason: collision with root package name */
    public int f407235e;

    /* renamed from: f, reason: collision with root package name */
    public long f407236f;

    /* renamed from: g, reason: collision with root package name */
    public String f407237g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pa5)) {
            return false;
        }
        pa5 pa5Var = (pa5) fVar;
        return oy0.f.a(this.f407234d, pa5Var.f407234d) && oy0.f.a(Integer.valueOf(this.f407235e), Integer.valueOf(pa5Var.f407235e)) && oy0.f.a(Long.valueOf(this.f407236f), Long.valueOf(pa5Var.f407236f)) && oy0.f.a(this.f407237g, pa5Var.f407237g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            lk lkVar = this.f407234d;
            if (lkVar != null) {
                aVar.i(1, lkVar.computeSize());
                this.f407234d.writeFields(aVar);
            }
            aVar.e(2, this.f407235e);
            aVar.h(3, this.f407236f);
            String str = this.f407237g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            lk lkVar2 = this.f407234d;
            int i17 = (lkVar2 != null ? 0 + gl5.a.i(1, lkVar2.computeSize()) : 0) + gl5.a.e(2, this.f407235e) + gl5.a.h(3, this.f407236f);
            String str2 = this.f407237g;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        pa5 pa5Var = (pa5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                pa5Var.f407235e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                pa5Var.f407236f = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            pa5Var.f407237g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            lk lkVar3 = new lk();
            if (bArr != null && bArr.length > 0) {
                lkVar3.parseFrom(bArr);
            }
            pa5Var.f407234d = lkVar3;
        }
        return 0;
    }
}
