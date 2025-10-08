package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s53 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409614d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f409615e;

    static {
        new s53();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s53)) {
            return false;
        }
        s53 s53Var = (s53) fVar;
        return oy0.f.a(this.f409614d, s53Var.f409614d) && oy0.f.a(this.f409615e, s53Var.f409615e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s53();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409614d;
            if (str != null) {
                aVar.j(1, str);
            }
            nh5 nh5Var = this.f409615e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f409615e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f409614d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            nh5 nh5Var2 = this.f409615e;
            return nh5Var2 != null ? iJ + gl5.a.i(2, nh5Var2.computeSize()) : iJ;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f409614d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            this.f409615e = nh5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (s53) super.parseFrom(bArr);
    }
}
