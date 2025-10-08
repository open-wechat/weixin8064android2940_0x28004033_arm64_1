package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class s07 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public v9 f409493d;

    /* renamed from: e, reason: collision with root package name */
    public int f409494e;

    /* renamed from: f, reason: collision with root package name */
    public int f409495f;

    /* renamed from: g, reason: collision with root package name */
    public int f409496g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s07)) {
            return false;
        }
        s07 s07Var = (s07) fVar;
        return oy0.f.a(this.f409493d, s07Var.f409493d) && oy0.f.a(Integer.valueOf(this.f409494e), Integer.valueOf(s07Var.f409494e)) && oy0.f.a(Integer.valueOf(this.f409495f), Integer.valueOf(s07Var.f409495f)) && oy0.f.a(Integer.valueOf(this.f409496g), Integer.valueOf(s07Var.f409496g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            v9 v9Var = this.f409493d;
            if (v9Var != null) {
                aVar.i(1, v9Var.computeSize());
                this.f409493d.writeFields(aVar);
            }
            aVar.e(2, this.f409494e);
            aVar.e(3, this.f409495f);
            aVar.e(4, this.f409496g);
            return 0;
        }
        if (i16 == 1) {
            v9 v9Var2 = this.f409493d;
            return (v9Var2 != null ? 0 + gl5.a.i(1, v9Var2.computeSize()) : 0) + gl5.a.e(2, this.f409494e) + gl5.a.e(3, this.f409495f) + gl5.a.e(4, this.f409496g);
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
        s07 s07Var = (s07) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                s07Var.f409494e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                s07Var.f409495f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            s07Var.f409496g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            v9 v9Var3 = new v9();
            if (bArr != null && bArr.length > 0) {
                v9Var3.parseFrom(bArr);
            }
            s07Var.f409493d = v9Var3;
        }
        return 0;
    }
}
